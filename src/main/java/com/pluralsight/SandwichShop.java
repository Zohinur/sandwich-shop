package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
//Declaring and assigning the size of the sandwich
        double smallSandwich = 5.45;
        double largeSandwich = 8.95;


        System.out.print("choose a regular sandwich or a large sandwich: ");
        String userInput = myScanner.nextLine();
        System.out.print("What is your age: ");
        int userAge = myScanner.nextInt();

        if (userAge <= 17 && userInput.equals("regular")) {
            double priceRegualr = smallSandwich * 0.10;
            double newPricesmall = priceRegualr + smallSandwich;
            System.out.println("Your cost for a regular sandwich is" + newPricesmall);
        } else if (userAge <= 17 && userInput.equals("large")) {
            double largePrice = largeSandwich * 0.10;
            double newLarge = largePrice + largeSandwich;
            System.out.println("This is your price for large: "+ newLarge);
        } else if(userAge >= 65 && userInput.equals("regular") ) {
            double newRegular = smallSandwich * 0.20;
            double newPrice = newRegular + smallSandwich;
            System.out.println("This is new regular price for 65 and older"+ newPrice);
        } else if (userAge >= 65 && userInput.equals("large")) {
            double newLarge = largeSandwich * 0.20;
            double newPriceLarge = newLarge + largeSandwich;
            System.out.println("This is new price for a large sandwich" + newPriceLarge);
        }
    }
}