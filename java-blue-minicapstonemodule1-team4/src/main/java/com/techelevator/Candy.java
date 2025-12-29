package com.techelevator;

public class Candy extends Product {

    public Candy(String slot, String name, double price){
        super(name, price, slot);
    }

    @Override
    public String playMessage() {
        return "Munch Munch, Yum!";
    }
}
