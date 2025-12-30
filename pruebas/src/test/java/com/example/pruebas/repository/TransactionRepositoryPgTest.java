package com.example.pruebas.repository;

import com.example.pruebas.model.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Testcontainers
@DataJpaTest
class TransactionRepositoryPgTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15")
            .withDatabaseName("testdb")
            .withUsername("lenin")
            .withPassword("lenin");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private TransactionRepository repo;

    @Test
    void testFindByDateBetween_Postgres() {

        repo.save(new Transaction(new BigDecimal("10.00"), LocalDate.of(2023, 1, 10)));
        repo.save(new Transaction(new BigDecimal("20.00"), LocalDate.of(2023, 1, 20)));

        List<Transaction> result = repo.findByDateBetween(
                LocalDate.of(2023, 1, 1),
                LocalDate.of(2023, 1, 15)
        );

        assertEquals(1, result.size());
    }
}
