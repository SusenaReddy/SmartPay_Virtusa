package service;

import model.Bill;

public class BillingService implements Billable {

    @Override
    public double calculateTotal(int units, String type) {
        double amount = 0;

        // Slab logic
        if (units <= 100) {
            amount = units * 1;
        } else if (units <= 300) {
            amount = (100 * 1) + (units - 100) * 2;
        } else {
            amount = (100 * 1) + (200 * 2) + (units - 300) * 5;
        }

        double tax = type.equalsIgnoreCase("Electricity")
                ? amount * 0.10
                : amount * 0.05;

        return amount + tax;
    }

    public Bill generateBill(int units, String type) {

        double amount = 0;

        if (units <= 100) {
            amount = units * 1;
        } else if (units <= 300) {
            amount = (100 * 1) + (units - 100) * 2;
        } else {
            amount = (100 * 1) + (200 * 2) + (units - 300) * 5;
        }

        double tax = type.equalsIgnoreCase("Electricity")
                ? amount * 0.10
                : amount * 0.05;

        double total = amount + tax;

        return new Bill(amount, tax, total);
    }
}