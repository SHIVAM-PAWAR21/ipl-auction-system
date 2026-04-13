package com.ipl.auction.controller;

import com.ipl.auction.dto.BidRequest;
import com.ipl.auction.dto.TeamAnalyticsResponse;
import com.ipl.auction.model.Player;
import com.ipl.auction.model.TeamPlayer;
import com.ipl.auction.service.AuctionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auction")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuctionController {

    private final AuctionService auctionService;

    // POST /api/auction/bid  → Place a bid
    @PostMapping("/bid")
    public ResponseEntity<TeamPlayer> placeBid(@RequestBody BidRequest request) {
        return ResponseEntity.ok(auctionService.placeBid(request));
    }

    // GET /api/auction/squad/{teamId}  → Get team squad
    @GetMapping("/squad/{teamId}")
    public ResponseEntity<List<TeamPlayer>> getTeamSquad(@PathVariable Long teamId) {
        return ResponseEntity.ok(auctionService.getTeamSquad(teamId));
    }

    // GET /api/auction/analytics/top-batsmen?limit=5
    @GetMapping("/analytics/top-batsmen")
    public ResponseEntity<List<Player>> getTopBatsmen(
            @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(auctionService.getTopBatsmen(limit));
    }

    // GET /api/auction/analytics/top-bowlers?limit=5
    @GetMapping("/analytics/top-bowlers")
    public ResponseEntity<List<Player>> getTopBowlers(
            @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(auctionService.getTopBowlers(limit));
    }

    // GET /api/auction/analytics/teams
    @GetMapping("/analytics/teams")
    public ResponseEntity<List<TeamAnalyticsResponse>> getTeamAnalytics() {
        return ResponseEntity.ok(auctionService.getTeamAnalytics());
    }
}
