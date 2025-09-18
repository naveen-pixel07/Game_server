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
@Document(collection = "recharges")
public class Recharge {
    
    @Id
    private String id;
    
    @NotBlank(message = "Member ID is required")
    @Field("member_id")
    private String memberId;
    
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "100.0", inclusive = true, message = "Recharge amount must be at least 100")
    @DecimalMax(value = "2000.0", inclusive = true, message = "Recharge amount cannot exceed 2000")
    private Double amount;
    
    @Field("recharge_date")
    private LocalDateTime date;
    
    // Constructor for creating recharge with auto-generated date
    public Recharge(String memberId, Double amount) {
        this.memberId = memberId;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }
}
