import java.util.Scanner;

public class  TASK04_ProblemStatement1_Prilles_RyeExodus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Declare the variable
        double num1, num2, num3, num4, num5, sum, average;

        System.out.println("=== Average Calculator ==="); // Display program title

        // Get each number individually
        System.out.print("Enter number 1: ");
        num1 = scanner.nextDouble();

        System.out.print("Enter number 2: ");
        num2 = scanner.nextDouble();

        System.out.print("Enter number 3: ");
        num3 = scanner.nextDouble();

        System.out.print("Enter number 4: ");
        num4 = scanner.nextDouble();

        System.out.print("Enter number 5: ");
        num5 = scanner.nextDouble();

        // Compute the sum and average
        sum = num1 + num2 + num3 + num4 + num5;
        average = sum / 5;

        // Display the result
        System.out.println("The average is: " + average);

        //Close the scanner
        scanner.close();
    }
}

