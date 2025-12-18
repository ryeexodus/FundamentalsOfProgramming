/*
Name: Rye Exodus Prilles
Subject Code: 3134
 */

import java.util.Scanner;

public class WL1_3134_Prilles_RyeExodus {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        //Declare variable
        String name = "";
        int numToPrint = 0;
        int timesToPrint;

        System.out.println(" --- PRINTS NAME --- \n");//Title


        System.out.print("Enter your name: ");//Get user input
        name = sc.nextLine();
        System.out.print("How many times you want to print it?: ");
        timesToPrint = sc.nextInt();

        /*
        //[1]Get user input, [2]Checks if the entry is valid, and [3] Ask user again if invalid input
        while(!name.matches("[A-Za-z ]+")){ //Set the condition

            System.out.print("Enter your name: ");//Get user input
            name = sc.nextLine();

            System.out.print("How many times you want to print it?: ");
            timesToPrint = sc.nextInt();

            if(!name.matches("[A-Za-z ]+")) { //Print what will happen if the condition is met
                System.out.println("Input cannot be empty and must contain only letters and spaces.!");
            }
        }

         */
        //Prints name 100 times.
        while(numToPrint < timesToPrint){ //Set the amount of times the name is to be printed

            System.out.println(name);
            numToPrint++; //Increment the number of times the name will be printed until it reaches condition
            }

        sc.close(); //Close the scanner
    }
}

/*
If you just need to print name 100x, you can just write:

System.out.print("Enter your name: ");
            name = sc.nextLine();

while(numToPrint < 100){
            System.out.println(name);
            numToPrint++;
            }

 */