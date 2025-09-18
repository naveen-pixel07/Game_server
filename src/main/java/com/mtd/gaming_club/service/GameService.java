package com.mtd.gaming_club.service;

import com.mtd.gaming_club.entity.Game;
import com.mtd.gaming_club.enums.GameStatus;
import com.mtd.gaming_club.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class GameService {
    
    @Autowired
    private GameRepository gameRepository;
    
    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }
    
    public Optional<Game> getGameById(String id) {
        return gameRepository.findById(id);
    }
    
    public Optional<Game> getGameByName(String name) {
        return gameRepository.findByName(name);
    }
    
    public List<Game> getGamesByStatus(GameStatus status) {
        return gameRepository.findByStatusOrderByNameAsc(status);
    }
    
    public Game createGame(Game game) {
        if (gameRepository.existsByName(game.getName())) {
            throw new RuntimeException("Game with name " + game.getName() + " already exists");
        }
        
        // Validate player count constraints
        if (game.getMinPlayerCount() > game.getMaxPlayerCount()) {
            throw new RuntimeException("Minimum player count cannot be greater than maximum player count");
        }
        
        return gameRepository.save(game);
    }
    
    public Game updateGame(String id, Game gameDetails) {
        Game game = gameRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Game not found with id: " + id));
        
        // Check if name is being changed and if it already exists
        if (!game.getName().equals(gameDetails.getName()) && 
            gameRepository.existsByName(gameDetails.getName())) {
            throw new RuntimeException("Game with name " + gameDetails.getName() + " already exists");
        }
        
        // Validate player count constraints
        if (gameDetails.getMinPlayerCount() > gameDetails.getMaxPlayerCount()) {
            throw new RuntimeException("Minimum player count cannot be greater than maximum player count");
        }
        
        game.setName(gameDetails.getName());
        game.setPrice(gameDetails.getPrice());
        game.setDescription(gameDetails.getDescription());
        game.setStatus(gameDetails.getStatus());
        game.setDuration(gameDetails.getDuration());
        game.setMinPlayerCount(gameDetails.getMinPlayerCount());
        game.setMaxPlayerCount(gameDetails.getMaxPlayerCount());
        game.setPlayerCountMultiple(gameDetails.getPlayerCountMultiple());
        
        return gameRepository.save(game);
    }
    
    public void deleteGame(String id) {
        if (!gameRepository.existsById(id)) {
            throw new RuntimeException("Game not found with id: " + id);
        }
        gameRepository.deleteById(id);
    }
    
    public Game updateGameStatus(String id, GameStatus status) {
        Game game = gameRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Game not found with id: " + id));
        
        game.setStatus(status);
        return gameRepository.save(game);
    }
}
