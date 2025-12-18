/**
 *Name: [PRILLES, RYE EXODUS]
 * Date: [06/09/2025]
 * Section: [bit112l-OBd]
 */

import java.util.Scanner;

public class TASK05_ProblemStatement3_PRILLES_RyeExodus {
    static public void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        /* Arithmetic Operations.
        Program that ask the user for 2 input numbers.
        Then print the added result, subtracted, multiplied and divided
        (follow the rules of each operation).*/

        System.out.print("=== Simple Arithmetic Calculator ====");//Title

        //Declaration of Variables
        double num1; // to store the first number
        char operation; // to store the chosen operation symbol
        double num2; // to store the second number
        double result; //to store and display result

        //INPUT
        System.out.print("\nPlease enter the first number: ");
        num1 = scanner.nextDouble(); //read the first number

        System.out.print("Please select the operation( +, -, *, / ): ");
        operation = scanner.next().charAt(0); // read first character of input

        System.out.print("Please enter the second number: ");
        num2 = scanner.nextDouble(); //read the second number

        // PROCESS + CONDITIONS + OUTPUT
        if (operation == '+') { //Perform Addition
            result = num1 + num2;
            System.out.printf("The answer is: %.2f%n", result);
        }
        else if (operation == '-') { //Perform Subtraction
            result = num1 - num2;
            System.out.printf("The answer is: %.2f%n", result);
        }
        else if (operation == '*') { //Perform Multiplication
            result = num1 * num2;
            System.out.printf("The answer is: %.2f%n", result);
        }
        else if (operation == '/') { //Perform Division

            if (num2 == 0) { // Division by zero is not allowed
                System.out.println("Error: Cannot divide by zero.");
            } else if (num2 == 1) { // Dividing by 1 returns the same number
                System.out.printf("Dividing by 1 gives the same number: %.2f%n", num1);
            } else { //Perform Division
                result = num1 / num2;
                System.out.printf("The answer is: %.2f%n", result);
            }
        }
        else {
            System.out.println("Invalid operation selected."); // Error
        }

        scanner.close();
    }
}

