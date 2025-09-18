package com.mtd.gaming_club.controller;

import com.mtd.gaming_club.dto.CollectionDto;
import com.mtd.gaming_club.entity.Collection;
import com.mtd.gaming_club.service.CollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/collections")
@CrossOrigin(origins = "*")
public class CollectionController {
    
    @Autowired
    private CollectionService collectionService;
    
    @GetMapping
    public ResponseEntity<List<Collection>> getAllCollections() {
        List<Collection> collections = collectionService.getAllCollections();
        return ResponseEntity.ok(collections);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Collection> getCollectionById(@PathVariable String id) {
        Optional<Collection> collection = collectionService.getCollectionById(id);
        return collection.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/date/{date}")
    public ResponseEntity<Collection> getCollectionByDate(@PathVariable LocalDate date) {
        Optional<Collection> collection = collectionService.getCollectionByDate(date);
        return collection.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/range")
    public ResponseEntity<List<Collection>> getCollectionsByDateRange(
            @RequestParam LocalDate startDate, 
            @RequestParam LocalDate endDate) {
        List<Collection> collections = collectionService.getCollectionsByDateRange(startDate, endDate);
        return ResponseEntity.ok(collections);
    }
    
    @PostMapping
    public ResponseEntity<Collection> createCollection(@Valid @RequestBody CollectionDto collectionDto) {
        try {
            Collection collection;
            if (collectionDto.getDate() != null) {
                collection = new Collection(collectionDto.getAmount(), collectionDto.getDate());
            } else {
                collection = new Collection(collectionDto.getAmount());
            }
            
            Collection createdCollection = collectionService.createCollection(collection);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCollection);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Collection> updateCollection(@PathVariable String id, @Valid @RequestBody CollectionDto collectionDto) {
        try {
            Collection collection = new Collection();
            collection.setAmount(collectionDto.getAmount());
            collection.setDate(collectionDto.getDate() != null ? collectionDto.getDate() : LocalDate.now());
            
            Collection updatedCollection = collectionService.updateCollection(id, collection);
            return ResponseEntity.ok(updatedCollection);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCollection(@PathVariable String id) {
        try {
            collectionService.deleteCollection(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
