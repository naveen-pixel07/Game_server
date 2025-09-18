package com.mtd.gaming_club.repository;

import com.mtd.gaming_club.entity.Game;
import com.mtd.gaming_club.enums.GameStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface GameRepository extends MongoRepository<Game, String> {
    Optional<Game> findByName(String name);
    boolean existsByName(String name);
    List<Game> findByStatus(GameStatus status);
    List<Game> findByStatusOrderByNameAsc(GameStatus status);
}
