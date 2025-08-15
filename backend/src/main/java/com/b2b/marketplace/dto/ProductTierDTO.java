package com.b2b.marketplace.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Product tier for bulk discounts")
public class ProductTierDTO {

    @Schema(description = "Tier ID", example = "1")
    private Long id;

    @NotNull(message = "Product ID is required")
    @Schema(description = "Product ID", example = "1")
    private Long productId;

    @NotNull(message = "Minimum quantity is required")
    @Min(value = 1, message = "Minimum quantity must be at least 1")
    @Schema(description = "Minimum quantity for this tier", example = "100")
    private Integer minQuantity;

    @Schema(description = "Maximum quantity for this tier", example = "499")
    private Integer maxQuantity;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    @Schema(description = "Price per unit for this tier", example = "249.99")
    private BigDecimal pricePerUnit;

    @Schema(description = "Discount percentage", example = "15.0")
    private Double discountPercentage;

    @Schema(description = "Tier name", example = "Bulk Discount - 100+ units")
    private String tierName;

    @Schema(description = "Tier description", example = "Save 15% when ordering 100 or more units")
    private String description;

    @Builder.Default
    @Schema(description = "Is tier active", example = "true")
    private Boolean isActive = true;
}
