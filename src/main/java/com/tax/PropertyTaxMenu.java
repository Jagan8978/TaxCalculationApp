package com.tax;

import java.util.ArrayList;

public class PropertyTaxMenu {

    public static void handlePropertyTaxMenu(ArrayList<Property> properties, java.util.Scanner scanner) {
        boolean back = false;
        while(!back) {
            System.out.println("+---------------------------+");
            System.out.println("| 1. ADD PROPERTY DETAILS   |");
            System.out.println("| 2. CALCULATE PROPERTY TAX |");
            System.out.println("| 3. DISPLAY ALL PROPERTIES |");
            System.out.println("| 4. BACK TO MAIN MENU      |");
            System.out.println("+---------------------------+");

            int choice = Utils.getValidIntegerInput(scanner, "Enter your choice: ", 1, 4);

            switch(choice) {
                case 1 : addPropertyDetails(properties, scanner); break;
                case 2 : calculatePropertyTax(properties, scanner); break;
                case 3 : displayAllProperties(properties); break ;
                case 4 : back = true;
            }
        }
    }

    private static void addPropertyDetails(ArrayList<Property> properties, java.util.Scanner scanner) {
        System.out.println("\nENTER THE PROPERTY DETAILS BELOW :- \n");

        try {
            double baseValue = Utils.getValidDoubleInput(scanner, "ENTER THE BASE VALUE OF LAND - ", 0.1, Double.MAX_VALUE);
            double builtUpArea = Utils.getValidDoubleInput(scanner, "ENTER THE BUILT-UP AREA OF LAND - ", 0.1, Double.MAX_VALUE);
            double ageOfLand = Utils.getValidDoubleInput(scanner, "ENTER THE AGE OF LAND IN YEARS - ", 0.1, Double.MAX_VALUE);
            boolean isInCity = Utils.getYesNoInput(scanner, "IS THE LAND LOCATED IN CITY?(Y: YES, N: NO) - ");

            Property property = new Property(builtUpArea, ageOfLand, baseValue, isInCity);
            properties.add(property);
            property.saveToDB();
            System.out.println("\nProperty details added successfully!");

        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void calculatePropertyTax(ArrayList<Property> properties, java.util.Scanner scanner) {
        if(properties.isEmpty()) {
            System.out.println("\nNo properties available. Please add properties first.");
            return;
        }

        Utils.displayProperties(properties);

        int propertyId = Utils.getValidIntegerInput(scanner, "\nENTER THE PROPERTY ID TO CALCULATE THE TAX - ", 1, properties.size());
        Property selectedProperty = properties.get(propertyId - 1);
        selectedProperty.calculateTax();
        selectedProperty.updateTaxInDB();
        System.out.printf("PROPERTY TAX FOR PROPERTY ID - %d IS %.2f\n", propertyId, selectedProperty.getTaxAmount());
    }

    private static void displayAllProperties(ArrayList<Property> properties) {
        if(properties.isEmpty()) {
            System.out.println("\nNo Data Present at This Moment");
            return;
        }
        Utils.displayProperties(properties);
    }
}
