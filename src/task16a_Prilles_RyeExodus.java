/**
 * Name: Prilles, Rye Exodus
 * Subject and Code: Fundamentals of Programming || 3134
 */

public class task16a_Prilles_RyeExodus {
    public static void main (String [] args){

        // Declare and initialize the array
        int[] numbers = {1, 5, 2, 5, 3, 5, 4};

        // Variable to count how many times 5 appears
        int occurrence = 0;

        // Loop through the entire array
        for(int i = 0; i < numbers.length; i++){
            // Check if the current element equals 5
            if(numbers[i] == 5){
                occurrence++; // Increment the counter
            }
        }

        // Print the total number of times 5 appears
        System.out.println("Number 5 occurs " + occurrence + " times.");
    }
}

/*
PRACTICE PROBLEM A: Count Occurrences

• In the array {1, 5, 2, 5, 3, 5, 4}, count how many
times the number 5 appears and print the
count.
 */
