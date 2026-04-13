package com.ipl.auction.controller;

import com.ipl.auction.dto.PlayerRequest;
import com.ipl.auction.model.Player;
import com.ipl.auction.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    // GET /api/players  → all players
    // GET /api/players?status=AVAILABLE  → filter by status
    // GET /api/players?role=BATSMAN  → filter by role
    @GetMapping
    public ResponseEntity<List<Player>> getPlayers(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String role) {

        if ("AVAILABLE".equalsIgnoreCase(status)) {
            return ResponseEntity.ok(playerService.getAvailablePlayers());
        }
        if (role != null) {
            return ResponseEntity.ok(playerService.getPlayersByRole(role));
        }
        return ResponseEntity.ok(playerService.getAllPlayers());
    }

    // GET /api/players/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Player> getPlayerById(@PathVariable Long id) {
        return ResponseEntity.ok(playerService.getPlayerById(id));
    }

    // POST /api/players
    @PostMapping
    public ResponseEntity<Player> createPlayer(@RequestBody PlayerRequest request) {
        return new ResponseEntity<>(playerService.createPlayer(request), HttpStatus.CREATED);
    }

    // PUT /api/players/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Player> updatePlayer(@PathVariable Long id, @RequestBody PlayerRequest request) {
        return ResponseEntity.ok(playerService.updatePlayer(id, request));
    }

    // DELETE /api/players/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlayer(@PathVariable Long id) {
        playerService.deletePlayer(id);
        return ResponseEntity.noContent().build();
    }
}
