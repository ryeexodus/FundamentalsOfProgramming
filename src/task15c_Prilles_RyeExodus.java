/**
 * Name: Prilles, Rye Exodus
 * Subject and Code: Fundamentals of Programming || 3134
 */


import java.util.Scanner;

public class task15c_Prilles_RyeExodus {
    public static void main(String[] args) {
        // Create a Scanner object to read user input from the console
        Scanner scanner = new Scanner(System.in);

        // Display a heading message for the program
        System.out.println("Maximum Purchase Limit");

        // Loop up to 20 times to simulate adding items to the cart
        for (int i = 0; i < 20; i++) {
            // Prompt the user to enter the name of the item
            // (i + 1) ensures item numbers start at 1 instead of 0
            System.out.print("Please add item # " + (i + 1) + ": ");
            String item = scanner.nextLine(); // Read the item name

            // If the item number reaches 12, stop the shopping process
            if (i + 1 == 12) {
                System.out.println("Cart is full, processing checkout");
                break; // Exit the loop immediately
            }
        }

        // Close the scanner to free system resources
        scanner.close();
    }
}

/*
Program Explanation:
- The loop runs from 1 to 20 to simulate adding items.
- Each iteration asks the user to input an item name.
- Once the 12th item is added, the program prints a message
  and breaks out of the loop to simulate checkout.
*/