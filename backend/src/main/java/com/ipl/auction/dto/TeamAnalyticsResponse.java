package com.ipl.auction.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeamAnalyticsResponse {
    private Long teamId;
    private String teamName;
    private Double budget;
    private Integer playerCount;
    private Integer totalRuns;
    private Integer totalWickets;
    private Double totalSpent;
    private List<PlayerSummary> players;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class PlayerSummary {
        private String name;
        private String role;
        private Integer runs;
        private Integer wickets;
        private Double purchasePrice;
    }
}
