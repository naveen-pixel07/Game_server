package com.mtd.gaming_club.dto;

import com.mtd.gaming_club.enums.GameStatus;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GameDto {
    
    @NotBlank(message = "Game name is required")
    @Size(min = 2, max = 100, message = "Game name must be between 2 and 100 characters")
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
    private Integer duration;
    
    @NotNull(message = "Minimum player count is required")
    @Min(value = 1, message = "Minimum player count must be at least 1")
    private Integer minPlayerCount;
    
    @NotNull(message = "Maximum player count is required")
    @Min(value = 1, message = "Maximum player count must be at least 1")
    private Integer maxPlayerCount;
    
    @Min(value = 1, message = "Player count multiple must be at least 1")
    private Integer playerCountMultiple = 1;
}
