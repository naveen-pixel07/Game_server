package com.mtd.gaming_club.service;

import com.mtd.gaming_club.entity.Collection;
import com.mtd.gaming_club.repository.CollectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class CollectionService {
    
    @Autowired
    private CollectionRepository collectionRepository;
    
    public List<Collection> getAllCollections() {
        return collectionRepository.findAllByOrderByDateDesc();
    }
    
    public Optional<Collection> getCollectionById(String id) {
        return collectionRepository.findById(id);
    }
    
    public Optional<Collection> getCollectionByDate(LocalDate date) {
        return collectionRepository.findByDate(date);
    }
    
    public List<Collection> getCollectionsByDateRange(LocalDate startDate, LocalDate endDate) {
        return collectionRepository.findByDateBetween(startDate, endDate);
    }
    
    public Collection createCollection(Collection collection) {
        if (collectionRepository.existsByDate(collection.getDate())) {
            throw new RuntimeException("Collection for date " + collection.getDate() + " already exists");
        }
        
        return collectionRepository.save(collection);
    }
    
    public Collection updateCollection(String id, Collection collectionDetails) {
        Collection collection = collectionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Collection not found with id: " + id));
        
        // Check if date is being changed and if it already exists
        if (!collection.getDate().equals(collectionDetails.getDate()) && 
            collectionRepository.existsByDate(collectionDetails.getDate())) {
            throw new RuntimeException("Collection for date " + collectionDetails.getDate() + " already exists");
        }
        
        collection.setAmount(collectionDetails.getAmount());
        collection.setDate(collectionDetails.getDate());
        
        return collectionRepository.save(collection);
    }
    
    public void deleteCollection(String id) {
        if (!collectionRepository.existsById(id)) {
            throw new RuntimeException("Collection not found with id: " + id);
        }
        collectionRepository.deleteById(id);
    }
}
