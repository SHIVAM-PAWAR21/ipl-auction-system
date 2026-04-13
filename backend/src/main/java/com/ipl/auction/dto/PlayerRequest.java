package com.ipl.auction.dto;

import com.ipl.auction.model.Player;
import lombok.Data;

@Data
public class PlayerRequest {
    private String name;
    private Player.PlayerRole role;
    private Double basePrice;
    private Integer runs;
    private Integer wickets;
}
