package com.tax;

import java.util.ArrayList;

public class VehicleTaxMenu {

    public static void handleVehicleTaxMenu(ArrayList<Vehicle> vehicles, java.util.Scanner scanner) {
        boolean back = false;
        while(!back) {
            System.out.println("+---------------------------+");
            System.out.println("| 1. ADD VEHICLE DETAILS    |");
            System.out.println("| 2. CALCULATE VEHICLE TAX  |");
            System.out.println("| 3. DISPLAY ALL VEHICLES   |");
            System.out.println("| 4. BACK TO MAIN MENU      |");
            System.out.println("+---------------------------+");

            int choice = Utils.getValidIntegerInput(scanner, "Enter your choice: ", 1, 4);

            switch(choice) {
                case 1 : addVehicleDetails(vehicles, scanner); break;
                case 2 : calculateVehicleTax(vehicles, scanner); break;
                case 3 : displayAllVehicles(vehicles); break;
                case 4 : back = true;
            }
        }
    }

    private static void addVehicleDetails(ArrayList<Vehicle> vehicles, java.util.Scanner scanner) {
        try {
            String regNumber = Utils.getValidRegistrationNumber(scanner);

            System.out.print("ENTER BRAND OF THE VEHICLE - ");
            String brand = scanner.nextLine();
            if(brand.trim().isEmpty()) {
                throw new Exception("Brand cannot be empty!");
            }

            int maxVelocity = Utils.getValidIntegerInput(scanner, "ENTER THE MAXIMUM VELOCITY OF THE VEHICLE(KMPH) - ", 120, 300);
            int capacity = Utils.getValidIntegerInput(scanner, "ENTER CAPACITY(NUMBER OF SEATS) OF THE VEHICLE - ", 2, 50);

            System.out.println("\nCHOOSE THE TYPE OF THE VEHICLE -");
            System.out.println("1. PETROL DRIVEN");
            System.out.println("2. DIESEL DRIVEN");
            System.out.println("3. CNG/LPG DRIVEN");
            int vehicleType = Utils.getValidIntegerInput(scanner, "", 1, 3);

            double purchaseCost = Utils.getValidDoubleInput(scanner, "ENTER THE PURCHASE COST OF THE VEHICLE - ", 50000, 1000000);

            Vehicle vehicle = new Vehicle(regNumber, brand, purchaseCost, maxVelocity, capacity, vehicleType);
            vehicles.add(vehicle);
            vehicle.saveToDB();
            System.out.println("\nVehicle details added successfully!");

        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void calculateVehicleTax(ArrayList<Vehicle> vehicles, java.util.Scanner scanner) {
        if(vehicles.isEmpty()) {
            System.out.println("\nNo vehicles available. Please add vehicles first.");
            return;
        }

        Utils.displayVehicles(vehicles);

        System.out.print("\nENTER THE REGISTRATION NUMBER OF VEHICLE TO CALCULATE TAX - ");
        String regNo = scanner.nextLine();

        for(Vehicle v : vehicles) {
            if(v.getRegistrationNumber().equals(regNo)) {
                v.calculateTax();
                v.updateTaxInDB();
                System.out.printf("VEHICLE TAX FOR REGISTRATION NO - %s IS %.2f\n", regNo, v.getTaxAmount());
                return;
            }
        }
        System.out.println("Vehicle not found!");
    }

    private static void displayAllVehicles(ArrayList<Vehicle> vehicles) {
        if(vehicles.isEmpty()) {
            System.out.println("\nNo Data Present at This Moment");
            return;
        }
        Utils.displayVehicles(vehicles);
    }
}
