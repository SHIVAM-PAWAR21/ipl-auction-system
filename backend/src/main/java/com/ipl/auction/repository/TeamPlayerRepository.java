package com.ipl.auction.repository;

import com.ipl.auction.model.TeamPlayer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamPlayerRepository extends JpaRepository<TeamPlayer, Long> {

    List<TeamPlayer> findByTeamId(Long teamId);

    @Query("SELECT COALESCE(SUM(tp.purchasePrice), 0) FROM TeamPlayer tp WHERE tp.team.id = :teamId")
    Double getTotalSpentByTeam(@Param("teamId") Long teamId);

    boolean existsByPlayerId(Long playerId);
}
