/**
 * Name: Prilles, Rye Exodus
 * Subject and Code: Fundamentals of Programming || 3134
 */

import java.util.Scanner;

public class Task14_Prilles_RyeExodus{
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);


            System.out.println("------ WEEKLY SALES TRACKING SYSTEM -----\n");

            //Input and Validate Daily Sales
            double[] sales = new double[7]; // Array to store sales for each day of the week

            // Loop through each day using sales.length for flexibility
            for (int i = 0; i < sales.length; i++) {
                double input;
                boolean valid = false;

                // do–while ensures the prompt runs at least once
                do {
                    System.out.print("Enter sales for Day " + (i + 1) + ": ");
                    input = scanner.nextDouble();

                    if (input < 0) {
                        System.out.println("Invalid input. Sales cannot be negative.");
                    } else {
                        sales[i] = input; // Store valid input in the array
                        valid = true;     // Exit loop once valid input is given
                    }
                } while (!valid);
            }


            // Display All Daily Sales
            System.out.println("\n------- DAILY SALES LIST ------\n");
            for (int i = 0; i < sales.length; i++) {
                System.out.printf("Day %d: ₱%.2f%n", (i + 1), sales[i]);
            }


            // Display Weekly Summary Report
            System.out.println("\n------ WEEKLY SALES SUMMARY ------\n");

            // Perform Sales Calculations
            double total = 0; // Accumulator for total sales
            double highest = sales[0]; // Initialize highest with Day 1
            double lowest = sales[0];  // Initialize lowest with Day 1
            int highestDay = 1;        // Track which day had the highest sales
            int lowestDay = 1;         // Track which day had the lowest sales

            // Loop through sales array to compute totals and find extremes
            for (int i = 0; i < sales.length; i++) {
                total += sales[i]; // Add current day's sales to total

                if (sales[i] > highest) {
                    highest = sales[i];
                    highestDay = i + 1; // Store the day number (1-based index)
                }

                if (sales[i] < lowest) {
                    lowest = sales[i];
                    lowestDay = i + 1; // Store the day number (1-based index)
                }
            }

            double average = total / sales.length; // Compute average daily sales

            // Display results / Weekly sales summary
            System.out.printf("Total Sales: ₱%.2f%n", total); //printf for formatting
            System.out.printf("Average Daily Sales: ₱%.2f%n", average);
            System.out.printf("Highest Sales: ₱%.2f (Day %d)%n", highest, highestDay);
            System.out.printf("Lowest Sales: ₱%.2f (Day %d)%n", lowest, lowestDay);

            scanner.close(); // Close scanner
        }
    }