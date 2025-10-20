package com.example.lecture5.config;

import io.r2dbc.spi.ConnectionFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.r2dbc.core.DatabaseClient;

@Configuration
public class DatabaseInitializer {

    @Bean
    CommandLineRunner initDatabase(ConnectionFactory connectionFactory) {
        return args -> {
            DatabaseClient client = DatabaseClient.create(connectionFactory);

            client.sql("DROP TABLE IF EXISTS messages").fetch().rowsUpdated()
                    .then(client.sql(
                            "CREATE TABLE messages (" +
                                    "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                                    "message VARCHAR(255) NOT NULL, " +
                                    "created_at TIMESTAMP NOT NULL, " +
                                    "pinned BOOLEAN NOT NULL DEFAULT FALSE" +
                                    ")"
                    ).fetch().rowsUpdated())
                    .subscribe(
                            result -> System.out.println("✅ Database initialized successfully!"),
                            error -> System.err.println("❌ Error initializing database: " + error.getMessage())
                    );
        };
    }
}