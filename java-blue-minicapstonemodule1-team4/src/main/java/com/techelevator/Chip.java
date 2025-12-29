package com.techelevator;

public class Chip extends Product{


    public Chip(String slot, String name, double price) {
        super(name, price, slot);
    }

    @Override
    public String playMessage() {
        return "Crunch Crunch, Yum!";
    }
}
