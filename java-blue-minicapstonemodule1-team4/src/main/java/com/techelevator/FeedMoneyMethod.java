/*package com.techelevator;

import java.util.Scanner;

public class FeedMoneyMethod {

    private double currentBalance = 0.00;
    private final Scanner keyboard = new Scanner(System.in);

    public double FeedMoney(){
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
    }
*/