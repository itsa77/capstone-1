package com.techelevator;

import com.techelevator.Error.InvalidData;

import java.io.PrintWriter;
import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.util.*;
import java.util.logging.Logger;

public class UserInterface {
    private final Scanner keyboard = new Scanner(System.in);
    private DataFunctions dataFunctions = new InventoryFromFile();
    private VendingMachine vendingMachine;
    private String exitString = "Have a Good Day";


    public UserInterface() {}


    public void startOfVendingMachine() {
        try {

            Map<String, Product> inventory = dataFunctions.generateProductInventory();

            //Log logger = Logger.getLogger("VendingMachineLog"); // might go somewhere else, not in other UI review
            vendingMachine = new VendingMachine(inventory);

            firstOptionScreen();


            //need to put the display for first options once vm loads up

        } catch (InvalidData e) {

            //need to decide what to do when they have an error

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }

    public void selectProduct(){
        System.out.println(vendingMachine.slottedInventoryLeft());
        System.out.println("Enter product slot: ");
        String slotChoice = keyboard.nextLine().trim().toUpperCase();

        String result = vendingMachine.selectProduct(slotChoice);
        System.out.println(result);
    }

    private void firstOptionScreen() {
        String userAnswer = "";
        do {


            System.out.println("-----OpenVendingMachine-----");
            System.out.println("(1) Display Vending Machine Items");
            System.out.println("(2) Purchase");
            System.out.println("(3) Exit");

            userAnswer = keyboard.nextLine().trim();

            if (userAnswer.equals("1")) {
                // for (Product item : products) {
                //     System.out.println(item.getName() + "5");
                // display vending machine items
                System.out.println(vendingMachine.inventoryLeft());
                //   firstOptionScreen();
            }
            if (userAnswer.equals("2")) {
                //open second screen
                secondOptionScreen();

            }
            if (userAnswer.equals("3")) {
                // to exit
                System.out.println(exitString);

            }
            if (userAnswer.equals("4")) {
                vendingMachine.salesReport();
                //    firstOptionScreen();
            }
            // if(userAnswer.equals("")){
            //      firstOptionScreen();
            // }
        } while (!userAnswer.equals("3"));
    }
    private void secondOptionScreen(){
          String userSecondAnswer = "";
        do {
        System.out.println("-----Select Option-----");
        System.out.println("Current Money Provided: $ " + BigDecimal.valueOf(vendingMachine.getCurrentBalance()));
        System.out.println("(1) Feed Money");
        System.out.println("(2) Select Product");
        System.out.println("(3) Finish Transaction");

        userSecondAnswer = keyboard.nextLine().trim();

            if (userSecondAnswer.equals("1")) {
                //make a system that stores the amount of money input
                System.out.println("How much would you like to deposit in whole dollar amounts?");
                String answer = keyboard.nextLine().trim();
                vendingMachine.FeedMoney(answer);
                //method is now testable in vm
                // secondOptionScreen();
            }
            if (userSecondAnswer.equals("2")) {

                selectProduct();//show the user the list of products with amount of available items with
                // code to choose item
                // secondOptionScreen();
            }
            if (userSecondAnswer.equals("3")) {
                //Finish Transaction
                Map<String, Integer> changeReturned = vendingMachine.returnMoney();
                System.out.println("Change returned: " + changeReturned.get("quarters") + " quarters, " +
                        changeReturned.get("dimes") + " dimes, " + changeReturned.get("nickels") + " nickels. ");
                System.out.println();
                return;
                //  startOfVendingMachine();
            }
            //else {
            // secondOptionScreen();
            // }
        }while (!userSecondAnswer.equals("3"));
    }

}










// private DataFunctions dataFunctions =
//need to display options for user to choose from
//need to display amount of products left
//display vending machine items /*

/*
        } if (userAnswer.contains("2")){
        //display vending machine items
        } if (userAnswer.contains("3")){
// exit application ff
ff
 */