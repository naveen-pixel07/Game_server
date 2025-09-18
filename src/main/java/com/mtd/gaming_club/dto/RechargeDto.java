package com.mtd.gaming_club.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RechargeDto {
    
    @NotBlank(message = "Member ID is required")
    private String memberId;
    
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "100.0", inclusive = true, message = "Recharge amount must be at least 100")
    @DecimalMax(value = "2000.0", inclusive = true, message = "Recharge amount cannot exceed 2000")
    private Double amount;
}
