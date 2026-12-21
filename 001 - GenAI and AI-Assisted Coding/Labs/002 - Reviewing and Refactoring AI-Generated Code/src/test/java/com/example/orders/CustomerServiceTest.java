package com.example.orders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CustomerServiceTest {

    private final CustomerService service = new CustomerService();

    @Test
    void registerTrimsAndLowercasesTheEmail() {
        assertEquals("ana@example.com", service.register("Ana", "  Ana@Example.COM ").email());
    }

    @Test
    void registerRejectsABlankEmail() {
        assertThrows(IllegalArgumentException.class, () -> service.register("Ana", "  "));
    }

    @Test
    void registerRejectsAnEmailWithoutAnAtSign() {
        assertThrows(IllegalArgumentException.class, () -> service.register("Ana", "ana.example.com"));
    }

    @Test
    void updateEmailTrimsAndLowercasesTheEmail() {
        Customer ana = service.register("Ana", "ana@example.com");
        assertEquals("ana@work.example.com", service.updateEmail(ana.id(), " ANA@Work.Example.com").email());
    }

    @Test
    void updateEmailRejectsAnEmailWithoutAnAtSign() {
        Customer ana = service.register("Ana", "ana@example.com");
        assertThrows(IllegalArgumentException.class, () -> service.updateEmail(ana.id(), "ana.work"));
    }

    @Test
    void updateEmailRejectsAnUnknownCustomer() {
        assertThrows(IllegalArgumentException.class, () -> service.updateEmail(99, "ana@example.com"));
    }
}
