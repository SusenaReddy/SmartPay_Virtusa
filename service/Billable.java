package service;

public interface Billable {
    double calculateTotal(int units, String type);
}