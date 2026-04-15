package model;

public class Bill {
    private double amount;
    private double tax;
    private double total;

    public Bill(double amount, double tax, double total) {
        this.amount = amount;
        this.tax = tax;
        this.total = total;
    }

    public double getAmount() { return amount; }
    public double getTax() { return tax; }
    public double getTotal() { return total; }
}