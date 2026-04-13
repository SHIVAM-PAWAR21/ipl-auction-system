package com.ipl.auction.dto;

import lombok.Data;

@Data
public class BidRequest {
    private Long playerId;
    private Long teamId;
    private Double bidAmount;
}
