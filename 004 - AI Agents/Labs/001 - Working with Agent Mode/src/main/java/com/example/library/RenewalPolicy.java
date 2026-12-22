package com.example.library;

import java.time.LocalDate;

public class RenewalPolicy {

    public static final int MAX_RENEWALS = 2;

    public static boolean canRenew(Loan loan, LocalDate today) {
        if (loan.onHold()) {
            return false;
        }
        if (loan.renewals() >= MAX_RENEWALS) {
            return false;
        }
        return !today.isAfter(loan.dueDate());
    }
}
