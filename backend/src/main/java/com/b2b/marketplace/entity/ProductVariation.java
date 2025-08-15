package com.b2b.marketplace.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Product variation entity for different product variants
 */
@Entity
@Table(name = "product_variations", indexes = {
    @Index(name = "idx_variation_product_id", columnList = "product_id"),
    @Index(name = "idx_variation_sku", columnList = "sku")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class ProductVariation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "SKU is required")
    @Column(unique = true, nullable = false, length = 100)
    private String sku;

    @NotBlank(message = "Variation name is required")
    @Column(nullable = false, length = 200)
    private String name;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity = 0;

    @Column(name = "reserved_quantity", nullable = false)
    private Integer reservedQuantity = 0;

    @Column(precision = 8, scale = 3)
    private BigDecimal weight;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @OneToMany(mappedBy = "variation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProductVariationAttribute> attributes = new ArrayList<>();

    // Helper methods
    public Integer getAvailableQuantity() {
        return Math.max(0, stockQuantity - reservedQuantity);
    }

    public boolean isAvailable() {
        return isActive && stockQuantity > reservedQuantity;
    }

    public void reserveStock(Integer quantity) {
        this.reservedQuantity += quantity;
    }

    public void releaseReservedStock(Integer quantity) {
        this.reservedQuantity = Math.max(0, this.reservedQuantity - quantity);
    }

    public void reduceStock(Integer quantity) {
        this.stockQuantity = Math.max(0, this.stockQuantity - quantity);
        this.reservedQuantity = Math.max(0, this.reservedQuantity - quantity);
    }
}
