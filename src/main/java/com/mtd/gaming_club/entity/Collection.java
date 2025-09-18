package com.mtd.gaming_club.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.index.Indexed;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "collections")
public class Collection {
    
    @Id
    private String id;
    
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
    private Double amount;
    
    @NotNull(message = "Date is required")
    @Indexed(unique = true)
    @Field("collection_date")
    private LocalDate date;
    
    // Constructor for creating collection with current date
    public Collection(Double amount) {
        this.amount = amount;
        this.date = LocalDate.now();
    }
    
    // Constructor for creating collection with specific date
    public Collection(Double amount, LocalDate date) {
        this.amount = amount;
        this.date = date;
    }
}
