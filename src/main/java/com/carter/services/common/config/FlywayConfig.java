package com.carter.services.common.config;


import javax.sql.DataSource;

import org.flywaydb.core.Flyway;
import org.springframework.boot.flyway.autoconfigure.FlywayMigrationInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * configuration manages the modular monolith flyway migrations
 * 
 * @author Rahul-Binu
 */
@Configuration
public class FlywayConfig {

    private Flyway createFlyway(
            DataSource dataSource,
            String schema,
            String location) {

        return Flyway.configure()
                .dataSource(dataSource)
                .locations(location)
                .schemas(schema)
                .defaultSchema(schema)
                .table("flyway_schema_history")
                .load();
    }

    // IAM module
    @Bean
    Flyway iamFlyway(DataSource dataSource) {
        return createFlyway(
                dataSource,
                "iam",
                "classpath:db/migration/iam"
        );
    }

    @Bean
    FlywayMigrationInitializer authMigrationInitializer(Flyway iamFlyway) {
        return new FlywayMigrationInitializer(iamFlyway);
    }

    // Core module
//    @Bean
//    public Flyway coreFlyway(DataSource dataSource) {
//        return createFlyway(
//                dataSource,
//                "core",
//                "classpath:db/migration/core"
//        );
//    }
//
//    @Bean
//    public FlywayMigrationInitializer coreMigrationInitializer(
//            Flyway coreFlyway) {
//        return new FlywayMigrationInitializer(coreFlyway);
//    }
//
//    // Audit module
//    @Bean
//    public Flyway auditFlyway(DataSource dataSource) {
//        return createFlyway(
//                dataSource,
//                "audit",
//                "classpath:db/migration/audit"
//        );
//    }
//
//    @Bean
//    public FlywayMigrationInitializer auditMigrationInitializer(
//            Flyway auditFlyway) {
//        return new FlywayMigrationInitializer(auditFlyway);
//    }
}
