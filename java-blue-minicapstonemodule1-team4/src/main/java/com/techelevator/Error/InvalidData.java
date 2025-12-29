package com.techelevator.Error;

public class InvalidData extends Exception {
    public InvalidData(String message) {
        super("Incorrect option");
    }
}
