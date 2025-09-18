package com.mtd.gaming_club.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "transactions")
public class Transaction {
    
    @Id
    private String id;
    
    @NotBlank(message = "Member ID is required")
    @Field("member_id")
    private String memberId;
    
    @NotBlank(message = "Game ID is required")
    @Field("game_id")
    private String gameId;
    
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
    private Double amount;
    
    @Field("transaction_date")
    private LocalDateTime date;
    
    // Constructor for creating transaction with auto-generated date
    public Transaction(String memberId, String gameId, Double amount) {
        this.memberId = memberId;
        this.gameId = gameId;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }
}
