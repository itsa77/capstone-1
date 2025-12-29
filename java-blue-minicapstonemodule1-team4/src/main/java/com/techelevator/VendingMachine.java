package com.techelevator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class VendingMachine {
    protected Map<String, Product> inventory;
    private double currentBalance ;
    private double totalSales = 0.0;
    private final Scanner keyboard = new Scanner(System.in);
   // private FeedMoneyMethod feedMoneyMethod = new FeedMoneyMethod();
    //private Log log;

   // private void FeedMoney() {
    //    feedMoneyMethod.FeedMoney();
   // }



    public VendingMachine(Map<String, Product> inventory) {
        this.inventory = inventory;
      //  this.log = log;

    }


    public double FeedMoney(String amountDeposited){
     //   System.out.println("How much would you like to deposit in whole dollar amounts?");
      //  String amountDeposited = keyboard.nextLine().trim();

        try {
            double theNumber = Double.parseDouble(amountDeposited);
            if (theNumber < 1.00){
                return currentBalance;
            }
            Log.writeLog("FEED MONEY: $"+ theNumber +" $" + currentBalance);
            currentBalance = currentBalance + theNumber;
            //System.out.println("Your new balance is: " + currentBalance);
            return currentBalance;
        }catch (Exception e){
            System.out.println("Please enter the dollar amount in whole numbers I.E: 3.00");
        }



        return currentBalance;
    }

    public double getCurrentBalance(){

        return currentBalance;
    }



    public String selectProduct(String slotChoice) {
       // Product product = inventory.get(slot.toUpperCase());
       // Product product = null;
       // System.out.println(slottedInventoryLeft());
       // System.out.println("Enter product slot: ");
       // String slotChoice = keyboard.nextLine().trim().toUpperCase();
       Product product = inventory.get(slotChoice);

        if (product == null) {
            return "Invalid";
        }
        if (product.isSoldOut()) {
            return "SOLD OUT";

        }
        if (currentBalance < product.getPrice()) {
            return "Not enough funds: " +currentBalance;
        }
        product.dispenseOne();
        currentBalance -= product.getPrice();
        currentBalance = (double) Math.round(currentBalance * 100.0) / 100;
        totalSales += product.getPrice();
        System.out.println();
        System.out.println(product.playMessage());
        Log.writeLog(product.getName() + " " + product.getSlot() + " $" + product.getPrice() );

        return product.getName() + " $" + product.getPrice()+ " $" + currentBalance;
    }


    //public void finishTransaction() {
      //  double change = currentBalance;
      //  currentBalance = 0;
     //   System.out.println("Returning $" + change);
   // }
    //   public void takeMoney(int dollars) {
  //  currentBalance += dollars;
    // logger
//
    //public void displayItems(){
    //    for (Product p : inventory.values()){
    //        String soldOut = p.isSoldOut() ? "SOLD OUT" : String.valueOf(p.getPrice());
     //       System.out.println(p.getSlot()+ " " + p.getName() + " - " +soldOut);
    //    }
//}

public String inventoryLeft(){
    String namesAndValues = "";
        for(Product p : inventory.values()){
            namesAndValues = namesAndValues + p.getName() + " amount: " + p.getQuantity() + "\n";
        }

    return namesAndValues;
}

    public String slottedInventoryLeft(){
        String namesAndValues = "";
        for(Product p : inventory.values()){
            namesAndValues = namesAndValues + p.getSlot() + " Name: " + p.getName() + "\n";
        }

        return namesAndValues;
    }

    public File salesReport(){
        File logDirectory = new File("data;");
        File dataFile = new File(logDirectory, "SalesReport "+ LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".txt");
       double totalProductCost = 0.0;
        if(!logDirectory.exists()){
            logDirectory.mkdir();
        }
       try(PrintWriter out = new PrintWriter(new FileWriter(dataFile))){
            for (Product p : inventory.values()){
                int sold = 5 - p.getQuantity();
                out.println( p.getName() + "|" + sold);
                totalProductCost += p.getPrice() * sold;

            }
            out.println();
            out.print("**TOTAL SALES**" + " $"+ totalProductCost);
        }
         catch (IOException e) {
            throw new RuntimeException(e);
        }
       return dataFile;


    }


public Map<String, Integer> returnMoney(){
    /*
    double currentBalanceInCents = currentBalance * 100;
    double nickels = currentBalanceInCents / 5;
    double quarters = currentBalanceInCents / 25;
    currentBalanceInCents = currentBalanceInCents % 25;
    double dime = currentBalanceInCents / 10;
        double nickels;
        double dime;
        double quarters;
        String amountToReturn = "";
      currentBalance = currentBalance * 100
       if (currentBalance % .25 == 0){
            amountToReturn = (currentBalance / .25) + " quarters";
        } if (currentBalance % .25 == .2){
            amountToReturn = ((currentBalance - .20) / .25) + " quarters and 2.0 dimes";
        }
        else if ( currentBalance % .25 == .10){
            amountToReturn = ((currentBalance - .10) / .25) + " quarters and 1.0 dime";
        }
        else if (currentBalance % .25 == .05){
            amountToReturn = ((currentBalance - .05) / .25) + " quarters and 1.0 nickel";
        }
       else if (currentBalance % .10 == 0){
            amountToReturn = (currentBalance / .10) + " dimes";
        }
        else if (currentBalance % .5 == 0){
        amountToReturn = (currentBalance / .05) + " nickels";
    return amountToReturn;
} System.out.println(amountToReturn);
  return amountToReturn;
 */
    Log.writeLog("GIVE CHANGE: $" + currentBalance + " $0.00");
    int changeInCents = (int)Math.round(currentBalance * 100);
    int quarter = changeInCents / 25;
    changeInCents %= 25;
    int dime = changeInCents / 10;
    changeInCents %= 10;
    int nickel = changeInCents / 5;
    changeInCents %= 5;

    //System.out.println("Change returned: " + quarter + "" + dime + "" + nickel + );
    currentBalance = 0.0;
    Map<String, Integer> changeReturned = new HashMap<>();
    changeReturned.put("quarters",quarter);
    changeReturned.put("dimes", dime);
    changeReturned.put("nickels",nickel);

    return changeReturned;

}
//--------------------------------------
    /*public double FeedMoney(){
        System.out.println("How much would you like to deposit in whole dollar amounts?");
        String amountDeposited = keyboard.nextLine().trim();

        try {
            double theNumber = Double.parseDouble(amountDeposited);
            if (theNumber < 1.00){
                return currentBalance;
            }
            currentBalance = currentBalance + theNumber;
            System.out.println("Your new balance is: " + currentBalance);
        }catch (Exception e){
            System.out.println("Please enter the dollar amount in whole numbers I.E: 3.00");
        }



        return currentBalance;
    }

    public double getCurrentBalance(){

        return currentBalance;
   */ }


    //instantiate the variables
    // hold current balance in terms of money

