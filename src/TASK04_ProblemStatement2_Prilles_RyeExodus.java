import java.util.Scanner;

public class TASK04_ProblemStatement2_Prilles_RyeExodus {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in); // Create Scanner object for input

        // --- INPUT SECTION ---
        System.out.println("=== Total Average Calculator ==="); // Display program title

        // Get student name
        System.out.print("Please enter your name: ");
        String studentName = scanner.nextLine();

        // Get grades for each subject
        System.out.println("Please enter your grades for each subject:");

        System.out.print("Math: ");
        double math = scanner.nextDouble();

        System.out.print("Science: ");
        double science = scanner.nextDouble();

        System.out.print("English: ");
        double english = scanner.nextDouble();

        System.out.print("Computer Programming: ");
        double programming = scanner.nextDouble();

        System.out.print("Information and Communication Technologies: ");
        double ict = scanner.nextDouble();

        // --- PROCESSING SECTION ---
        // Compute total average
        double totalAverage = (math + science + english + programming + ict) / 5;

        // Prepare variables for letter grade and rating
        String letterGrade;
        String rating;

        // Determine letter grade and rating using grading system
        if (totalAverage >= 90) {
            letterGrade = "A";
            rating = "Excellent!";
        } else if (totalAverage >= 80) {
            letterGrade = "B";
            rating = "Very Good!";
        } else if (totalAverage >= 70) {
            letterGrade = "C";
            rating = "Improvement needed";
        } else if (totalAverage >= 60) {
            letterGrade = "D";
            rating = "Close fail";
        } else {
            letterGrade = "F";
            rating = "Fail";
        }

        // --- OUTPUT SECTION ---
        // Display student's name and results
        System.out.println("\nHello Mr./Ms. " + studentName);
        System.out.println("Your Total Average is: " + totalAverage);
        System.out.println("You got a " + letterGrade);
        System.out.println("Rating: " + rating);

        // Close Scanner
        scanner.close();
    }
}
