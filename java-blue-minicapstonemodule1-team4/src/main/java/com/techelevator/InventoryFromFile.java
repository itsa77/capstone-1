package com.techelevator;

import java.io.File;
import java.util.*;

public class InventoryFromFile implements DataFunctions{

    private final String Regex_Divider = "\\|";
    private final String Input_File = "vendingmachine.csv";

    public  Map<String, Product> generateProductInventory() throws Exception {

            Map<String, Product> inventory = new LinkedHashMap<>();

            File inventoryFile = new File(Input_File);

            try (Scanner fileReader = new Scanner(inventoryFile)){

                while (fileReader.hasNextLine()){

                    String line = fileReader.nextLine();

                    String[] lineParts = line.split(Regex_Divider);

                    String slot = lineParts[0];
                    String name = lineParts[1];
                    double price = Double.parseDouble(lineParts[2]);
                    String type = lineParts[3];
                    //possibly adding the third index for class type
                    Product product = null;
                    if (type.toLowerCase().equals("chip")) {
                        product = new Chip(slot, name, price);
                    }
                    if (type.toLowerCase().equals("gum")) {
                       product = new Gum(slot, name, price);
                    }
                    if (type.toLowerCase().equals("drink")){
                       product = new Beverage(slot, name, price);}

                    if (type.toLowerCase().equals("candy")) {
                       product = new Candy(slot, name, price);
                    }

                       // default -> throw new IllegalStateException("Unexpected value: " + type.toLowerCase());

                    if (product != null) {
                            inventory.put(slot, product);

                    }
                    // look for type and instantiate the object , then take in constructor that takes in name and price

                   // for (int i = 0; i < lineParts.length; i++){
                   //
                   //     if (lineParts[i].contains(""))

                }
            }
        return inventory;
    }


    //need to be able to assign inventory from vendingmachine.csv to vendingmachine
    //need to find amount of products left
}
