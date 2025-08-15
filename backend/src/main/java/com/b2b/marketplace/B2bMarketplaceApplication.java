package com.b2b.marketplace;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Main Spring Boot application class for B2B Marketplace
 * 
 * @author B2B Marketplace Team
 * @version 1.0
 */
@SpringBootApplication
@EnableJpaAuditing
@EnableMongoAuditing
@EnableCaching
@EnableAsync
@EnableTransactionManagement
public class B2bMarketplaceApplication {

    public static void main(String[] args) {
        SpringApplication.run(B2bMarketplaceApplication.class, args);
    }
}
