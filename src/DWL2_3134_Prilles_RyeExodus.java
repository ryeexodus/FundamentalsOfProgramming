/*
Name: Rye Exodus Prilles
Code and Subject: 3134 || Fundamentals of Programming
 */

import java.util.Scanner;

public class DWL2_3134_Prilles_RyeExodus {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Did you have a good day?\n"); //Question
        System.out.print("Y = Yes and N = No\n"); // Instruction

        //Declare variables
        String yesOrNo;
        boolean validInput = true; //if valid or invalid input

        do{
            System.out.print("Enter Y or N: "); //Prompt
            yesOrNo = sc.nextLine().toUpperCase(); //Store and make input uppercase

            switch(yesOrNo) { //Conditions
                case "Y"-> //if input is Y or y
                        System.out.print("YES? Sweet, sounds like a win!");
                case "N" -> //if input is N or n
                        System.out.print("NO? Sorry to hear that. Hopefully tomorrow treats you better.");
                default -> { //If invalid input
                    System.out.print("Error! Try Again, Bud! \n");
                    validInput = false;
            }
        }

        }while(!validInput); //Condition for loop to keep going or stop

        sc.close(); //close scanner
    }
}
