package com.b2b.marketplace.repository;

import com.b2b.marketplace.entity.Company;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Company entity
 */
@Repository
public interface CompanyRepository extends JpaRepository<Company, Long>, JpaSpecificationExecutor<Company> {

    /**
     * Find company by name (case insensitive)
     */
    Optional<Company> findByNameIgnoreCase(String name);

    /**
     * Check if company name exists (case insensitive)
     */
    boolean existsByNameIgnoreCase(String name);

    /**
     * Find companies by status
     */
    List<Company> findByStatus(Company.CompanyStatus status);

    /**
     * Find companies by industry
     */
    List<Company> findByIndustry(String industry);

    /**
     * Search companies by name containing text
     */
    @Query("SELECT c FROM Company c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Company> findByNameContainingIgnoreCase(@Param("name") String name, Pageable pageable);

    /**
     * Find companies by status with pagination
     */
    Page<Company> findByStatus(Company.CompanyStatus status, Pageable pageable);

    /**
     * Find all active companies
     */
    @Query("SELECT c FROM Company c WHERE c.status = 'ACTIVE'")
    List<Company> findAllActiveCompanies();
}
