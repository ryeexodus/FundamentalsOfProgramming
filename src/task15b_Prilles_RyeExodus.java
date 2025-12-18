/**
 * Name: Prilles, Rye Exodus
 * Subject and Code: Fundamentals of Programming || 3134
 */

import java.util.Scanner;

public class task15b_Prilles_RyeExodus {
    public static void main (String []args){
        // Create a Scanner object to read user input from the console
        Scanner scanner = new Scanner(System.in);

        // Display a heading message for the program
        System.out.println("Process only Vowels");

        // Prompt the user to enter a word
        System.out.print("Please enter a word: ");
        String word = scanner.nextLine(); // Read the entire word as a string

        // Loop through each character in the word
        for(int i = 0; i < word.length(); i++ ) {
            // Get the character at the current position
            char letter = word.charAt(i);

            // Use a switch expression to check if the character is a vowel
            switch (letter) {
                // If the character is one of these vowels, do nothing special
                case 'a', 'e', 'i', 'o', 'u' -> {
                    // Allowed vowels will be printed after the switch
                }
                // If the character is not a vowel, skip this iteration
                default -> {
                    continue; // Jump to the next character in the loop
                }
            }

            // Print the vowel followed by a space
            System.out.print(letter + " ");
        }

        // Close the scanner to free system resources
        scanner.close();
    }
}

/*
Program Explanation:
- The program asks the user to enter a word.
- It loops through each character in the word.
- If the character is a vowel (a, e, i, o, u), it prints it.
- If the character is a consonant, the loop uses 'continue' to skip it.
- Output: Only vowels from the entered word are displayed.
*/
