package com.goldnock.platform.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private int min; //store as cents $10.25 → 1025
    private int max;
    private int balance;

    protected Book(){}

    public Book(String name, int min, int max) {
        this.name = name;
        this.min = min;
        this.max = max;
        this.balance = 0;
    }

    public void deposit(int amount) throws IllegalArgumentException{
        if(amount <= 0){
            throw new IllegalArgumentException("Amount must be positive");
        }
        if(this.balance + amount > max){
            throw new IllegalArgumentException("Max amount exceeded");
        }
        this.balance += amount;
    }

    public void withdraw(int amount) throws IllegalArgumentException{
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if(this.balance == 0){
            throw new IllegalArgumentException("Not enough balance");
        }
        if(this.balance - amount <= 0){
            throw new IllegalArgumentException("Not enough balance");
        }
        if(this.balance - amount <= min){
            throw new IllegalArgumentException("Minimum amount exceeded");
        }
        this.balance -= amount;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getBalance() { return balance; }
    public int getMin() { return min; }
    public int getMax() { return max; }
}
