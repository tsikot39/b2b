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
@Schema(description = "Product variation attribute data transfer object")
public class ProductVariationAttributeDTO {

    @Schema(description = "Attribute ID", example = "1")
    private Long id;

    @NotNull(message = "Product variation ID is required")
    @Schema(description = "Product variation ID", example = "1")
    private Long productVariationId;

    @NotBlank(message = "Attribute name is required")
    @Schema(description = "Attribute name", example = "Color")
    private String attributeName;

    @NotBlank(message = "Attribute value is required")
    @Schema(description = "Attribute value", example = "Blue")
    private String attributeValue;
}
