package com.b2b.marketplace.repository;

import com.b2b.marketplace.entity.Product;
import com.b2b.marketplace.entity.Product.ProductStatus;
import com.b2b.marketplace.entity.Product.ApprovalStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Product entity
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    /**
     * Find product by SKU
     */
    Optional<Product> findBySku(String sku);

    /**
     * Check if SKU exists
     */
    boolean existsBySku(String sku);

    /**
     * Find products by vendor ID
     */
    Page<Product> findByVendorId(Long vendorId, Pageable pageable);

    /**
     * Find products by category ID
     */
    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);

    /**
     * Find products by brand ID
     */
    Page<Product> findByBrandId(Long brandId, Pageable pageable);

    /**
     * Find products by status
     */
    Page<Product> findByStatus(ProductStatus status, Pageable pageable);

    /**
     * Find products by approval status
     */
    Page<Product> findByApprovalStatus(ApprovalStatus approvalStatus, Pageable pageable);

    /**
     * Find active and approved products
     */
    @Query("SELECT p FROM Product p WHERE p.status = 'ACTIVE' AND p.approvalStatus = 'APPROVED'")
    Page<Product> findActiveApprovedProducts(Pageable pageable);

    /**
     * Find products by name containing (case insensitive)
     */
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);

    /**
     * Find products by price range
     */
    Page<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);

    /**
     * Find products in stock
     */
    @Query("SELECT p FROM Product p WHERE p.trackInventory = false OR (p.stockQuantity - p.reservedQuantity) > 0")
    Page<Product> findInStockProducts(Pageable pageable);

    /**
     * Find low stock products
     */
    @Query("SELECT p FROM Product p WHERE p.trackInventory = true AND p.stockQuantity <= p.lowStockThreshold")
    List<Product> findLowStockProducts();

    /**
     * Find out of stock products
     */
    @Query("SELECT p FROM Product p WHERE p.trackInventory = true AND (p.stockQuantity - p.reservedQuantity) <= 0")
    List<Product> findOutOfStockProducts();

    /**
     * Search products by multiple criteria
     */
    @Query("SELECT p FROM Product p WHERE " +
           "(:search IS NULL OR " +
           "LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(p.sku) LIKE LOWER(CONCAT('%', :search, '%'))) AND " +
           "(:categoryId IS NULL OR p.category.id = :categoryId) AND " +
           "(:brandId IS NULL OR p.brand.id = :brandId) AND " +
           "(:vendorId IS NULL OR p.vendor.id = :vendorId) AND " +
           "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
           "(:inStock IS NULL OR :inStock = false OR " +
           "(p.trackInventory = false OR (p.stockQuantity - p.reservedQuantity) > 0))")
    Page<Product> searchProducts(
        @Param("search") String search,
        @Param("categoryId") Long categoryId,
        @Param("brandId") Long brandId,
        @Param("vendorId") Long vendorId,
        @Param("minPrice") BigDecimal minPrice,
        @Param("maxPrice") BigDecimal maxPrice,
        @Param("inStock") Boolean inStock,
        Pageable pageable
    );

    /**
     * Find products by vendor and status
     */
    Page<Product> findByVendorIdAndStatus(Long vendorId, ProductStatus status, Pageable pageable);

    /**
     * Find products by vendor and approval status
     */
    Page<Product> findByVendorIdAndApprovalStatus(Long vendorId, ApprovalStatus approvalStatus, Pageable pageable);

    /**
     * Find recently added products
     */
    Page<Product> findByCreatedAtAfter(LocalDateTime date, Pageable pageable);

    /**
     * Find featured products (you might want to add a featured flag to Product entity)
     */
    @Query("SELECT p FROM Product p WHERE p.status = 'ACTIVE' AND p.approvalStatus = 'APPROVED' " +
           "ORDER BY p.createdAt DESC")
    Page<Product> findFeaturedProducts(Pageable pageable);

    /**
     * Count products by vendor
     */
    long countByVendorId(Long vendorId);

    /**
     * Count products by status
     */
    long countByStatus(ProductStatus status);

    /**
     * Count products by approval status
     */
    long countByApprovalStatus(ApprovalStatus approvalStatus);

    /**
     * Count products by vendor and status
     */
    long countByVendorIdAndStatus(Long vendorId, ProductStatus status);

    /**
     * Count products by vendor and approval status
     */
    long countByVendorIdAndApprovalStatus(Long vendorId, ApprovalStatus approvalStatus);

    /**
     * Find products needing approval
     */
    @Query("SELECT p FROM Product p WHERE p.approvalStatus = 'PENDING' OR p.approvalStatus = 'NEEDS_REVIEW'")
    Page<Product> findProductsNeedingApproval(Pageable pageable);

    /**
     * Find related products (same category, different vendor)
     */
    @Query("SELECT p FROM Product p WHERE p.category.id = :categoryId AND p.vendor.id != :vendorId " +
           "AND p.status = 'ACTIVE' AND p.approvalStatus = 'APPROVED'")
    Page<Product> findRelatedProducts(@Param("categoryId") Long categoryId, @Param("vendorId") Long vendorId, Pageable pageable);

    /**
     * Find products by vendor and category
     */
    Page<Product> findByVendorIdAndCategoryId(Long vendorId, Long categoryId, Pageable pageable);

    /**
     * Update product stock
     */
    @Query("UPDATE Product p SET p.stockQuantity = :stockQuantity WHERE p.id = :productId")
    void updateStock(@Param("productId") Long productId, @Param("stockQuantity") Integer stockQuantity);

    /**
     * Reserve product stock
     */
    @Query("UPDATE Product p SET p.reservedQuantity = p.reservedQuantity + :quantity WHERE p.id = :productId")
    void reserveStock(@Param("productId") Long productId, @Param("quantity") Integer quantity);

    /**
     * Release reserved stock
     */
    @Query("UPDATE Product p SET p.reservedQuantity = p.reservedQuantity - :quantity WHERE p.id = :productId AND p.reservedQuantity >= :quantity")
    void releaseReservedStock(@Param("productId") Long productId, @Param("quantity") Integer quantity);

    /**
     * Update product status
     */
    @Query("UPDATE Product p SET p.status = :status WHERE p.id = :productId")
    void updateStatus(@Param("productId") Long productId, @Param("status") ProductStatus status);

    /**
     * Update approval status
     */
    @Query("UPDATE Product p SET p.approvalStatus = :approvalStatus, p.approvedAt = :approvedAt, p.approvedBy.id = :approvedBy " +
           "WHERE p.id = :productId")
    void updateApprovalStatus(
        @Param("productId") Long productId,
        @Param("approvalStatus") ApprovalStatus approvalStatus,
        @Param("approvedAt") LocalDateTime approvedAt,
        @Param("approvedBy") Long approvedBy
    );

    /**
     * Find products with tier pricing
     */
    @Query("SELECT p FROM Product p WHERE p.hasTierPricing = true")
    Page<Product> findProductsWithTierPricing(Pageable pageable);

    /**
     * Find products by search keywords
     */
    @Query("SELECT p FROM Product p WHERE p.searchKeywords IS NOT NULL AND " +
           "LOWER(p.searchKeywords) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Product> findBySearchKeywords(@Param("keyword") String keyword, Pageable pageable);

    /**
     * Get product statistics by vendor
     */
    @Query("SELECT " +
           "COUNT(p) as totalProducts, " +
           "COUNT(CASE WHEN p.status = 'ACTIVE' THEN 1 END) as activeProducts, " +
           "COUNT(CASE WHEN p.approvalStatus = 'PENDING' THEN 1 END) as pendingProducts, " +
           "AVG(p.price) as averagePrice " +
           "FROM Product p WHERE p.vendor.id = :vendorId")
    Object[] getProductStatsByVendor(@Param("vendorId") Long vendorId);
}
