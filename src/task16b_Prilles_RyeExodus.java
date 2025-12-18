/**
 * Name: Prilles, Rye Exodus
 * Subject and Code: Fundamentals of Programming || 3134
 */

public class task16b_Prilles_RyeExodus {
    public static void main(String [] args){

        // Declare and initialize the array
        int [] numberElements = {10, 20, 30, 40, 50};

        // Loop backward through the array
        // Start at the last index (length - 1) and decrement until 0
        for(int i = numberElements.length - 1; i >= 0; i--){
            System.out.print(numberElements[i] + " ");
        }
    }
}

/*
PRACTICE PROBLEM: Reverse Array

• Print the elements of the array {10, 20, 30, 40, 50}
in reverse order.
 */
