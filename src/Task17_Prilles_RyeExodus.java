import java.util.Scanner;

public class Task17_Prilles_RyeExodus  {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner object for user input
        String choice; // User choice for continuation

        // Main loop: allows the user to run the system multiple times
        do {
            System.out.println("\nStudent Information Analytics System\n");

            // 1. Input: number of students (validated)
            int n = getNumberOfStudents(scanner);

            // Arrays to store student data
            String[] names = new String[n]; // Student names
            double[] prelim = new double[n]; // Prelim exam grades
            double[] midterm = new double[n]; // Midterm exam grades
            double[] finals = new double[n]; // Final exam grades
            double[] averages = new double[n]; // Computed average grades
            char[] letterGrades = new char[n]; // Assigned letter grades

            // 2. Input student data
            for (int i = 0; i < n; i++) {
                System.out.println("\nStudent #" + (i + 1));

                // Input student name
                System.out.print("Enter name: ");
                names[i] = scanner.nextLine();

                // Input and validate exam grades
                prelim[i] = getValidGrade(scanner, "Prelim");
                midterm[i] = getValidGrade(scanner, "Midterm");
                finals[i] = getValidGrade(scanner, "Final");

                // Compute average grade
                averages[i] = (prelim[i] + midterm[i] + finals[i]) / 3.0;

                // Assign letter grade based on average
                letterGrades[i] = assignLetterGrade(averages[i]);
            }

            // 3. Analysis: compute highest, lowest, class average, and grade distribution
            double highest = averages[0], lowest = averages[0], sum = 0;
            int highIndex = 0, lowIndex = 0; // Track student indices for highest/lowest
            int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0; // Grade counters

            for (int i = 0; i < n; i++) {
                sum += averages[i]; // Add to total sum for class average

                // Check for highest average
                if (averages[i] > highest) {
                    highest = averages[i];
                    highIndex = i;
                }

                // Check for lowest average
                if (averages[i] < lowest) {
                    lowest = averages[i];
                    lowIndex = i;
                }

                // Count grade distribution
                switch (letterGrades[i]) {
                    case 'A': countA++; break;
                    case 'B': countB++; break;
                    case 'C': countC++; break;
                    case 'D': countD++; break;
                    case 'F': countF++; break;
                }
            }

            // Compute class average
            double classAverage = sum / n;

            // 4. Output: display student summary and analysis results
            System.out.println("\n=====================================================================");
            System.out.println("STUDENT SUMMARY");
            System.out.println("=====================================================================");
            System.out.printf("%-20s %-8s %-8s %-8s %-10s %-10s\n",
                    "Name", "Prelim", "Midterm", "Final", "Average", "Letter");
            System.out.println("---------------------------------------------------------------------");

            // Print each student's data
            for (int i = 0; i < n; i++) {
                System.out.printf("%-20s %-8.2f %-8.2f %-8.2f %-10.2f %-10c\n",
                        names[i], prelim[i], midterm[i], finals[i], averages[i], letterGrades[i]);
            }

            // Print analysis results
            System.out.println("\n=====================================================================");
            System.out.println("ANALYSIS RESULTS");
            System.out.println("=====================================================================");
            System.out.printf("Highest Average: %s - %.2f\n", names[highIndex], highest);
            System.out.printf("Lowest Average : %s - %.2f\n", names[lowIndex], lowest);
            System.out.printf("Class Average  : %.2f\n", classAverage);

            // Print grade distribution
            System.out.println("\nGrade Distribution:");
            System.out.println("A: " + countA + " student(s)");
            System.out.println("B: " + countB + " student(s)");
            System.out.println("C: " + countC + " student(s)");
            System.out.println("D: " + countD + " student(s)");
            System.out.println("F: " + countF + " student(s)");

            // Continuation prompt
            System.out.print("\nDo you want to continue using the system [Y/N]? ");
            choice = scanner.nextLine();

        } while (choice.equalsIgnoreCase("Y")); // Repeat if user enters Y

        // Exit message
        System.out.println("System terminated.");
        scanner.close();
    }

    // Method 1: Get number of students with do–while validation
    // Ensures user enters a positive integer
    public static int getNumberOfStudents(Scanner scanner) {
        int n = 0;
        boolean valid = false;

        do {
            System.out.print("Enter number of students: ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                scanner.nextLine(); // consume newline
                if (n > 0) {
                    valid = true;
                } else {
                    System.out.println("N must be a positive integer.");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next(); // consume invalid input
            }
        } while (!valid);

        return n;
    }

    // Method 2: Get valid grade (0–100) with do–while validation
    // Ensures user enters a numeric grade within range
    public static double getValidGrade(Scanner scanner, String examType) {
        double grade = -1;
        boolean valid = false;

        do {
            System.out.print("Enter " + examType + " Grade (0-100): ");
            if (scanner.hasNextDouble()) {
                grade = scanner.nextDouble();
                scanner.nextLine(); // consume newline
                if (grade >= 0 && grade <= 100) {
                    valid = true;
                } else {
                    System.out.println("Grade must be between 0 and 100.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // consume invalid input
            }
        } while (!valid);

        return grade;
    }

    // Method 3: Assign letter grade based on average
    // Uses custom thresholds for A–F grading
    public static char assignLetterGrade(double avg) {
        if (avg >= 96) return 'A';
        else if (avg >= 90) return 'B';
        else if (avg >= 80) return 'C';
        else if (avg >= 70) return 'D';
        else return 'F';
    }
}

