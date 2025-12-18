/*
Name: Prilles, Rye Exodus
Class Code and Subject: 3134 | Fundamentals of Programming
*/

import java.util.Scanner;

public class TASK08_Valid_Triangle_Prilles_RyeExodus {
    public static void main(String []args){
        Scanner scanner = new Scanner(System.in);

        //Goal: Determine whether the triangle is valid.

        //Declaration of Variables
        double side1;
        double side2;
        double side3;
        String result;

        System.out.println(" --- Valid Triangle --- \n");

        //Prompt: Get the three(3) sides of the triangle
        System.out.println("Enter the sides of the triangle"); //Prompt
        System.out.print("Side 1: ");//Get the user Input
        side1 = scanner.nextDouble();
        System.out.print("Side 2: ");//Get the user Input
        side2 = scanner.nextDouble();
        System.out.print("Side 3: ");//Get the user Input
        side3 = scanner.nextDouble();

        //Following Triangle Inequality Theorem
        //More information commented after the program code
        result = ((side1 + side2 > side3)
                && (side2 + side3 > side1)
                && (side3 + side1 > side2)) ? "Valid Triangle":"Invalid Triangle"; //Checks whether valid or invalid


        System.out.println("Your triangle is: " + result); //Display the result

        scanner.close();

    }
}

/*

Triangle Inequality Theorem

The triangle inequality theorem states that, in a triangle,
the sum of lengths of any two sides is greater than the length of the third side.
Suppose a, b and c are the lengths of the sides of a triangle,
then, the sum of lengths of a and b is greater than the length c.
Similarly, b + c > a and a + c > b.
If, in any case, the given side lengths are not able to satisfy these conditions,
it means it is not possible to draw a triangle with those measurements.

For example:

side 1 = 2
side 2 = 5
side 3 = 6

Answer: Valid, because 2 + 5 = 7, thus > 6, and
6 + 5 = 11, which is > than 2, and 6 + 2 = 8, which is > 5

side 1 = 9
side 2 = 5
side 3 = 15

Answer: Invalid, because 9 + 5 = 14, thus < 15,
even if 15 + 5 = 20 > 9, and 15 + 9 = 24 > 5.
All must satisfy the condition

 */