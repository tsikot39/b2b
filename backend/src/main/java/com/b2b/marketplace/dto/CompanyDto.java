package com.b2b.marketplace.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Company DTO for API responses
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompanyDto {
    private Long id;
    private String name;
    private String description;
    private String industry;
    private String website;
    private String logoUrl;
    private String status;
    private LocalDateTime createdAt;
}
