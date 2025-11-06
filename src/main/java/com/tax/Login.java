package com.tax;

import java.util.Scanner;

public class Login {

    public static boolean login(Scanner scanner) {
        System.out.println("+--------------------------------------+");
        System.out.println("| WELCOME TO TAX CALCULATION APP       |");
        System.out.println("+--------------------------------------+");
        System.out.println("PLEASE LOGIN TO CONTINUE -");
        System.out.print("USERNAME - ");
        String username = scanner.nextLine();
        System.out.print("PASSWORD - ");
        String password = scanner.nextLine();

        if(username.equals("admin") && password.equals("admin123")) {
            System.out.println("\nLogin Successful!\n");
            return true;
        } else {
            System.out.println("\nInvalid credentials!");
            return false;
        }
    }
}
