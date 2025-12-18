import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] sales = new double[7];
        double totalSales, average;
        double highestSale, lowestSale;
        int highestDayIndex, lowestDayIndex;

        System.out.println("------ WEEKLY SALES TRACKING SYSTEM ------\n");

        boolean validInput; // outer flag

        // Outer loop: keep repeating the whole week until all inputs are valid
        do {
            validInput = true; // reset before each week
            totalSales = 0.0;

            for (int i = 0; i < sales.length; i++) {
                boolean validEntry = false;

                do {
                    System.out.print("Enter sales for Day " + (i + 1) + " : ");
                    sales[i] = scanner.nextDouble();

                    if (sales[i] < 0) {
                        System.out.println("Invalid Input. Sales cannot be negative. Please re-enter.");
                        validInput = false; // mark week as invalid
                    } else {
                        validEntry = true;
                    }
                } while (!validEntry);
            }

            if (!validInput) {
                System.out.println("\n⚠️ Restarting input for the entire week due to invalid entry.\n");
            }
        } while (!validInput);

        // --- Calculations ---
        highestSale = sales[0];
        lowestSale = sales[0];
        highestDayIndex = 0;
        lowestDayIndex = 0;

        for (int i = 0; i < sales.length; i++) {
            totalSales += sales[i];

            if (sales[i] > highestSale) {
                highestSale = sales[i];
                highestDayIndex = i;
            }
            if (sales[i] < lowestSale) {
                lowestSale = sales[i];
                lowestDayIndex = i;
            }
        }

        average = totalSales / sales.length;

        // --- Reports ---
        System.out.println("\n--- Daily Sales Report ---");
        for (int i = 0; i < sales.length; i++) {
            System.out.printf("Day %d: $%.2f%n", (i + 1), sales[i]);
        }

        System.out.println("\n--- Weekly Summary Report ---");
        System.out.printf("Total Sales: $%.2f%n", totalSales);
        System.out.printf("Average Daily Sales: $%.2f%n", average);
        System.out.printf("Highest Sales: $%.2f (Day %d)%n", highestSale, highestDayIndex + 1);
        System.out.printf("Lowest Sales: $%.2f (Day %d)%n", lowestSale, lowestDayIndex + 1);

        scanner.close();
    }
}