package com.techelevator;

public class Gum extends Product{
    public Gum(String slot, String name, double price ) {
        super(name, price, slot);
    }

    @Override
    public String playMessage() {
        return "Chew Chew, Yum!";
    }
}
