package com.example.orders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CustomerRepositoryTest {

    private Connection connection;
    private CustomerRepository repository;

    @BeforeEach
    void setUp() throws SQLException {
        connection = DriverManager.getConnection("jdbc:h2:mem:customers");
        try (Statement statement = connection.createStatement()) {
            statement.execute("CREATE TABLE customers (id INT PRIMARY KEY, name VARCHAR(100), email VARCHAR(100))");
            statement.execute("INSERT INTO customers VALUES (1, 'Ana', 'ana@example.com'), (2, 'Ben', 'ben@example.com')");
        }
        repository = new CustomerRepository(connection);
    }

    @AfterEach
    void tearDown() throws SQLException {
        connection.close();
    }

    @Test
    void findsACustomerByEmail() throws SQLException {
        assertEquals("Ben", repository.findByEmail("ben@example.com").orElseThrow().name());
    }

    @Test
    void returnsEmptyForAnUnknownEmail() throws SQLException {
        assertTrue(repository.findByEmail("nobody@example.com").isEmpty());
    }
}
