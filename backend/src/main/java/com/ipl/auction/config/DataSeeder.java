package com.ipl.auction.config;

import com.ipl.auction.model.Player;
import com.ipl.auction.model.Team;
import com.ipl.auction.repository.PlayerRepository;
import com.ipl.auction.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;

    @Override
    public void run(String... args) {
        seedTeams();
        seedPlayers();
        System.out.println("✅ Sample data loaded! Visit http://localhost:8080/h2-console to view DB.");
    }

    private void seedTeams() {
        if (teamRepository.count() > 0) return;
        teamRepository.saveAll(List.of(
                new Team(null, "Mumbai Indians", 85.0),
                new Team(null, "Chennai Super Kings", 90.0),
                new Team(null, "Royal Challengers Bangalore", 80.0),
                new Team(null, "Kolkata Knight Riders", 75.0)
        ));
    }

    private void seedPlayers() {
        if (playerRepository.count() > 0) return;
        playerRepository.saveAll(List.of(
                makePlayer("Virat Kohli",    Player.PlayerRole.BATSMAN,       20.0, 8000, 0),
                makePlayer("Rohit Sharma",   Player.PlayerRole.BATSMAN,       18.0, 9000, 0),
                makePlayer("MS Dhoni",       Player.PlayerRole.WICKET_KEEPER, 16.0, 6500, 0),
                makePlayer("Jasprit Bumrah", Player.PlayerRole.BOWLER,        15.0, 200, 150),
                makePlayer("Hardik Pandya",  Player.PlayerRole.ALL_ROUNDER,   14.0, 3500, 55),
                makePlayer("KL Rahul",       Player.PlayerRole.WICKET_KEEPER, 13.0, 5500, 0),
                makePlayer("Ravindra Jadeja",Player.PlayerRole.ALL_ROUNDER,   12.0, 2800, 90),
                makePlayer("Shubman Gill",   Player.PlayerRole.BATSMAN,       10.0, 4200, 0),
                makePlayer("Mohammed Shami", Player.PlayerRole.BOWLER,         9.0, 100,  120),
                makePlayer("Suryakumar Yadav",Player.PlayerRole.BATSMAN,      11.0, 3800, 0),
                makePlayer("Rishabh Pant",   Player.PlayerRole.WICKET_KEEPER, 14.0, 4800, 0),
                makePlayer("Kuldeep Yadav",  Player.PlayerRole.BOWLER,         8.0, 150,  100)
        ));
    }

    private Player makePlayer(String name, Player.PlayerRole role, double base, int runs, int wickets) {
        Player p = new Player();
        p.setName(name);
        p.setRole(role);
        p.setBasePrice(base);
        p.setRuns(runs);
        p.setWickets(wickets);
        p.setStatus(Player.PlayerStatus.AVAILABLE);
        return p;
    }
}
