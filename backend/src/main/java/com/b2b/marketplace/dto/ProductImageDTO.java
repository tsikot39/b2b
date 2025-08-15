package com.b2b.marketplace.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Product image data transfer object")
public class ProductImageDTO {

    @Schema(description = "Image ID", example = "1")
    private Long id;

    @NotNull(message = "Product ID is required")
    @Schema(description = "Product ID", example = "1")
    private Long productId;

    @NotBlank(message = "Image URL is required")
    @Schema(description = "Image URL", example = "https://example.com/images/product1.jpg")
    private String imageUrl;

    @Schema(description = "Alt text for image", example = "Industrial steel pipe front view")
    private String altText;

    @Builder.Default
    @Schema(description = "Is primary image", example = "true")
    private Boolean isPrimary = false;

    @Builder.Default
    @Schema(description = "Display order", example = "1")
    private Integer displayOrder = 0;
}
