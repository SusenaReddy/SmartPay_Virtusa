import model.Customer;
import model.Bill;
import service.BillingService;
import util.InputValidator;
import util.ReceiptFormatter;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BillingService billingService = new BillingService();

        while (true) {

            System.out.println("\n===== SMARTPAY SYSTEM =====");
            System.out.println("1. Electricity Bill");
            System.out.println("2. Water Bill");
            System.out.println("Type Exit to quit");

            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            // Exit condition
            if (choice.equalsIgnoreCase("Exit")) {
                System.out.println("Thank you for using SmartPay!");
                break;
            }

            String type;

            if (choice.equals("1")) {
                type = "Electricity";
            } else if (choice.equals("2")) {
                type = "Water";
            } else {
                System.out.println("❌ Invalid choice!");
                continue;
            }

            try {
                // Input
                System.out.print("Enter Customer Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Previous Reading: ");
                int prev = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Current Reading: ");
                int curr = Integer.parseInt(sc.nextLine());

                // ✅ Input Validation (UNCHANGED)
                InputValidator.validateReadings(prev, curr);

                // Create objects
                Customer customer = new Customer(name, prev, curr);
                int units = customer.getUnitsConsumed();

                // Business logic (UNCHANGED)
                Bill bill = billingService.generateBill(units, type);

                // ✅ Formatted Output (UNCHANGED)
                String receipt = ReceiptFormatter.format(customer, bill, type);

                System.out.println("\n" + receipt);

            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}