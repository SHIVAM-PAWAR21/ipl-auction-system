package com.ipl.auction.repository;

import com.ipl.auction.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {

    List<Player> findByStatus(Player.PlayerStatus status);

    List<Player> findByRole(Player.PlayerRole role);

    List<Player> findByStatusAndRole(Player.PlayerStatus status, Player.PlayerRole role);

    // Top players by runs (for analytics)
    @Query("SELECT p FROM Player p ORDER BY p.runs DESC")
    List<Player> findAllOrderByRunsDesc();

    // Top players by wickets (for analytics)
    @Query("SELECT p FROM Player p WHERE p.role = 'BOWLER' OR p.role = 'ALL_ROUNDER' ORDER BY p.wickets DESC")
    List<Player> findBowlersOrderByWicketsDesc();
}
