package util;

import model.Customer;
import model.Bill;

public class ReceiptFormatter {

    public static String format(Customer customer, Bill bill, String type) {

        return "========= SMARTPAY RECEIPT =========\n"
                + "Customer Name : " + customer.getName() + "\n"
                + "Bill Type     : " + type + "\n"
                + "Units         : " + customer.getUnitsConsumed() + "\n"
                + String.format("Amount        : $%.2f\n", bill.getAmount())
                + String.format("Tax           : $%.2f\n", bill.getTax())
                + String.format("Total         : $%.2f\n", bill.getTotal())
                + "====================================";
    }
}