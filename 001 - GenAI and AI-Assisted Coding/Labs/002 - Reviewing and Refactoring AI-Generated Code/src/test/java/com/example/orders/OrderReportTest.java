package com.example.orders;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;

class OrderReportTest {

    private final List<Order> orders = List.of(
            new Order(1, "ana@example.com", 2500, LocalDate.of(2025, 12, 30)),
            new Order(2, "ben@example.com", 10000, LocalDate.of(2026, 1, 4)),
            new Order(3, "ana@example.com", 15050, LocalDate.of(2026, 2, 11)));

    @Test
    void addsUpAllOrderTotals() {
        assertEquals(27550, OrderReport.totalRevenueCents(orders));
    }

    @Test
    void selectsOrdersPlacedInTheGivenYear() {
        assertEquals(List.of(orders.get(1), orders.get(2)), OrderReport.ordersInYear(orders, 2026));
    }

    @Test
    void includesOrdersExactlyAtTheMinimum() {
        assertEquals(List.of(orders.get(1), orders.get(2)), OrderReport.largeOrders(orders, 10000));
    }

    @Test
    void formatsASummaryLine() {
        assertEquals("Order 3: $150.50", OrderReport.summaryLine(orders.get(2)));
    }
}
