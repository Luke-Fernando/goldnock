package com.goldnock.platform.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BookTest {

    @Test
    void deposit_increases_balance() {
        Book book = new Book("Test Book", 0, 10000);
        book.deposit(500);
        assertEquals(500,book.getBalance());
    }

    @Test
    void deposit_exceeds_max_throws_exception() {
        Book book = new Book("Test Book", 0, 1000);
        assertThrows(IllegalArgumentException.class, () -> {
            book.deposit(1500);
        });
    }

    @Test
    void deposit_up_to_max_succeeds() {
        Book book = new Book("Test Book", 0, 1000);
        book.deposit(1000);
        assertEquals(1000, book.getBalance());
    }

    @Test
    void deposit_zero_throws(){
        Book book = new Book("Test Book", 0, 1000);
        assertThrows(IllegalArgumentException.class, () -> {
            book.deposit(0);
        });
    }

    @Test
    void withdraw_decreases_balance() {
        Book book = new Book("Test Book", 0, 10000);
        book.deposit(5000);
        book.withdraw(2000);
        assertEquals(3000, book.getBalance());
    }

    @Test
    void withdraw_below_min_throws_exception() {
        Book book = new Book("Test Book", 1000, 10000);
        book.deposit(5000);
        assertThrows(IllegalArgumentException.class, () -> {
            book.withdraw(4500);
        });
    }

    @Test
    void withdraw_to_min_throws_exception() {
        Book book = new Book("Test Book", 1000, 10000);
        book.deposit(5000);
        assertThrows(IllegalArgumentException.class, () -> {
            book.withdraw(4000);
        });
    }

    @Test
    void withdraw_more_than_balance_throws_exception() {
        Book book = new Book("Test Book", 0, 10000);
        book.deposit(3000);
        assertThrows(IllegalArgumentException.class, () -> {
            book.withdraw(4000);
        });
    }
}
