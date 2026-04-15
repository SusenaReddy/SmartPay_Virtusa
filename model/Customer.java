package model;

public class Customer {
    private String name;
    private int previousReading;
    private int currentReading;

    public Customer(String name, int previousReading, int currentReading) {
        this.name = name;
        this.previousReading = previousReading;
        this.currentReading = currentReading;
    }

    public String getName() {
        return name;
    }

    public int getUnitsConsumed() {
        return currentReading - previousReading;
    }

    public int getPreviousReading() {
        return previousReading;
    }

    public int getCurrentReading() {
        return currentReading;
    }
}