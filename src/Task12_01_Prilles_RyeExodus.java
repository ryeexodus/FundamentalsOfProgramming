/**
 * Name: Rye Exodus Prilles
 * Code and Subject: 3134 | Fundamentals of Programming
 */

import java.util.Scanner;

public class Task12_01_Prilles_RyeExodus {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int startingNumber; //range
        int endingNumber; //range
        int odd; //to store odd starting number
        int even; //to store even starting number
        int oddCount = 0; //initialize for starting point of the count
        int evenCount = 0; //initialize for starting point of the count
        String options;
        boolean tryAgain = false; //condition to reuse the program

        System.out.print(" --- Even and Odd (Range and Count) --- \n");//Title

        do {

            System.out.print("Enter the starting number: "); //Get the starting number
            startingNumber = sc.nextInt();
            System.out.print("Enter the ending number: "); //Get the ending number
            endingNumber = sc.nextInt();

            even = (startingNumber % 2 == 0) ? startingNumber : startingNumber + 1; //Make sure to start with even number

            System.out.println("\nEven Numbers between " + startingNumber +" and " + endingNumber+ ":");
            while (even <= endingNumber) { // Start with the even starting number and Keep printing until the ending even number
                System.out.print(even + " "); //Display result
                even += 2; //adds two to the even number to proceed to the next even number
                evenCount++; //Counter for the number of even numbers
            }
            odd = (startingNumber % 2 == 0) ? startingNumber + 1 : startingNumber; //Make sure to start with odd number

            System.out.println("\nOdd Numbers between " + startingNumber +" and " + endingNumber + ":");
            while (odd <= endingNumber) { // Start with the odd starting number and Keep printing until the ending odd number
                System.out.print(odd + " "); //Display result
                odd += 2; //adds two to the odd number to proceed to the next odd number
                oddCount++; //Counter for the number of odd numbers

            }
            System.out.println(); // Not necessary, just for spacing
            System.out.print("\nTotal even numbers: " + evenCount); // Display total even numbers
            System.out.print("\nTotal odd numbers: " + oddCount+ "\n");// Display total odd numbers

            System.out.print("\nDo you want to try again? ([Y] - yes /[N] - no): ");//Prompt if user want to use the program again
            sc.nextLine(); //Consume new line, to run properly
            options = sc.nextLine().toUpperCase(); //Store option


            if(options.equals("Y")){ //Condition #1
                System.out.println("Great! Let's Try Again.");
                tryAgain = true; // Stay in the loop and use the program again
            }
            else if(options.equals("N")){ //Condition #2
                tryAgain = false; //Escape the loop
            }

        }while(tryAgain);//Condition to loop

        System.out.print("Thank you for using the program!"); //Once escaped the loop. Exit message.

        sc.close();


    }

}


/*

        Problem Statement 1: Create a Java program that will ask the user to input a starting
        number and an ending number. Using a while loop, the program should display all even and
        odd numbers within the given range. After displaying the numbers, the program must also
        show:

        ● The total number of even numbers
        ● The total number of odd numbers

        The program should then ask the user if they want to try again. If the user enters Y or y, the
        program will repeat the process using a do-while loop. If the user enters N or n, the program
        should end with the message:“Thank you for using the program!”

*/
