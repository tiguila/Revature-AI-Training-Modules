package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CouponsTest {

    @Test
    void readsThePercentage() {
        assertEquals(15, Coupons.percentOff("SAVE15"));
        assertEquals(5, Coupons.percentOff("SAVE5"));
    }

    @Test
    void rejectsAnUnknownPrefix() {
        assertThrows(ValidationException.class, () -> Coupons.percentOff("FREE10"));
    }

    @Test
    void rejectsAPercentageAboveFifty() {
        assertThrows(ValidationException.class, () -> Coupons.percentOff("SAVE75"));
    }

    @Test
    void rejectsAMissingCode() {
        assertThrows(ValidationException.class, () -> Coupons.percentOff(null));
    }
}
