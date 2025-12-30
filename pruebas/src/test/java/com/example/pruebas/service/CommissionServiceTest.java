package com.example.pruebas.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CommissionServiceTest {

    private final CommissionService service = new CommissionService();

    @Test
    void lowerTier_exact100() {
        BigDecimal result = service.calculate(new BigDecimal("100"));
        assertEquals(new BigDecimal("1.00"), result);
    }

    @Test
    void middleTier_entre100y1000() {
        BigDecimal result = service.calculate(new BigDecimal("200"));
        assertEquals(new BigDecimal("4.00"), result);
    }

    @Test
    void upperTier_exact1000() {
        BigDecimal result = service.calculate(new BigDecimal("1000"));
        // 1000 * 2% = 20.00 (con la lógica actual)
        assertEquals(new BigDecimal("20.00"), result);
    }

    @Test
    void rounding_halfUp() {
        BigDecimal result = service.calculate(new BigDecimal("123.45"));
        // 123.45 * 2% = 2.469 -> 2.47
        assertEquals(new BigDecimal("2.47"), result);
    }
}
