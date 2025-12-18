/**
 *Name: [PRILLES, RYE EXODUS]
 * Date: [06/09/2025]
 * Section: [bit112l-OBd]
 */

import java.util.Scanner; //Import Scanner

public class TASK05_ProblemStatement1_PRILLES_RyeExodus {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in); //Scanner object

        /*
         Simple Money Exchange Program :
         Program that allows the user to input money in Peso (PHP).
         Then the program will convert the money to US Dollars (USD)
         and display the result. The exchange rate is 1 USD  =  57.15  PHP.
        */

System.out.println("=== Simple Money Exchange Program ==="); //Title
System.out.println("(The exchange rate is $1 = ₱57.15.)"); //Disclaimer

//Declaration of Variables
        double phPesoExchangeRate = 57.15; // Per dollar
        double phPeso; // Input
        double usDollars; // Output/Result

//INPUT
      System.out.print("Please enter the amount of money in Peso(PHP): " + "₱"); // Get the user input
      phPeso = scanner.nextDouble(); // Store data

//PROCESS
        usDollars= phPeso/phPesoExchangeRate ; //Formula: Divide the amount by the exchange rate

//OUTPUT
      System.out.printf("Here is the amount of that in US Dollars(USD): $%.2f ", usDollars); //Display result
      // note: printf to show only 2 decimals

      scanner.close();//close the scanner
    }
}


