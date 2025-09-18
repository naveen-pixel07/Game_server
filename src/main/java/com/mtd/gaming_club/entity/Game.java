package com.mtd.gaming_club.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.mtd.gaming_club.enums.GameStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "games")
public class Game {
    
    @Id
    private String id;
    
    @NotBlank(message = "Game name is required")
    @Size(min = 2, max = 100, message = "Game name must be between 2 and 100 characters")
    @Indexed(unique = true)
    private String name;
    
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private Double price;
    
    @NotBlank(message = "Description is required")
    @Size(min = 10, max = 500, message = "Description must be between 10 and 500 characters")
    private String description;
    
    @NotNull(message = "Status is required")
    private GameStatus status;
    
    @Min(value = 1, message = "Duration must be at least 1 minute")
    @Max(value = 480, message = "Duration cannot exceed 480 minutes (8 hours)")
    private Integer duration; // in minutes
    
    @NotNull(message = "Minimum player count is required")
    @Min(value = 1, message = "Minimum player count must be at least 1")
    private Integer minPlayerCount;
    
    @NotNull(message = "Maximum player count is required")
    @Min(value = 1, message = "Maximum player count must be at least 1")
    private Integer maxPlayerCount;
    
    @Min(value = 1, message = "Player count multiple must be at least 1")
    private Integer playerCountMultiple = 1; // Default to 1 if not specified
}
