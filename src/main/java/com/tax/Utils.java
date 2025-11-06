package com.tax;

import java.util.ArrayList;
import java.util.Scanner;

public class Utils {

    public static int getValidIntegerInput(Scanner scanner, String prompt, int min, int max) {
        while(true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                if(value < min || value > max) {
                    System.out.println("Error: Value must be between " + min + " and " + max);
                    continue;
                }
                return value;
            } catch(NumberFormatException e) {
                System.out.println("Error: Please enter a valid number!");
            }
        }
    }

    public static double getValidDoubleInput(Scanner scanner, String prompt, double min, double max) {
        while(true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                if(value < min || value > max) {
                    System.out.println("Error: Value must be between " + min + " and " + max);
                    continue;
                }
                return value;
            } catch(NumberFormatException e) {
                System.out.println("Error: Please enter a valid number!");
            }
        }
    }

    public static boolean getYesNoInput(Scanner scanner, String prompt) {
        while(true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toUpperCase();
            if(input.equals("Y")) return true;
            if(input.equals("N")) return false;
            System.out.println("Error: Please enter Y or N only!");
        }
    }

    public static String getValidRegistrationNumber(Scanner scanner) {
        while(true) {
            System.out.print("ENTER THE VEHICLE REGISTRATION NUMBER - ");
            String input = scanner.nextLine().trim();
            if(input.length() != 4) {
                System.out.println("Error: Registration number must be 4 digits!");
                continue;
            }
            try {
                int value = Integer.parseInt(input);
                if(value == 0) {
                    System.out.println("Error: Registration number cannot be 0000!");
                    continue;
                }
                return input;
            } catch(NumberFormatException e) {
                System.out.println("Error: Registration number must contain only digits!");
            }
        }
    }

    public static void displayProperties(ArrayList<Property> properties) {
        System.out.println("\n" + "=".repeat(95));
        System.out.printf("%-5s %-15s %-15s %-15s %-15s %-20s\n",
                "ID", "BUILT-UP AREA", "BASE PRICE", "AGE(YEARS)", "IN CITY", "PROPERTY TAX");
        System.out.println("=".repeat(95));
        for(int i = 0; i < properties.size(); i++) {
            Property p = properties.get(i);
            System.out.printf("%-5d %-15.2f %-15.2f %-15.2f %-15s %-20.2f\n",
                    (i+1), p.getBuiltUpArea(), p.getBaseValue(), p.getAgeFactor(),
                    (p.isInCity() ? "Y" : "N"), p.getTaxAmount());
        }
        System.out.println("=".repeat(95));
    }

    public static void displayVehicles(ArrayList<Vehicle> vehicles) {
        System.out.println("\n" + "=".repeat(110));
        System.out.printf("%-10s %-12s %-12s %-12s %-15s %-20s %-15s\n",
                "REG NO", "BRAND", "VELOCITY", "SEATS", "TYPE", "PURCHASE COST", "VEHICLE TAX");
        System.out.println("=".repeat(110));
        for(Vehicle v : vehicles) {
            String type = v.getVehicleType() == 1 ? "PETROL" : (v.getVehicleType() == 2 ? "DIESEL" : "CNG/LPG");
            System.out.printf("%-10s %-12s %-12d %-12d %-15s %-20.2f %-15.2f\n",
                    v.getRegistrationNumber(), v.getBrand(), v.getMaxVelocity(),
                    v.getCapacity(), type, v.getPurchaseCost(), v.getTaxAmount());
        }
        System.out.println("=".repeat(110));
    }

    public static void displayTotal(ArrayList<Property> properties, ArrayList<Vehicle> vehicles) {
        if(properties.isEmpty() && vehicles.isEmpty()) {
            System.out.println("\nNo Data Present at This Moment");
            return;
        }

        double totalPropertyTax = properties.stream().mapToDouble(Property::getTaxAmount).sum();
        double totalVehicleTax = vehicles.stream().mapToDouble(Vehicle::getTaxAmount).sum();
        double grandTotal = totalPropertyTax + totalVehicleTax;

        System.out.println("\n+" + "-".repeat(80) + "+");
        System.out.println("|" + " ".repeat(80) + "|");
        System.out.printf("| %-10s %-30s %-15s %-20s |\n", "SR. NO", "PARTICULAR", "QUANTITY", "TAX");
        System.out.println("|" + " ".repeat(80) + "|");
        System.out.printf("| %-10s %-30s %-15d %-20.2f |\n",
                "1", "PROPERTIES", properties.size(), totalPropertyTax);
        System.out.printf("| %-10s %-30s %-15d %-20.2f |\n",
                "2", "VEHICLES", vehicles.size(), totalVehicleTax);
        System.out.println("|" + " ".repeat(80) + "|");
        System.out.println("| " + "-".repeat(78) + " |");
        System.out.printf("| %-58s %-20.2f|\n", "TOTAL", grandTotal);
        System.out.println("| " + "-".repeat(78) + " |");
        System.out.println("+" + "-".repeat(80) + "+");
    }
}
