package com.example.pruebas.repository;

import com.example.pruebas.model.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class TransactionRepositoryTest {

    @Autowired
    private TransactionRepository repo;

    @Test
    void testFindByDateBetween() {

        repo.save(new Transaction(new BigDecimal("10.00"), LocalDate.of(2023, 1, 10)));
        repo.save(new Transaction(new BigDecimal("20.00"), LocalDate.of(2023, 1, 20)));

        List<Transaction> result = repo.findByDateBetween(
                LocalDate.of(2023, 1, 1),
                LocalDate.of(2023, 1, 15)
        );

        assertEquals(1, result.size());
    }
}
