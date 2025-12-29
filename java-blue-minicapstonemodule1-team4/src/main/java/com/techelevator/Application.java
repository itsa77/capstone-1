package com.techelevator;

public class Application {

	public static void main(String[] args) {

        System.out.println("Current working directory: " + System.getProperty("user.dir"));

		UserInterface ui = new UserInterface();
        ui.startOfVendingMachine();
	}

}

