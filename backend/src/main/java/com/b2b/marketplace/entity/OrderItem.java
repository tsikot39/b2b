package com.b2b.marketplace.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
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

/**
 * Order item entity representing individual items in an order
 */
@Entity
@Table(name = "order_items", indexes = {
    @Index(name = "idx_order_item_order_id", columnList = "order_id"),
    @Index(name = "idx_order_item_product_id", columnList = "product_id")
})
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    @Column(nullable = false)
    private Integer quantity;

    @NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Unit price must be greater than 0")
    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @NotNull(message = "Total price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Total price must be greater than 0")
    @Column(name = "total_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPrice;

    @Column(name = "discount_amount", precision = 10, scale = 2)
    private BigDecimal discountAmount = BigDecimal.ZERO;

    @Column(name = "discount_percentage", precision = 5, scale = 2)
    private BigDecimal discountPercentage = BigDecimal.ZERO;

    // Product information (snapshot at time of order)
    @Column(name = "product_name", nullable = false, length = 200)
    private String productName;

    @Column(name = "product_sku", nullable = false, length = 100)
    private String productSku;

    @Column(name = "product_description", length = 1000)
    private String productDescription;

    @Column(name = "product_image_url", length = 500)
    private String productImageUrl;

    // Vendor information (snapshot at time of order)
    @Column(name = "vendor_name", nullable = false, length = 100)
    private String vendorName;

    @Column(name = "vendor_commission_rate", precision = 5, scale = 4)
    private BigDecimal vendorCommissionRate;

    @Column(name = "commission_amount", precision = 10, scale = 2)
    private BigDecimal commissionAmount;

    // Product variation information
    @Column(name = "variation_name", length = 200)
    private String variationName;

    @Column(name = "variation_attributes", length = 500)
    private String variationAttributes;

    // Fulfillment status
    @NotNull(message = "Fulfillment status is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "fulfillment_status", nullable = false, length = 20)
    private FulfillmentStatus fulfillmentStatus = FulfillmentStatus.PENDING;

    @Column(name = "shipped_quantity")
    private Integer shippedQuantity = 0;

    @Column(name = "delivered_quantity")
    private Integer deliveredQuantity = 0;

    @Column(name = "returned_quantity")
    private Integer returnedQuantity = 0;

    // Relationships
    @NotNull(message = "Order is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @NotNull(message = "Product is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_variation_id")
    private ProductVariation productVariation;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Constructors
    public OrderItem(Order order, Product product, Integer quantity, BigDecimal unitPrice) {
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalPrice = unitPrice.multiply(BigDecimal.valueOf(quantity));
        
        // Snapshot product information
        this.productName = product.getName();
        this.productSku = product.getSku();
        this.productDescription = product.getDescription();
        this.productImageUrl = product.getPrimaryImageUrl();
        
        // Snapshot vendor information
        this.vendorName = product.getVendor().getName();
        this.vendorCommissionRate = product.getVendor().getCommissionRate();
        if (this.vendorCommissionRate != null) {
            this.commissionAmount = this.totalPrice.multiply(this.vendorCommissionRate);
        }
    }

    public OrderItem(Order order, Product product, ProductVariation variation, Integer quantity, BigDecimal unitPrice) {
        this(order, product, quantity, unitPrice);
        this.productVariation = variation;
        this.variationName = variation.getName();
        
        // Build variation attributes string
        if (variation.getAttributes() != null && !variation.getAttributes().isEmpty()) {
            this.variationAttributes = variation.getAttributes().stream()
                .map(attr -> attr.getAttributeName() + ": " + attr.getAttributeValue())
                .reduce((a, b) -> a + ", " + b)
                .orElse("");
        }
    }

    // Helper methods
    public void calculateTotalPrice() {
        this.totalPrice = unitPrice.multiply(BigDecimal.valueOf(quantity))
            .subtract(discountAmount != null ? discountAmount : BigDecimal.ZERO);
    }

    public void applyDiscount(BigDecimal discountPercentage) {
        this.discountPercentage = discountPercentage;
        BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
        this.discountAmount = subtotal.multiply(discountPercentage.divide(BigDecimal.valueOf(100)));
        calculateTotalPrice();
    }

    public boolean isFullyFulfilled() {
        return deliveredQuantity != null && deliveredQuantity.equals(quantity);
    }

    public boolean isPartiallyFulfilled() {
        return deliveredQuantity != null && deliveredQuantity > 0 && deliveredQuantity < quantity;
    }

    public Integer getPendingQuantity() {
        int shipped = shippedQuantity != null ? shippedQuantity : 0;
        return quantity - shipped;
    }

    public BigDecimal getVendorAmount() {
        if (commissionAmount != null) {
            return totalPrice.subtract(commissionAmount);
        }
        return totalPrice;
    }

    // Enums
    public enum FulfillmentStatus {
        PENDING,
        PROCESSING,
        PARTIALLY_SHIPPED,
        SHIPPED,
        DELIVERED,
        CANCELLED,
        RETURNED
    }
}
