/*
Name: Rye Exodus Prilles
Code and Subject: 3134 || Fundamentals of Programming
 */

import java.util.Scanner;

public class DWL1_3134_Prilles_RyeExodus {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        int num; //Declare variable

        System.out.print(" --- Even Number Only --- \n");//Title

        do{
            System.out.print("Enter an Even number ( range is 1 - 10): "); //Get user input
            num = sc.nextInt(); //Store user input

            //Conditions
            if(num < 1 || num > 10){ //Checks if it is in range
                System.out.print("Your number is: " + num + "\n");
                System.out.print("It is out of range! Try Again. \n");
            }
            if(num % 2 != 0 ){ // Checks if it is even
                System.out.print("Your number is: " + num + "\n");
                System.out.println("That is an Odd number! Try Again.");
            }

        } while((num < 1 || num > 10) || (num % 2 != 0) ); //Condition to keep on or to stop looping

        //Display after escaping the loop / Valid Input
        System.out.print("Your number is: " + num + "\n");
        System.out.print("Yep. That's an Even number.");

        sc.close(); //close the scanner

    }
}

