package com.b2b.marketplace.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Product variation attribute entity (e.g., Color: Red, Size: Large)
 */
@Entity
@Table(name = "product_variation_attributes", indexes = {
    @Index(name = "idx_attr_variation_id", columnList = "variation_id"),
    @Index(name = "idx_attr_name_value", columnList = "attribute_name, attribute_value")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class ProductVariationAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Attribute name is required")
    @Column(name = "attribute_name", nullable = false, length = 100)
    private String attributeName;

    @NotBlank(message = "Attribute value is required")
    @Column(name = "attribute_value", nullable = false, length = 100)
    private String attributeValue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "variation_id", nullable = false)
    private ProductVariation variation;

    // Constructor
    public ProductVariationAttribute(String attributeName, String attributeValue, ProductVariation variation) {
        this.attributeName = attributeName;
        this.attributeValue = attributeValue;
        this.variation = variation;
    }
}
