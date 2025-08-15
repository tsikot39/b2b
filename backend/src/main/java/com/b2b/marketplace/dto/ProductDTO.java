package com.b2b.marketplace.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Product data transfer object")
public class ProductDTO {

    @Schema(description = "Product ID", example = "1")
    private Long id;

    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 255, message = "Product name must be between 2 and 255 characters")
    @Schema(description = "Product name", example = "Industrial Steel Pipes")
    private String name;

    @NotBlank(message = "Product description is required")
    @Size(min = 10, max = 2000, message = "Product description must be between 10 and 2000 characters")
    @Schema(description = "Product description", example = "High-quality industrial steel pipes for construction and manufacturing")
    private String description;

    @NotBlank(message = "Product SKU is required")
    @Schema(description = "Product SKU", example = "ISP-001-2024")
    private String sku;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    @Schema(description = "Product price", example = "299.99")
    private BigDecimal price;

    @NotNull(message = "Minimum order quantity is required")
    @Min(value = 1, message = "Minimum order quantity must be at least 1")
    @Schema(description = "Minimum order quantity", example = "10")
    private Integer minOrderQuantity;

    @Schema(description = "Maximum order quantity", example = "1000")
    private Integer maxOrderQuantity;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock quantity cannot be negative")
    @Schema(description = "Available stock quantity", example = "500")
    private Integer stockQuantity;

    @Schema(description = "Product unit (e.g., pieces, kg, meters)", example = "pieces")
    private String unit;

    @Schema(description = "Product weight in kg", example = "2.5")
    private Double weight;

    @Schema(description = "Product dimensions", example = "100x50x25 cm")
    private String dimensions;

    @NotNull(message = "Company ID is required")
    @Schema(description = "Company ID that owns this product", example = "1")
    private Long companyId;

    @Schema(description = "Company name", example = "Steel Works Inc.")
    private String companyName;

    @Schema(description = "Category ID", example = "1")
    private Long categoryId;

    @Schema(description = "Category name", example = "Industrial Materials")
    private String categoryName;

    @Schema(description = "Brand ID", example = "1")
    private Long brandId;

    @Schema(description = "Brand name", example = "SteelPro")
    private String brandName;

    @Builder.Default
    @Schema(description = "Is product active", example = "true")
    private Boolean isActive = true;

    @Builder.Default
    @Schema(description = "Is product featured", example = "false")
    private Boolean isFeatured = false;

    @Schema(description = "Product images")
    private List<ProductImageDTO> images;

    @Schema(description = "Product variations")
    private List<ProductVariationDTO> variations;

    @Schema(description = "Bulk discount tiers")
    private List<ProductTierDTO> bulkDiscountTiers;

    @Schema(description = "Product tags", example = "[\"industrial\", \"steel\", \"construction\"]")
    private List<String> tags;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "Creation timestamp", example = "2024-01-15 10:30:00")
    private LocalDateTime createdAt;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "Last update timestamp", example = "2024-01-15 14:20:00")
    private LocalDateTime updatedAt;

    @Schema(description = "Lead time in days", example = "7")
    private Integer leadTimeDays;

    @Schema(description = "Product rating (1-5)", example = "4.5")
    private Double rating;

    @Schema(description = "Number of reviews", example = "23")
    private Integer reviewCount;

    @Schema(description = "Product status", example = "AVAILABLE", allowableValues = {"AVAILABLE", "OUT_OF_STOCK", "DISCONTINUED"})
    private String status;
}
