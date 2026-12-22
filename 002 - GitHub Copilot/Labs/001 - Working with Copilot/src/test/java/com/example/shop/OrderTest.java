package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class OrderTest {

    @Test
    void totalsEveryLine() {
        Order order = new Order(List.of(
                new OrderLine("Flat White", 2, 350),
                new OrderLine("Croissant", 1, 275)));
        assertEquals(975, order.totalCents());
    }

    @Test
    void emptyOrderTotalsZero() {
        assertEquals(0, new Order(List.of()).totalCents());
    }
}
