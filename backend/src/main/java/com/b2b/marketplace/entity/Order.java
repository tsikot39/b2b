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
import java.util.UUID;

/**
 * Order entity representing customer orders
 */
@Entity
@Table(name = "orders", indexes = {
    @Index(name = "idx_order_number", columnList = "order_number"),
    @Index(name = "idx_order_status", columnList = "status"),
    @Index(name = "idx_order_customer", columnList = "customer_id"),
    @Index(name = "idx_order_created_at", columnList = "created_at")
})
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Order number is required")
    @Column(name = "order_number", unique = true, nullable = false, length = 50)
    private String orderNumber;

    @NotNull(message = "Order status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus status = OrderStatus.PENDING;

    @NotNull(message = "Order type is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderType type = OrderType.PURCHASE;

    // Customer information
    @NotNull(message = "Customer is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    @NotNull(message = "Customer company is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_company_id", nullable = false)
    private Company customerCompany;

    // Order totals
    @NotNull(message = "Subtotal is required")
    @DecimalMin(value = "0.0", message = "Subtotal must be non-negative")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;

    @DecimalMin(value = "0.0", message = "Tax amount must be non-negative")
    @Column(name = "tax_amount", precision = 12, scale = 2)
    private BigDecimal taxAmount = BigDecimal.ZERO;

    @DecimalMin(value = "0.0", message = "Shipping amount must be non-negative")
    @Column(name = "shipping_amount", precision = 12, scale = 2)
    private BigDecimal shippingAmount = BigDecimal.ZERO;

    @DecimalMin(value = "0.0", message = "Discount amount must be non-negative")
    @Column(name = "discount_amount", precision = 12, scale = 2)
    private BigDecimal discountAmount = BigDecimal.ZERO;

    @NotNull(message = "Total amount is required")
    @DecimalMin(value = "0.0", message = "Total amount must be non-negative")
    @Column(name = "total_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    // Billing information
    @NotBlank(message = "Billing address is required")
    @Column(name = "billing_address", nullable = false, length = 200)
    private String billingAddress;

    @NotBlank(message = "Billing city is required")
    @Column(name = "billing_city", nullable = false, length = 50)
    private String billingCity;

    @NotBlank(message = "Billing state is required")
    @Column(name = "billing_state", nullable = false, length = 50)
    private String billingState;

    @NotBlank(message = "Billing postal code is required")
    @Column(name = "billing_postal_code", nullable = false, length = 20)
    private String billingPostalCode;

    @NotBlank(message = "Billing country is required")
    @Column(name = "billing_country", nullable = false, length = 50)
    private String billingCountry;

    // Shipping information
    @Column(name = "shipping_address", length = 200)
    private String shippingAddress;

    @Column(name = "shipping_city", length = 50)
    private String shippingCity;

    @Column(name = "shipping_state", length = 50)
    private String shippingState;

    @Column(name = "shipping_postal_code", length = 20)
    private String shippingPostalCode;

    @Column(name = "shipping_country", length = 50)
    private String shippingCountry;

    @Column(name = "shipping_method", length = 50)
    private String shippingMethod;

    @Column(name = "tracking_number", length = 100)
    private String trackingNumber;

    // Order dates
    @Column(name = "order_date", nullable = false)
    private LocalDateTime orderDate = LocalDateTime.now();

    @Column(name = "required_date")
    private LocalDateTime requiredDate;

    @Column(name = "shipped_date")
    private LocalDateTime shippedDate;

    @Column(name = "delivered_date")
    private LocalDateTime deliveredDate;

    @Column(name = "cancelled_date")
    private LocalDateTime cancelledDate;

    // Additional information
    @Column(name = "special_instructions", length = 1000)
    private String specialInstructions;

    @Column(name = "internal_notes", length = 1000)
    private String internalNotes;

    @Column(name = "payment_method", length = 50)
    private String paymentMethod;

    @Column(name = "payment_status", length = 20)
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    @Column(name = "payment_reference", length = 100)
    private String paymentReference;

    // Relationships
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderItem> orderItems = new ArrayList<>();

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderStatusHistory> statusHistory = new ArrayList<>();

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Version
    private Long version;

    // Constructors
    public Order(User customer, Company customerCompany) {
        this.customer = customer;
        this.customerCompany = customerCompany;
        this.orderNumber = generateOrderNumber();
        this.orderDate = LocalDateTime.now();
    }

    // Helper methods
    private String generateOrderNumber() {
        return "ORD-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public void calculateTotals() {
        this.subtotal = orderItems.stream()
            .map(item -> item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        this.totalAmount = subtotal
            .add(taxAmount != null ? taxAmount : BigDecimal.ZERO)
            .add(shippingAmount != null ? shippingAmount : BigDecimal.ZERO)
            .subtract(discountAmount != null ? discountAmount : BigDecimal.ZERO);
    }

    public Integer getTotalItems() {
        return orderItems.stream()
            .mapToInt(OrderItem::getQuantity)
            .sum();
    }

    public List<Company> getVendors() {
        return orderItems.stream()
            .map(item -> item.getProduct().getVendor())
            .distinct()
            .toList();
    }

    public List<OrderItem> getItemsByVendor(Company vendor) {
        return orderItems.stream()
            .filter(item -> item.getProduct().getVendor().equals(vendor))
            .toList();
    }

    public boolean canBeCancelled() {
        return status == OrderStatus.PENDING || status == OrderStatus.CONFIRMED;
    }

    public boolean canBeShipped() {
        return status == OrderStatus.CONFIRMED || status == OrderStatus.PROCESSING;
    }

    public boolean isCompleted() {
        return status == OrderStatus.DELIVERED || status == OrderStatus.COMPLETED;
    }

    public String getFullBillingAddress() {
        return String.format("%s, %s, %s %s, %s", 
            billingAddress, billingCity, billingState, billingPostalCode, billingCountry);
    }

    public String getFullShippingAddress() {
        if (shippingAddress == null) return getFullBillingAddress();
        return String.format("%s, %s, %s %s, %s", 
            shippingAddress, shippingCity, shippingState, shippingPostalCode, shippingCountry);
    }

    public void addStatusHistory(OrderStatus newStatus, String notes, User updatedBy) {
        OrderStatusHistory history = new OrderStatusHistory();
        history.setOrder(this);
        history.setFromStatus(this.status);
        history.setToStatus(newStatus);
        history.setNotes(notes);
        history.setUpdatedBy(updatedBy);
        history.setUpdatedAt(LocalDateTime.now());
        
        this.statusHistory.add(history);
        this.status = newStatus;
    }

    // Enums
    public enum OrderStatus {
        PENDING,
        CONFIRMED,
        PROCESSING,
        SHIPPED,
        DELIVERED,
        COMPLETED,
        CANCELLED,
        REFUNDED
    }

    public enum OrderType {
        PURCHASE,
        QUOTE,
        RETURN
    }

    public enum PaymentStatus {
        PENDING,
        PAID,
        PARTIALLY_PAID,
        REFUNDED,
        FAILED
    }
}
