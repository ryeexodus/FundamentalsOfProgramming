import java.util.Scanner;

public class WeeklySalesTrackingSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Input and Validate Daily Sales
        double[] sales = new double[7]; // Array to store 7 days of sales

        for (int i = 0; i < 7; i++) {
            while (true) {
                System.out.print("Enter sales for Day " + (i + 1) + ": ");
                double input = scanner.nextDouble();

                if (input < 0) {
                    System.out.println("Error: Sales cannot be negative. Please re-enter.");
                } else {
                    sales[i] = input;
                    break; // Exit validation loop once valid input is given
                }
            }
        }

        // Step 2: Perform Sales Calculations
        double total = 0;
        double highest = sales[0];
        double lowest = sales[0];

        int highestDay = 1;
        int lowestDay = 1;

        for (int i = 0; i < 7; i++) {
            total += sales[i];

            if (sales[i] > highest) {
                highest = sales[i];
                highestDay = i + 1;
            }

            if (sales[i] < lowest) {
                lowest = sales[i];
                lowestDay = i + 1;
            }
        }

        double average = total / 7;

        // Step 3: Display All Daily Sales
        System.out.println("\n--- Daily Sales Report ---");
        for (int i = 0; i < 7; i++) {
            System.out.printf("Day %d: $%.2f%n", (i + 1), sales[i]);
        }

        // Step 4: Display Weekly Summary Report
        System.out.println("\n--- Weekly Summary Report ---");
        System.out.printf("Total Sales: $%.2f%n", total);
        System.out.printf("Average Daily Sales: $%.2f%n", average);
        System.out.printf("Highest Sales: $%.2f (Day %d)%n", highest, highestDay);
        System.out.printf("Lowest Sales: $%.2f (Day %d)%n", lowest, lowestDay);

        scanner.close();
    }
}

/*
import java.util.Scanner;

public class Task14_Prilles_RyeExodus {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Declare variables
        double[] sales = new double[7];
        double average;
        double totalSales = 0.0;
        boolean validInput = true;

        double highestSale;
        int highestDayIndex = 0;

        double lowestSale;
        int lowestDayIndex = 0;

        System.out.println("------ WEEKLY SALES TRACKING SYSTEM ------\n");

        for (int i = 0; i < sales.length; i++) {

            // Flag for validating the CURRENT day's entry
            boolean validEntry = false;

            do {
                System.out.print("Enter sales for Day " + (i + 1) + " : ");

                // Read the input
                sales[i] = scanner.nextDouble();

                // Check for negative input
                if (sales[i] < 0) {
                    System.out.println("Invalid Input. Sales cannot be negative. Please re-enter.");
                    // validEntry remains false, ensuring the do-while loop repeats

                    // Set the outer loop flag to false to ensure a full array restart later
                    validInput = false;
                } else {
                    // Input is valid, so set flag to true to exit this inner do-while loop
                    validEntry = true;
                }
            } while (!validEntry); // Loop continues as long as input for THIS day is NOT valid (false)

            // Since the full loop must restart if any day was invalid, we use 'break'
            // to exit the outer 'for' loop immediately if 'validInput' was set to false.
            if (!validInput) {
                break;
            }
        }

        //Display the daily sales list from weekly sales tracking system
        System.out.println("\n------ DAILY SALES LIST ------\n");

        for (int j = 0; j < sales.length; j++) {
            System.out.printf("Day %d Sales: ₱%.2f %n", (j + 1), sales[j]);
        }

        System.out.println("\n------ WEEKLY SALES SUMMARY ------\n");

        highestSale = sales[0]; //Initialized
        lowestSale = sales[0];

        for (int k = 0; k < sales.length; k++) {
            totalSales += sales[k]; // To find the total sales

            if (sales[k] > highestSale) { //Condition for Highest Sale
                highestSale = sales[k];
                highestDayIndex = k;
            }
            if (sales[k] < lowestSale) { //Condition for Lowest Sale
                lowestSale = sales[k];
                lowestDayIndex = k;

            }
        }
        average = totalSales / sales.length; // Compute for the average

        System.out.printf("Total Sales: ₱ %.2f %n", totalSales);
        System.out.printf("Average Daily Sales: ₱ %.2f %n", average);
        System.out.printf("Highest Sale: ₱ %.2f (Day %d)%n", highestSale, (highestDayIndex + 1));
        System.out.printf("Lowest Sale: ₱ %.2f (Day %d)%n", lowestSale, (lowestDayIndex + 1));

        scanner.close();
    }
}
 */