/**
 * Name: Prilles, Rye Exodus
 * Subject and Code: Fundamentals of Programming || 3134
 */

import java.util.Scanner;

public class task15a_Prilles_RyeExodus {
    public static void main(String[] args){
        // Create a Scanner object to read user input from the console
        Scanner scanner = new Scanner(System.in);

        // Display a heading message for the program
        System.out.println("Skip multiples of three");

        // Prompt the user to enter a number (upper limit for the loop)
        System.out.print("Enter a number: ");
        int number = scanner.nextInt(); // Read the integer input

        // Loop from 1 up to the entered number
        for(int i = 1; i <= number; i++){
            // If the current number is divisible by 3, skip this iteration
            if(i % 3 == 0) {
                continue; // Jump to the next number
            }
            // Otherwise, print the number followed by a space
            System.out.print(i + " ");
        }

        // Print a final message after the loop finishes
        System.out.println("\nDone.");

        // Close the scanner to free system resources
        scanner.close();
    }
}

/*
Program Explanation:
- The program asks the user for a number (e.g., 15).
- It loops through numbers starting at 1 up to that number.
- If a number is divisible by 3, the loop uses 'continue' to skip it.
- All other numbers are printed in sequence.
- Example: Input 15 → Output: 1 2 4 5 7 8 10 11 13 14 Done.
*/
