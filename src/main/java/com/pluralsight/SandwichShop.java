package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prices
        final double REGULAR_PRICE = 5.45;
        final double LARGE_PRICE   = 8.95;

        // Loaded add-ons
        final double REGULAR_LOADED_ADD = 1.00;
        final double LARGE_LOADED_ADD   = 1.75;

        // Discounts
        final double STUDENT_DISCOUNT = 0.10; // 10% off
        final double SENIOR_DISCOUNT  = 0.20; // 20% off

        // --- Input ---
        System.out.println("=== Sandwich Shop (Loaded Option) ===");
        System.out.println("Sizes: 1) Regular ($5.45)  2) Large ($8.95)");
        System.out.print("Choose sandwich size (1 or 2): ");
        int size = sc.nextInt();

        System.out.print("Would you like it loaded? (yes/no): ");
        String loadedAns = sc.next().trim().toLowerCase();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // --- Determine base price ---
        double basePrice;
        if (size == 1) {
            basePrice = REGULAR_PRICE;
        } else if (size == 2) {
            basePrice = LARGE_PRICE;
        } else {
            System.out.println("Invalid size. Please run again and choose 1 or 2.");
            sc.close();
            return;
        }

        // --- Add loaded cost if requested ---
        boolean isLoaded = loadedAns.equals("yes") || loadedAns.equals("y");
        double loadedAdd = 0.0;
        if (isLoaded) {
            loadedAdd = (size == 1) ? REGULAR_LOADED_ADD : LARGE_LOADED_ADD;
        }

        // --- Determine discount rate ---
        double discountRate = 0.0;
        if (age <= 17) {
            discountRate = STUDENT_DISCOUNT;
        } else if (age >= 65) {
            discountRate = SENIOR_DISCOUNT;
        }

        // --- Calculate totals ---
        double subtotal = basePrice + loadedAdd;    // add-on first
        double discountAmount = subtotal * discountRate; // then discount
        double finalPrice = subtotal - discountAmount;

        // --- Output ---
        System.out.printf("Your sandwich costs: $%.2f%n", finalPrice);

        sc.close();
    }
}