package com.example.library;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class FeeCalculatorTest {

    private static final LocalDate DUE = LocalDate.of(2026, 3, 10);
    private static final Loan LOAN = new Loan("Dune", DUE, 0, false);

    @Test
    void noFeeWhenReturnedEarly() {
        assertEquals(0, FeeCalculator.lateFeeCents(LOAN, DUE.minusDays(2)));
    }

    @Test
    void noFeeWhenReturnedOnTheDueDate() {
        assertEquals(0, FeeCalculator.lateFeeCents(LOAN, DUE));
    }

    @Test
    void chargesPerDayLate() {
        assertEquals(75, FeeCalculator.lateFeeCents(LOAN, DUE.plusDays(3)));
    }

    @Test
    void capsTheFee() {
        assertEquals(1000, FeeCalculator.lateFeeCents(LOAN, DUE.plusDays(41)));
    }
}
