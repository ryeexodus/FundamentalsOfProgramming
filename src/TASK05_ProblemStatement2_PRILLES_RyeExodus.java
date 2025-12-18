/**
 *Name: [PRILLES, RYE EXODUS]
 * Date: [06/09/2025]
 * Section: [bit112l-OBd]
 */

import java.util.Scanner;

public class TASK05_ProblemStatement2_PRILLES_RyeExodus {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        /*
        Kilometers to miles
        A program that ask user for distance in kilometers.
        Then, output distance in miles.
        Note that, 1 km is equivalent to 0.6214 miles.
         */

        System.out.println("=== Kilometers to Miles ==="); //Title
        System.out.println("(1 km is equivalent to 0.6214 miles)"); //Disclaimer

        //Variable Declaration

        double distance; // User input in km
        double kmToMilesRate = 0.6214; // How many Miles in 1km
        double miles; // Result

        //INPUT
        System.out.print("Please Enter the Distance in Kilometer(km): "); // Get the user's input
        distance = scanner.nextDouble(); // Store the data

        //PROCESS
        miles = distance * kmToMilesRate; //Calculate

        //OUTPUT
        System.out.printf("This is the distance in Miles: %.4f mi.", miles); //Display result
        scanner.close(); //Close scanner

    }
}
