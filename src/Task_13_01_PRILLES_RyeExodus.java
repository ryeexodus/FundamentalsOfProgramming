/**
 * Name: Rye Exodus Prilles
 * Code and Subject: 3134 | Fundamentals of Programming
 */

import java.util.Scanner;

public class Task_13_01_PRILLES_RyeExodus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String password; // to store password
        int passLength; // to store password length
        char ch; // store characters
        String passwordStrength = ""; // store password strength
        boolean checkAgain = false; // condition for do-while loop 

        System.out.print("\n --- PASSWORD STRENGTH CHECKER --- \n");

        do {
            //Initialized for starting point; Should be inside the loop do-while loop
            int upperCaseCount = 0;
            int lowerCaseCount = 0;
            int digitsCount = 0;
            int specialCharCount = 0;
            int categories = 0;

            System.out.print("\nEnter your password: "); // Prompt to get the password
            password = scanner.nextLine(); // Store password
            passLength = password.length(); // Reassign for better readability and reusability


            //Checks each character
            for (int i = 0; i < passLength; i++) {
                ch = password.charAt(i); // Where the character checking should start

                if (Character.isUpperCase(ch)) {
                    upperCaseCount++; // Counts the uppercase letters
                } else if (Character.isLowerCase(ch)) {
                    lowerCaseCount++; // Counts the lowercase letters
                } else if (Character.isDigit(ch)) {
                    digitsCount++; // Counts the digits
                } else {
                    specialCharCount++; // Counts the special characters
                }
            }

            //Categories - to use for password conditions
            if (upperCaseCount > 0) { // Condition - If there is at least an Uppercase letter
                categories++; // if condition is true, add 1 to the category
            }
            if (lowerCaseCount > 0) { //Condition - If there is at least a Lowercase letter
                categories++;
            }
            if (digitsCount > 0) { // Condition -If there is at least a Digit
                categories++;
            }
            if (specialCharCount > 0) { // Condition -If there is at least a Special Character
                categories++;
            }

            //Password Conditions

            // Conditions for Weak
            if (passLength < 6) { // Password length is less than 6, OR
                passwordStrength = "Weak";
            } else if (digitsCount == 0 && specialCharCount == 0) { // Contains no digits, AND no special characters)
                passwordStrength = "Weak";

                // Conditions for Strong
            } else if (passLength >= 10 && categories == 4) { /* Password length is 10 or more, AND Contains uppercase,
                lowercase, digit, and special character */
                passwordStrength = "Strong";

                // Conditions for Moderate
            } else if (passLength <= 9 && categories >= 2) { /* Password length is 6 to 9 characters Has at least two
                of the following categories.*/
                passwordStrength = "Moderate";
            }

            // Display Output
            System.out.print("\n--- Password Analysis ---\n");
            System.out.print("Uppercase Letters: " + upperCaseCount + "\n");
            System.out.print("Lowercase Letters: " + lowerCaseCount + "\n");
            System.out.print("Digits: " + digitsCount + "\n");
            System.out.print("Special Characters: " + specialCharCount + "\n");
            System.out.print("\nPassword Length: " + passLength + "\n");

            System.out.print("\nPassword Strength: " + passwordStrength + "\n"); // Password Status/Strength

            // Prompt the user to choose whether to use the program again
            System.out.print("\nDo you want to check another password? [Y] - yes [N] - no: ");
            String options = scanner.nextLine().toUpperCase();

            // Conditions to use the program again.
            switch (options) {
                case "Y" -> { // Use the program again
                    checkAgain = true;
                    System.out.print("\n --- Great! Let's check another password. --- \n"); // Use again message
                }
                case "N" -> checkAgain = false; // Exit the loop and display exit message
            }


        }while(checkAgain); // If true, loop back to use the program again

        System.out.println("\n --- Thank you for using the Password Strength Checker Program. --- "); // Exit message

        scanner.close(); // close the scanner
    }
}
