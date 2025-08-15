package com.b2b.marketplace.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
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
 * Company entity representing business organizations
 */
@Entity
@Table(name = "companies", indexes = {
    @Index(name = "idx_company_registration_number", columnList = "registration_number"),
    @Index(name = "idx_company_status", columnList = "status"),
    @Index(name = "idx_company_created_at", columnList = "created_at")
})
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Company name is required")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Registration number is required")
    @Column(name = "registration_number", unique = true, nullable = false, length = 50)
    private String registrationNumber;

    @NotBlank(message = "Tax ID is required")
    @Column(name = "tax_id", unique = true, nullable = false, length = 50)
    private String taxId;

    @NotNull(message = "Company type is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CompanyType type;

    @Column(length = 500)
    private String description;

    @Column(length = 200)
    private String website;

    @Column(length = 100)
    private String industry;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Column(nullable = false, length = 100)
    private String email;

    @Column(length = 15)
    private String phone;

    @Column(length = 15)
    private String fax;

    // Address information
    @NotBlank(message = "Address is required")
    @Column(nullable = false, length = 200)
    private String address;

    @NotBlank(message = "City is required")
    @Column(nullable = false, length = 50)
    private String city;

    @NotBlank(message = "State is required")
    @Column(nullable = false, length = 50)
    private String state;

    @NotBlank(message = "Postal code is required")
    @Column(name = "postal_code", nullable = false, length = 20)
    private String postalCode;

    @NotBlank(message = "Country is required")
    @Column(nullable = false, length = 50)
    private String country;

    // Business information
    @Column(name = "employee_count")
    private Integer employeeCount;

    @Column(name = "annual_revenue", precision = 15, scale = 2)
    private BigDecimal annualRevenue;

    @Column(name = "established_year")
    private Integer establishedYear;

    // Company status and verification
    @NotNull(message = "Company status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CompanyStatus status = CompanyStatus.PENDING;

    @Column(name = "verification_status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private VerificationStatus verificationStatus = VerificationStatus.UNVERIFIED;

    @Column(name = "verified_at")
    private LocalDateTime verifiedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "verified_by")
    private User verifiedBy;

    // Company logo and documents
    @Column(name = "logo_url")
    private String logoUrl;

    @ElementCollection
    @CollectionTable(name = "company_documents", joinColumns = @JoinColumn(name = "company_id"))
    @Column(name = "document_url")
    private List<String> documentUrls = new ArrayList<>();

    // Vendor specific information
    @Column(name = "is_vendor", nullable = false)
    private Boolean isVendor = false;

    @Column(name = "vendor_approved_at")
    private LocalDateTime vendorApprovedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendor_approved_by")
    private User vendorApprovedBy;

    @Column(name = "commission_rate", precision = 5, scale = 4)
    private BigDecimal commissionRate;

    // Relationships
    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<User> users = new ArrayList<>();

    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Product> products = new ArrayList<>();

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Version
    private Long version;

    // Helper methods
    public String getFullAddress() {
        return String.format("%s, %s, %s %s, %s", address, city, state, postalCode, country);
    }

    public boolean isActive() {
        return status == CompanyStatus.ACTIVE;
    }

    public boolean isVerified() {
        return verificationStatus == VerificationStatus.VERIFIED;
    }

    public boolean canSell() {
        return isVendor && isActive() && isVerified();
    }

    // Enums
    public enum CompanyType {
        CORPORATION,
        LLC,
        PARTNERSHIP,
        SOLE_PROPRIETORSHIP,
        NON_PROFIT,
        GOVERNMENT,
        OTHER
    }

    public enum CompanyStatus {
        PENDING,
        ACTIVE,
        INACTIVE,
        SUSPENDED,
        DELETED
    }

    public enum VerificationStatus {
        UNVERIFIED,
        PENDING,
        VERIFIED,
        REJECTED
    }
}
