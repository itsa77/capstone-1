package com.techelevator;

public class Beverage extends Product{
    public Beverage(String slot, String name, double price) {
        super(name, price, slot);
    }

    @Override
    public String playMessage() {
        return "Glug Glug, Yum!";
    }
}

