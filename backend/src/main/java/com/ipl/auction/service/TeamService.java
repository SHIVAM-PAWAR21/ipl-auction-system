package com.ipl.auction.service;

import com.ipl.auction.dto.TeamRequest;
import com.ipl.auction.exception.AuctionException;
import com.ipl.auction.exception.ResourceNotFoundException;
import com.ipl.auction.model.Team;
import com.ipl.auction.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;

    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    public Team getTeamById(Long id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found with ID: " + id));
    }

    @Transactional
    public Team createTeam(TeamRequest request) {
        if (teamRepository.existsByName(request.getName())) {
            throw new AuctionException("Team with name '" + request.getName() + "' already exists.");
        }
        Team team = new Team();
        team.setName(request.getName());
        team.setBudget(request.getBudget());
        return teamRepository.save(team);
    }

    @Transactional
    public Team updateTeam(Long id, TeamRequest request) {
        Team team = getTeamById(id);
        team.setName(request.getName());
        team.setBudget(request.getBudget());
        return teamRepository.save(team);
    }

    @Transactional
    public void deleteTeam(Long id) {
        Team team = getTeamById(id);
        teamRepository.delete(team);
    }
}
