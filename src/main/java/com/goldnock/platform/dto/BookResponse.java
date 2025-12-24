package com.goldnock.platform.dto;

public class BookResponse {
    private Long id;
    private String name;
    private int min;
    private int max;
    private int balance;

    public BookResponse(Long id, String name, int min, int max, int balance){
        this.id = id;
        this.name = name;
        this.min = min;
        this.max = max;
        this.balance = balance;
    }

    public Long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getMin(){
        return min;
    }
    public int getMax(){
        return max;
    }
    public int getBalance(){
        return balance;
    }
}
