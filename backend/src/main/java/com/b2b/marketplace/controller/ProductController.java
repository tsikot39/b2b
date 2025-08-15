package com.b2b.marketplace.controller;

import com.b2b.marketplace.dto.ProductDTO;
import com.b2b.marketplace.dto.ProductTierDTO;
import com.b2b.marketplace.entity.Product;
import com.b2b.marketplace.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@Tag(name = "Products", description = "Product management API")
@Slf4j
public class ProductController {

    private final ProductService productService;

    @GetMapping
    @Operation(summary = "Get all products with pagination and filters")
    public ResponseEntity<Page<ProductDTO>> getAllProducts(
            @Parameter(description = "Search query") @RequestParam(required = false) String search,
            @Parameter(description = "Category ID") @RequestParam(required = false) Long categoryId,
            @Parameter(description = "Minimum price") @RequestParam(required = false) Double minPrice,
            @Parameter(description = "Maximum price") @RequestParam(required = false) Double maxPrice,
            @Parameter(description = "Company ID") @RequestParam(required = false) Long companyId,
            Pageable pageable) {
        
        log.info("Getting products with search: {}, categoryId: {}, minPrice: {}, maxPrice: {}, companyId: {}", 
                 search, categoryId, minPrice, maxPrice, companyId);
        
        Page<ProductDTO> products = productService.getAllProducts(search, categoryId, minPrice, maxPrice, companyId, pageable);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        log.info("Getting product with ID: {}", id);
        ProductDTO product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping("/featured")
    @Operation(summary = "Get featured products")
    public ResponseEntity<List<ProductDTO>> getFeaturedProducts() {
        log.info("Getting featured products");
        List<ProductDTO> products = productService.getFeaturedProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/company/{companyId}")
    @Operation(summary = "Get products by company")
    public ResponseEntity<Page<ProductDTO>> getProductsByCompany(
            @PathVariable Long companyId,
            Pageable pageable) {
        log.info("Getting products for company ID: {}", companyId);
        Page<ProductDTO> products = productService.getProductsByCompany(companyId, pageable);
        return ResponseEntity.ok(products);
    }

    @PostMapping
    @PreAuthorize("hasRole('VENDOR') or hasRole('ADMIN')")
    @Operation(summary = "Create a new product")
    public ResponseEntity<ProductDTO> createProduct(@Valid @RequestBody ProductDTO productDTO) {
        log.info("Creating new product: {}", productDTO.getName());
        ProductDTO createdProduct = productService.createProduct(productDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('VENDOR') or hasRole('ADMIN')")
    @Operation(summary = "Update a product")
    public ResponseEntity<ProductDTO> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductDTO productDTO) {
        log.info("Updating product with ID: {}", id);
        ProductDTO updatedProduct = productService.updateProduct(id, productDTO);
        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('VENDOR') or hasRole('ADMIN')")
    @Operation(summary = "Delete a product")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        log.info("Deleting product with ID: {}", id);
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/toggle-featured")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Toggle product featured status")
    public ResponseEntity<ProductDTO> toggleFeaturedStatus(@PathVariable Long id) {
        log.info("Toggling featured status for product ID: {}", id);
        ProductDTO product = productService.toggleFeaturedStatus(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping("/search")
    @Operation(summary = "Advanced product search")
    public ResponseEntity<Page<ProductDTO>> searchProducts(
            @RequestParam String query,
            @RequestParam(required = false) List<Long> categoryIds,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String sortDirection,
            Pageable pageable) {
        
        log.info("Advanced search with query: {}, categories: {}", query, categoryIds);
        Page<ProductDTO> products = productService.advancedSearch(
                query, categoryIds, minPrice, maxPrice, sortBy, sortDirection, pageable);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/bulk-discount/{id}")
    @Operation(summary = "Get bulk discount tiers for a product")
    public ResponseEntity<List<ProductTierDTO>> getBulkDiscountTiers(@PathVariable Long id) {
        log.info("Getting bulk discount tiers for product ID: {}", id);
        List<ProductTierDTO> tiers = productService.getBulkDiscountTiers(id);
        return ResponseEntity.ok(tiers);
    }
}
