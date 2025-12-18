/**
 * Name: Prilles, Rye Exodus
 * Subject and Code: Fundamentals of Programming || 3134
 */

public class Task12_02_Prilles_RyeExodus {
    public static void main(String [] args){


        System.out.print("Multiplication Table using WHILE LOOP: \n");//Descriptor/Title
        System.out.println(); //Just for spacing

        int a = 1; // outer loop counter (rows)
        while(a <= 10){ // loop through rows 1 to 10
            

            int b = 1; // reset inner loop counter (columns) for each row
            while(b <= 10){ // loop through columns 1 to 10
                System.out.print((a * b) + "\t"); // print product with tab spacing
                b++; // move to next column
            }

            System.out.println(); // move to next line after finishing one row
            a++; // move to next row
        }

        System.out.print("\nMultiplication Table using DO WHILE LOOP: \n"); //Descriptor/Title
        System.out.println(); //Just for spacing

        int c = 1; // outer loop counter (rows)
        do{

            int d = 1; // reset inner loop counter (columns) for each row
            do{
                System.out.print((c * d) + "\t");// print product with tab spacing
                d++; // move to next column

            }while(d <= 10); // condition checked after executing body

            System.out.println(); // move to next line after finishing one row
            c++; // move to next row

        }while(c <= 10); // condition checked after executing body


    }

}

/*
Problem Statement 2: Create a Java program that displays the multiplication table from 1 to
10 using both a while loop and a do-while loop.
 */



