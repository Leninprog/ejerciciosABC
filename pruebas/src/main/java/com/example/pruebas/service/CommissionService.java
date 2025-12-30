package com.example.pruebas.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CommissionService {

    public BigDecimal calculate(BigDecimal amount) {
        BigDecimal rate;

        if (amount.compareTo(new BigDecimal("1000")) > 0) {
            rate = new BigDecimal("0.03");
        } else if (amount.compareTo(new BigDecimal("100")) > 0) {
            rate = new BigDecimal("0.02");
        } else {
            rate = new BigDecimal("0.01");
        }

        return amount.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
}
