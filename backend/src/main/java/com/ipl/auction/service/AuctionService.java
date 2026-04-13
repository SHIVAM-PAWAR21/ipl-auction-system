package com.ipl.auction.service;

import com.ipl.auction.dto.BidRequest;
import com.ipl.auction.dto.TeamAnalyticsResponse;
import com.ipl.auction.exception.AuctionException;
import com.ipl.auction.exception.ResourceNotFoundException;
import com.ipl.auction.model.Player;
import com.ipl.auction.model.Team;
import com.ipl.auction.model.TeamPlayer;
import com.ipl.auction.repository.PlayerRepository;
import com.ipl.auction.repository.TeamPlayerRepository;
import com.ipl.auction.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuctionService {

    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;
    private final TeamPlayerRepository teamPlayerRepository;

    /**
     * CORE AUCTION METHOD
     * - Validates player availability
     * - Validates team budget
     * - Validates bid >= base price
     * - Uses @Transactional for atomicity
     * - @Version on Player entity handles Optimistic Locking (concurrency)
     */
    @Transactional
    public TeamPlayer placeBid(BidRequest request) {
        // 1. Fetch player (DB will use version field to detect concurrent updates)
        Player player = playerRepository.findById(request.getPlayerId())
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with ID: " + request.getPlayerId()));

        // 2. Check player is available
        if (player.getStatus() == Player.PlayerStatus.SOLD) {
            throw new AuctionException("Player '" + player.getName() + "' is already SOLD.");
        }

        // 3. Fetch team
        Team team = teamRepository.findById(request.getTeamId())
                .orElseThrow(() -> new ResourceNotFoundException("Team not found with ID: " + request.getTeamId()));

        // 4. Validate bid >= base price
        if (request.getBidAmount() < player.getBasePrice()) {
            throw new AuctionException("Bid amount (" + request.getBidAmount() +
                    " Cr) must be >= base price (" + player.getBasePrice() + " Cr).");
        }

        // 5. Validate team has enough budget
        if (team.getBudget() < request.getBidAmount()) {
            throw new AuctionException("Team '" + team.getName() + "' has insufficient budget. " +
                    "Available: " + team.getBudget() + " Cr, Required: " + request.getBidAmount() + " Cr.");
        }

        // 6. Update player status → SOLD
        player.setStatus(Player.PlayerStatus.SOLD);
        playerRepository.save(player);  // If concurrent bid → ObjectOptimisticLockingFailureException thrown here

        // 7. Deduct budget from team
        team.setBudget(team.getBudget() - request.getBidAmount());
        teamRepository.save(team);

        // 8. Create TeamPlayer record
        TeamPlayer teamPlayer = new TeamPlayer();
        teamPlayer.setPlayer(player);
        teamPlayer.setTeam(team);
        teamPlayer.setPurchasePrice(request.getBidAmount());

        return teamPlayerRepository.save(teamPlayer);
    }

    /**
     * Get full squad of a team
     */
    public List<TeamPlayer> getTeamSquad(Long teamId) {
        teamRepository.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found with ID: " + teamId));
        return teamPlayerRepository.findByTeamId(teamId);
    }

    /**
     * ANALYTICS: Top N players by runs
     */
    public List<Player> getTopBatsmen(int limit) {
        return playerRepository.findAllOrderByRunsDesc()
                .stream()
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * ANALYTICS: Top N bowlers by wickets
     */
    public List<Player> getTopBowlers(int limit) {
        return playerRepository.findBowlersOrderByWicketsDesc()
                .stream()
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * ANALYTICS: Best team based on combined runs + wickets performance
     */
    public List<TeamAnalyticsResponse> getTeamAnalytics() {
        List<Team> teams = teamRepository.findAll();
        List<TeamAnalyticsResponse> responses = new ArrayList<>();

        for (Team team : teams) {
            List<TeamPlayer> squad = teamPlayerRepository.findByTeamId(team.getId());
            Double totalSpent = teamPlayerRepository.getTotalSpentByTeam(team.getId());

            int totalRuns = squad.stream()
                    .mapToInt(tp -> tp.getPlayer().getRuns())
                    .sum();
            int totalWickets = squad.stream()
                    .mapToInt(tp -> tp.getPlayer().getWickets())
                    .sum();

            List<TeamAnalyticsResponse.PlayerSummary> playerSummaries = squad.stream()
                    .map(tp -> new TeamAnalyticsResponse.PlayerSummary(
                            tp.getPlayer().getName(),
                            tp.getPlayer().getRole().name(),
                            tp.getPlayer().getRuns(),
                            tp.getPlayer().getWickets(),
                            tp.getPurchasePrice()
                    ))
                    .collect(Collectors.toList());

            responses.add(new TeamAnalyticsResponse(
                    team.getId(),
                    team.getName(),
                    team.getBudget(),
                    squad.size(),
                    totalRuns,
                    totalWickets,
                    totalSpent,
                    playerSummaries
            ));
        }

        // Sort by total runs (best team first)
        responses.sort((a, b) -> b.getTotalRuns() - a.getTotalRuns());
        return responses;
    }
}
