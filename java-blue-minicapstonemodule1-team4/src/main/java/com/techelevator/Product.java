package com.techelevator;

public abstract class Product {
    private String name;
    private double price;
    private int quantity = 5;
    private String slot;



    public Product(String name,double price, String slot){
        this.name = name;
        this.price = price;
        this.slot = slot;

    }
    public void dispenseOne(){
        if(quantity > 0){
            quantity--;
        }
    }
    public boolean isSoldOut(){
        return quantity ==0;
    }

    public abstract String playMessage();  //to print out yum yum


    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getSlot() {
        return slot;
    }

}
