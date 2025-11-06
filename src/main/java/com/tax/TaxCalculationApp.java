package com.tax;

import java.util.ArrayList;
import java.util.Scanner;

public class TaxCalculationApp {

    public static ArrayList<Property> properties = new ArrayList<>();
    public static ArrayList<Vehicle> vehicles = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (!Login.login(scanner)) { 
            System.out.println("\nPlease try again.\n");
        }

        // Load data from DB
        Property.loadFromDB(properties);
        Vehicle.loadFromDB(vehicles);

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = Utils.getValidIntegerInput(scanner, "Enter your choice: ", 1, 4);

            switch (choice) {
                case 1 : PropertyTaxMenu.handlePropertyTaxMenu(properties, scanner); break;
                case 2 : VehicleTaxMenu.handleVehicleTaxMenu(vehicles, scanner); break;
                case 3 : Utils.displayTotal(properties, vehicles); break;
                case 4 : {
                    System.out.println("\n+---------------------------+");
                    System.out.println("| THANKS VISIT AGAIN.       |");
                    System.out.println("+---------------------------+");
                    running = false;
                }
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n+---------------------------+");
        System.out.println("| 1. PROPERTY TAX           |");
        System.out.println("| 2. VEHICLE TAX            |");
        System.out.println("| 3. TOTAL                  |");
        System.out.println("| 4. EXIT                   |");
        System.out.println("+---------------------------+");
    }
}
