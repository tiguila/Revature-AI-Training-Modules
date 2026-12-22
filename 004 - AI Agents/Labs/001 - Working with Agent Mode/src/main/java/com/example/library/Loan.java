package com.example.library;

import java.time.LocalDate;

public record Loan(String title, LocalDate dueDate, int renewals, boolean onHold) {
}
