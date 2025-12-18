/*
Name: Prilles, Rye Exodus
Class Code and Subject: 3134 | Fundamentals of Programming
*/

import java.util.Scanner;

public class TASK08_LeapYearChecker_Prilles_RyeExodus {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        //Declare variables
        int year;
        String isItaLeapYear;

        //Title
        System.out.println(" --- Leap Year Checker --- \n");

        //Get the year from the user
        System.out.print("What year is it ? : ");
        year = scanner.nextInt();

        isItaLeapYear = (year % 4 == 0 &&
                (year % 100 != 0 || year % 400== 0)) ? "A Leap Year" : " Not a Leap Year";

        //Display the result
        System.out.println("It is: " + year + "!" +
                "\nIt is: " + isItaLeapYear);

        scanner.close();

    }
}

 /*

        LeapYearChecker:

        A year is a leap year if:
        It is divisible by 4
            Example: 2024 ÷ 4 = 506 (no remainder, so it might be a leap year).
        BUT if the year is also divisible by 100, then it is NOT a leap year.
            Example: 1900 ÷ 100 = 19 (no remainder, so normally not a leap year).
        EXCEPT if the year is divisible by 400, then it is a leap year.
            Example: 2000 ÷ 400 = 5 (no remainder, so it is a leap year).


*/