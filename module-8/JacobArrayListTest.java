/**
 * Title: Module 8 ArrayList Assignment
 * Author: Jacob Richman
 * Course: CSD-402
 * Description:
 * This program accepts integers from the user,
 * stores them in an ArrayList, and returns the
 * largest value entered. If the ArrayList is
 * empty, the max method returns 0.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class JacobArrayListTest {

    // Method that returns the largest value in the ArrayList
    public static Integer max(ArrayList<Integer> list) {

        // Return 0 if the list is empty
        if (list.isEmpty()) {
            return 0;
        }

        // Assume the first value is the largest
        Integer largest = list.get(0);

        // Compare each value to find the largest
        for (Integer number : list) {
            if (number > largest) {
                largest = number;
            }
        }

        return largest;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers. Enter 0 to stop.");

        int value;

        // Collect user input and store in ArrayList
        do {
            System.out.print("Enter an integer: ");
            value = input.nextInt();
            numbers.add(value);

        } while (value != 0);

        // Display entered values
        System.out.println("\nArrayList Contents:");
        System.out.println(numbers);

        // Call max method
        Integer largestValue = max(numbers);

        // Display largest value
        System.out.println("\nLargest value in the ArrayList: " + largestValue);

        // Additional test for empty ArrayList
        ArrayList<Integer> testList = new ArrayList<>();

        System.out.println("\nTesting Empty ArrayList:");
        System.out.println("Largest value: " + max(testList));

        input.close();
    }
}