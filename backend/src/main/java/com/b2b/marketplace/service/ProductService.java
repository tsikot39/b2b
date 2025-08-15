package com.b2b.marketplace.service;

import com.b2b.marketplace.dto.*;
import com.b2b.marketplace.entity.*;
import com.b2b.marketplace.repository.ProductRepository;
import com.b2b.marketplace.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.criteria.Predicate;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProductService {

    private static final String PRODUCT_NOT_FOUND_MESSAGE = "Product not found with id: ";

    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public Page<ProductDTO> getAllProducts(String search, Long categoryId, Double minPrice, 
                                         Double maxPrice, Long companyId, Pageable pageable) {
        log.info("Getting all products with filters - search: {}, category: {}, price range: {}-{}, company: {}", 
                 search, categoryId, minPrice, maxPrice, companyId);

        Specification<Product> spec = createProductSpecification(search, categoryId, minPrice, maxPrice, companyId);
        Page<Product> products = productRepository.findAll(spec, pageable);
        
        List<ProductDTO> productDTOs = products.getContent().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return new PageImpl<>(productDTOs, pageable, products.getTotalElements());
    }

    @Transactional(readOnly = true)
    public ProductDTO getProductById(Long id) {
        log.info("Getting product by ID: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(PRODUCT_NOT_FOUND_MESSAGE + id));
        return convertToDTO(product);
    }

    @Transactional(readOnly = true)
    public List<ProductDTO> getFeaturedProducts() {
        log.info("Getting featured products");
        // Find active and approved products
        List<Product> featuredProducts = productRepository.findActiveApprovedProducts(Pageable.unpaged())
                .getContent()
                .stream()
                .limit(10) // Limit featured products
                .collect(Collectors.toList());
        return featuredProducts.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<ProductDTO> getProductsByCompany(Long companyId, Pageable pageable) {
        log.info("Getting products for company ID: {}", companyId);
        Page<Product> products = productRepository.findByVendorId(companyId, pageable);
        
        List<ProductDTO> productDTOs = products.getContent().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return new PageImpl<>(productDTOs, pageable, products.getTotalElements());
    }

    public ProductDTO createProduct(ProductDTO productDTO) {
        log.info("Creating new product: {}", productDTO.getName());
        
        Product product = convertToEntity(productDTO);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        product.setStatus(Product.ProductStatus.DRAFT);
        product.setApprovalStatus(Product.ApprovalStatus.PENDING);
        
        Product savedProduct = productRepository.save(product);
        return convertToDTO(savedProduct);
    }

    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
        log.info("Updating product with ID: {}", id);
        
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(PRODUCT_NOT_FOUND_MESSAGE + id));
        
        updateProductFields(existingProduct, productDTO);
        existingProduct.setUpdatedAt(LocalDateTime.now());
        
        Product updatedProduct = productRepository.save(existingProduct);
        return convertToDTO(updatedProduct);
    }

    public void deleteProduct(Long id) {
        log.info("Deleting product with ID: {}", id);
        
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(PRODUCT_NOT_FOUND_MESSAGE + id));
        
        // Soft delete - set status to DISCONTINUED
        product.setStatus(Product.ProductStatus.DISCONTINUED);
        product.setUpdatedAt(LocalDateTime.now());
        productRepository.save(product);
    }

    public ProductDTO toggleFeaturedStatus(Long id) {
        log.info("Toggling featured status for product ID: {}", id);
        
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(PRODUCT_NOT_FOUND_MESSAGE + id));
        
        // For now, we'll just update the timestamp - featured logic can be enhanced later
        product.setUpdatedAt(LocalDateTime.now());
        
        Product updatedProduct = productRepository.save(product);
        return convertToDTO(updatedProduct);
    }

    @Transactional(readOnly = true)
    public Page<ProductDTO> advancedSearch(String query, List<Long> categoryIds, Double minPrice, 
                                         Double maxPrice, String sortBy, String sortDirection, Pageable pageable) {
        log.info("Advanced product search with query: {}", query);
        
        Specification<Product> spec = createAdvancedSearchSpecification(query, categoryIds, minPrice, maxPrice);
        Page<Product> products = productRepository.findAll(spec, pageable);
        
        List<ProductDTO> productDTOs = products.getContent().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return new PageImpl<>(productDTOs, pageable, products.getTotalElements());
    }

    @Transactional(readOnly = true)
    public List<ProductTierDTO> getBulkDiscountTiers(Long productId) {
        log.info("Getting bulk discount tiers for product ID: {}", productId);
        
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(PRODUCT_NOT_FOUND_MESSAGE + productId));
        
        return product.getPricingTiers().stream()
                .map(this::convertTierToDTO)
                .collect(Collectors.toList());
    }

    // Private helper methods
    
    private Specification<Product> createProductSpecification(String search, Long categoryId, 
                                                            Double minPrice, Double maxPrice, Long companyId) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            
            // Only active products
            predicates.add(criteriaBuilder.equal(root.get("status"), Product.ProductStatus.ACTIVE));
            predicates.add(criteriaBuilder.equal(root.get("approvalStatus"), Product.ApprovalStatus.APPROVED));
            
            if (search != null && !search.trim().isEmpty()) {
                String searchPattern = "%" + search.toLowerCase() + "%";
                Predicate namePredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("name")), searchPattern);
                Predicate descPredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("description")), searchPattern);
                predicates.add(criteriaBuilder.or(namePredicate, descPredicate));
            }
            
            if (categoryId != null) {
                predicates.add(criteriaBuilder.equal(root.get("category").get("id"), categoryId));
            }
            
            if (minPrice != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("price"), 
                    BigDecimal.valueOf(minPrice)));
            }
            
            if (maxPrice != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), 
                    BigDecimal.valueOf(maxPrice)));
            }
            
            if (companyId != null) {
                predicates.add(criteriaBuilder.equal(root.get("vendor").get("id"), companyId));
            }
            
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
    
    private Specification<Product> createAdvancedSearchSpecification(String query, List<Long> categoryIds, 
                                                                   Double minPrice, Double maxPrice) {
        return (root, querySpec, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            
            // Only active and approved products
            predicates.add(criteriaBuilder.equal(root.get("status"), Product.ProductStatus.ACTIVE));
            predicates.add(criteriaBuilder.equal(root.get("approvalStatus"), Product.ApprovalStatus.APPROVED));
            
            if (query != null && !query.trim().isEmpty()) {
                String searchPattern = "%" + query.toLowerCase() + "%";
                Predicate namePredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("name")), searchPattern);
                Predicate descPredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("description")), searchPattern);
                Predicate skuPredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("sku")), searchPattern);
                predicates.add(criteriaBuilder.or(namePredicate, descPredicate, skuPredicate));
            }
            
            if (categoryIds != null && !categoryIds.isEmpty()) {
                predicates.add(root.get("category").get("id").in(categoryIds));
            }
            
            if (minPrice != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("price"), 
                    BigDecimal.valueOf(minPrice)));
            }
            
            if (maxPrice != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), 
                    BigDecimal.valueOf(maxPrice)));
            }
            
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    private ProductDTO convertToDTO(Product product) {
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .sku(product.getSku())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .weight(product.getWeight() != null ? product.getWeight().doubleValue() : null)
                .companyId(product.getVendor() != null ? product.getVendor().getId() : null)
                .companyName(product.getVendor() != null ? product.getVendor().getName() : null)
                .categoryId(product.getCategory() != null ? product.getCategory().getId() : null)
                .categoryName(product.getCategory() != null ? product.getCategory().getName() : null)
                .brandId(product.getBrand() != null ? product.getBrand().getId() : null)
                .brandName(product.getBrand() != null ? product.getBrand().getName() : null)
                .isActive(product.getStatus() == Product.ProductStatus.ACTIVE)
                .isFeatured(false) // Default value - can be enhanced later
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .status(product.getStatus().toString())
                .build();
    }

    private Product convertToEntity(ProductDTO dto) {
        Product product = new Product();
        updateProductFields(product, dto);
        return product;
    }

    private void updateProductFields(Product product, ProductDTO dto) {
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setSku(dto.getSku());
        product.setPrice(dto.getPrice());
        product.setStockQuantity(dto.getStockQuantity());
        
        if (dto.getWeight() != null) {
            product.setWeight(BigDecimal.valueOf(dto.getWeight()));
        }
    }

    private ProductTierDTO convertTierToDTO(ProductTier tier) {
        return ProductTierDTO.builder()
                .id(tier.getId())
                .productId(tier.getProduct().getId())
                .minQuantity(tier.getMinQuantity())
                .maxQuantity(null) // ProductTier entity doesn't have maxQuantity
                .pricePerUnit(tier.getPrice())
                .discountPercentage(tier.getDiscountPercentage() != null ? tier.getDiscountPercentage().doubleValue() : null)
                .tierName("Bulk Tier") // Default name
                .description("Bulk pricing tier")
                .isActive(true)
                .build();
    }
}
