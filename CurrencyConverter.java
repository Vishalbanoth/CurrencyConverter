import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        double amount;
        double convertedAmount;

        do {
            System.out.println("\n===== CURRENCY CONVERTER =====");
            System.out.println("1. INR to USD");
            System.out.println("2. USD to INR");
            System.out.println("3. INR to EUR");
            System.out.println("4. EUR to INR");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter amount in INR: ₹");
                    amount = sc.nextDouble();

                    convertedAmount = amount / 83.0; // 1 USD = 83 INR
                    System.out.printf("Converted Amount: $%.2f\n", convertedAmount);
                    break;

                case 2:
                    System.out.print("Enter amount in USD: $");
                    amount = sc.nextDouble();

                    convertedAmount = amount * 83.0;
                    System.out.printf("Converted Amount: ₹%.2f\n", convertedAmount);
                    break;

                case 3:
                    System.out.print("Enter amount in INR: ₹");
                    amount = sc.nextDouble();

                    convertedAmount = amount / 90.0; // 1 EUR = 90 INR
                    System.out.printf("Converted Amount: €%.2f\n", convertedAmount);
                    break;

                case 4:
                    System.out.print("Enter amount in EUR: €");
                    amount = sc.nextDouble();

                    convertedAmount = amount * 90.0;
                    System.out.printf("Converted Amount: ₹%.2f\n", convertedAmount);
                    break;

                case 5:
                    System.out.println("Thank you for using the Currency Converter!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}