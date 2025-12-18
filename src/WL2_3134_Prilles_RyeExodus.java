/*
Name: Rye Exodus Prilles
Subject Code: 3134
 */

import java.util.Scanner;

public class WL2_3134_Prilles_RyeExodus {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        //Declare Variables
        int num; //number from the user
        int i =1; //iteration
        int sum = 0; //sum

        System.out.println(" ---SUM OF NATURAL NUMBERS CALCULATOR--- \n");//Title

        //Input
        System.out.print("Enter a positive number: "); //Get user input
        num =sc.nextInt();

        //Loop and Condition
        while(i <= num){ // Loop from 1 up to the number entered
            sum += i; //Add i to sum
            i++; // move to the next number
        }

        //Output
        System.out.print("Sum: " + sum);

        sc.close();

    }

}
