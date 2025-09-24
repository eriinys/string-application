package com.pluralsight;

public class Receipt {
    public static void main(String[] args) {
        String g = "gas";
        double pricePerGallon = 2.44;
        int quantity = 12;
        double totalPrice = pricePerGallon * quantity;
        System.out.println("The current price of " + g + " in Texas is " + pricePerGallon + " per gallon. You just filled up " + quantity + " gallons of gas, which came out to " + totalPrice + "!");
    }
}
