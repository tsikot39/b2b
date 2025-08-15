package com.b2b.marketplace.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Product variation data transfer object")
public class ProductVariationDTO {

    @Schema(description = "Variation ID", example = "1")
    private Long id;

    @NotNull(message = "Product ID is required")
    @Schema(description = "Product ID", example = "1")
    private Long productId;

    @NotBlank(message = "Variation name is required")
    @Schema(description = "Variation name", example = "Large Size")
    private String name;

    @NotBlank(message = "SKU is required")
    @Schema(description = "Variation SKU", example = "ISP-001-L")
    private String sku;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    @Schema(description = "Variation price", example = "329.99")
    private BigDecimal price;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock quantity cannot be negative")
    @Schema(description = "Available stock quantity", example = "250")
    private Integer stockQuantity;

    @Schema(description = "Variation attributes")
    private List<ProductVariationAttributeDTO> attributes;

    @Builder.Default
    @Schema(description = "Is variation active", example = "true")
    private Boolean isActive = true;
}
