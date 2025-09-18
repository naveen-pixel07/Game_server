package com.mtd.gaming_club.repository;

import com.mtd.gaming_club.entity.Collection;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface CollectionRepository extends MongoRepository<Collection, String> {
    Optional<Collection> findByDate(LocalDate date);
    boolean existsByDate(LocalDate date);
    List<Collection> findByDateBetween(LocalDate startDate, LocalDate endDate);
    List<Collection> findAllByOrderByDateDesc();
}
