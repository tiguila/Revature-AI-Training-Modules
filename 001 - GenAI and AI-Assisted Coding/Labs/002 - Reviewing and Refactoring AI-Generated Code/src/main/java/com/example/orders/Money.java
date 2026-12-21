package com.example.orders;

/** Project helper for displaying amounts. Amounts are stored as whole cents. */
public class Money {

    public static String format(int cents) {
        return String.format("$%d.%02d", cents / 100, cents % 100);
    }
}
