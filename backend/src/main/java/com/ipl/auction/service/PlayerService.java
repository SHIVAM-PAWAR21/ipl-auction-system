package com.ipl.auction.service;

import com.ipl.auction.dto.PlayerRequest;
import com.ipl.auction.exception.AuctionException;
import com.ipl.auction.exception.ResourceNotFoundException;
import com.ipl.auction.model.Player;
import com.ipl.auction.repository.PlayerRepository;
import com.ipl.auction.repository.TeamPlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final TeamPlayerRepository teamPlayerRepository;

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public List<Player> getAvailablePlayers() {
        return playerRepository.findByStatus(Player.PlayerStatus.AVAILABLE);
    }

    public List<Player> getPlayersByRole(String role) {
        try {
            Player.PlayerRole playerRole = Player.PlayerRole.valueOf(role.toUpperCase());
            return playerRepository.findByRole(playerRole);
        } catch (IllegalArgumentException e) {
            throw new AuctionException("Invalid role: " + role + ". Valid roles: BATSMAN, BOWLER, ALL_ROUNDER, WICKET_KEEPER");
        }
    }

    public Player getPlayerById(Long id) {
        return playerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with ID: " + id));
    }

    @Transactional
    public Player createPlayer(PlayerRequest request) {
        Player player = new Player();
        player.setName(request.getName());
        player.setRole(request.getRole());
        player.setBasePrice(request.getBasePrice());
        player.setRuns(request.getRuns() != null ? request.getRuns() : 0);
        player.setWickets(request.getWickets() != null ? request.getWickets() : 0);
        player.setStatus(Player.PlayerStatus.AVAILABLE);
        return playerRepository.save(player);
    }

    @Transactional
    public Player updatePlayer(Long id, PlayerRequest request) {
        Player player = getPlayerById(id);
        player.setName(request.getName());
        player.setRole(request.getRole());
        player.setBasePrice(request.getBasePrice());
        if (request.getRuns() != null) player.setRuns(request.getRuns());
        if (request.getWickets() != null) player.setWickets(request.getWickets());
        return playerRepository.save(player);
    }

    @Transactional
    public void deletePlayer(Long id) {
        Player player = getPlayerById(id);
        if (player.getStatus() == Player.PlayerStatus.SOLD) {
            throw new AuctionException("Cannot delete a SOLD player. Player is already assigned to a team.");
        }
        playerRepository.delete(player);
    }
}
