package com.mtd.gaming_club.controller;

import com.mtd.gaming_club.dto.GameDto;
import com.mtd.gaming_club.entity.Game;
import com.mtd.gaming_club.enums.GameStatus;
import com.mtd.gaming_club.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "*")
public class GameController {
    
    @Autowired
    private GameService gameService;
    
    @GetMapping
    public ResponseEntity<List<Game>> getAllGames() {
        List<Game> games = gameService.getAllGames();
        return ResponseEntity.ok(games);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Game> getGameById(@PathVariable String id) {
        Optional<Game> game = gameService.getGameById(id);
        return game.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<Game> getGameByName(@PathVariable String name) {
        Optional<Game> game = gameService.getGameByName(name);
        return game.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Game>> getGamesByStatus(@PathVariable GameStatus status) {
        List<Game> games = gameService.getGamesByStatus(status);
        return ResponseEntity.ok(games);
    }
    
    @PostMapping
    public ResponseEntity<Game> createGame(@Valid @RequestBody GameDto gameDto) {
        try {
            Game game = new Game();
            game.setName(gameDto.getName());
            game.setPrice(gameDto.getPrice());
            game.setDescription(gameDto.getDescription());
            game.setStatus(gameDto.getStatus());
            game.setDuration(gameDto.getDuration());
            game.setMinPlayerCount(gameDto.getMinPlayerCount());
            game.setMaxPlayerCount(gameDto.getMaxPlayerCount());
            game.setPlayerCountMultiple(gameDto.getPlayerCountMultiple());
            
            Game createdGame = gameService.createGame(game);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdGame);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Game> updateGame(@PathVariable String id, @Valid @RequestBody GameDto gameDto) {
        try {
            Game game = new Game();
            game.setName(gameDto.getName());
            game.setPrice(gameDto.getPrice());
            game.setDescription(gameDto.getDescription());
            game.setStatus(gameDto.getStatus());
            game.setDuration(gameDto.getDuration());
            game.setMinPlayerCount(gameDto.getMinPlayerCount());
            game.setMaxPlayerCount(gameDto.getMaxPlayerCount());
            game.setPlayerCountMultiple(gameDto.getPlayerCountMultiple());
            
            Game updatedGame = gameService.updateGame(id, game);
            return ResponseEntity.ok(updatedGame);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGame(@PathVariable String id) {
        try {
            gameService.deleteGame(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PatchMapping("/{id}/status")
    public ResponseEntity<Game> updateGameStatus(@PathVariable String id, @RequestParam GameStatus status) {
        try {
            Game updatedGame = gameService.updateGameStatus(id, status);
            return ResponseEntity.ok(updatedGame);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
