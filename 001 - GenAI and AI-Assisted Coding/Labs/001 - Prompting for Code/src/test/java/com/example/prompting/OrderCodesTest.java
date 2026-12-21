package com.example.prompting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class OrderCodesTest {

    @Test
    void formatsATypicalOrder() {
        assertEquals("LEE-2027-1234", OrderCodes.format("Lee", 1234, LocalDate.of(2027, 6, 15)));
    }

    @Test
    void uppercasesTheNameAndPadsTheNumber() {
        assertEquals("SMI-2026-0005", OrderCodes.format("smith", 5, LocalDate.of(2026, 2, 1)));
    }

    @Test
    void padsShortNamesWithX() {
        assertEquals("WUX-2025-0088", OrderCodes.format("Wu", 88, LocalDate.of(2025, 12, 31)));
    }
}
