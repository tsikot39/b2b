package com.b2b.marketplace.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Product entity representing products in the marketplace
 */
@Entity
@Table(name = "products", indexes = {
    @Index(name = "idx_product_sku", columnList = "sku"),
    @Index(name = "idx_product_status", columnList = "status"),
    @Index(name = "idx_product_vendor", columnList = "vendor_id"),
    @Index(name = "idx_product_category", columnList = "category_id"),
    @Index(name = "idx_product_created_at", columnList = "created_at")
})
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    @Column(nullable = false, length = 200)
    private String name;

    @NotBlank(message = "SKU is required")
    @Column(unique = true, nullable = false, length = 100)
    private String sku;

    @Column(length = 2000)
    private String description;

    @Column(name = "short_description", length = 500)
    private String shortDescription;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "wholesale_price", precision = 10, scale = 2)
    private BigDecimal wholesalePrice;

    @Column(name = "cost_price", precision = 10, scale = 2)
    private BigDecimal costPrice;

    @Column(name = "compare_at_price", precision = 10, scale = 2)
    private BigDecimal compareAtPrice;

    @NotNull(message = "Product status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProductStatus status = ProductStatus.DRAFT;

    @Column(name = "approval_status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private ApprovalStatus approvalStatus = ApprovalStatus.PENDING;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by")
    private User approvedBy;

    // Inventory management
    @Column(name = "track_inventory", nullable = false)
    private Boolean trackInventory = true;

    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity = 0;

    @Column(name = "reserved_quantity", nullable = false)
    private Integer reservedQuantity = 0;

    @Column(name = "low_stock_threshold")
    private Integer lowStockThreshold = 10;

    @Column(name = "allow_backorder", nullable = false)
    private Boolean allowBackorder = false;

    // Physical properties
    @Column(precision = 8, scale = 3)
    private BigDecimal weight;

    @Column(name = "weight_unit", length = 10)
    private String weightUnit = "kg";

    @Column(name = "length", precision = 8, scale = 3)
    private BigDecimal length;

    @Column(name = "width", precision = 8, scale = 3)
    private BigDecimal width;

    @Column(name = "height", precision = 8, scale = 3)
    private BigDecimal height;

    @Column(name = "dimension_unit", length = 10)
    private String dimensionUnit = "cm";

    // SEO and metadata
    @Column(name = "meta_title", length = 200)
    private String metaTitle;

    @Column(name = "meta_description", length = 500)
    private String metaDescription;

    @Column(name = "search_keywords", length = 500)
    private String searchKeywords;

    // Pricing tiers for bulk orders
    @Column(name = "has_tier_pricing", nullable = false)
    private Boolean hasTierPricing = false;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProductTier> pricingTiers = new ArrayList<>();

    // Product images
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProductImage> images = new ArrayList<>();

    // Product variations
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProductVariation> variations = new ArrayList<>();

    // Relationships
    @NotNull(message = "Vendor is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendor_id", nullable = false)
    private Company vendor;

    @NotNull(message = "Category is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    // Audit fields
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by")
    private User updatedBy;

    @Version
    private Long version;

    // Helper methods
    public boolean isAvailable() {
        return status == ProductStatus.ACTIVE && 
               approvalStatus == ApprovalStatus.APPROVED &&
               (stockQuantity > reservedQuantity || allowBackorder);
    }

    public boolean isLowStock() {
        return trackInventory && stockQuantity <= lowStockThreshold;
    }

    public Integer getAvailableQuantity() {
        return Math.max(0, stockQuantity - reservedQuantity);
    }

    public BigDecimal getPriceForQuantity(Integer quantity) {
        if (!hasTierPricing || pricingTiers.isEmpty()) {
            return price;
        }

        return pricingTiers.stream()
            .filter(tier -> quantity >= tier.getMinQuantity())
            .max((t1, t2) -> t1.getMinQuantity().compareTo(t2.getMinQuantity()))
            .map(ProductTier::getPrice)
            .orElse(price);
    }

    public String getPrimaryImageUrl() {
        return images.stream()
            .filter(ProductImage::getIsPrimary)
            .findFirst()
            .map(ProductImage::getImageUrl)
            .orElse(null);
    }

    public void reserveStock(Integer quantity) {
        if (trackInventory) {
            this.reservedQuantity += quantity;
        }
    }

    public void releaseReservedStock(Integer quantity) {
        if (trackInventory) {
            this.reservedQuantity = Math.max(0, this.reservedQuantity - quantity);
        }
    }

    public void reduceStock(Integer quantity) {
        if (trackInventory) {
            this.stockQuantity = Math.max(0, this.stockQuantity - quantity);
            this.reservedQuantity = Math.max(0, this.reservedQuantity - quantity);
        }
    }

    // Enums
    public enum ProductStatus {
        DRAFT,
        ACTIVE,
        INACTIVE,
        DISCONTINUED,
        OUT_OF_STOCK
    }

    public enum ApprovalStatus {
        PENDING,
        APPROVED,
        REJECTED,
        NEEDS_REVIEW
    }
}
