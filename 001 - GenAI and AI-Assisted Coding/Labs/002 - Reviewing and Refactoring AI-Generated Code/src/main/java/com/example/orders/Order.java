package com.example.orders;

import java.time.LocalDate;

public record Order(int id, String customerEmail, int totalCents, LocalDate placedOn) {
}
