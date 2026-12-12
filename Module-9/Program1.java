/*
 * Name: Jacob Richman
 * Course: CSD-402
 * Module 9 Assignment
 * Program 1 - ArrayList and Exception Handling
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Program1 {

    public static void main(String[] args) {

        // Create ArrayList with at least 10 Strings
        ArrayList<String> colors = new ArrayList<>();

        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Purple");
        colors.add("Orange");
        colors.add("Black");
        colors.add("White");
        colors.add("Pink");
        colors.add("Brown");

        // Display ArrayList using for-each loop
        System.out.println("Available Colors:");

        for (String color : colors) {
            System.out.println(color);
        }

        Scanner input = new Scanner(System.in);

        System.out.print("\nEnter an index number (0-9): ");

        try {

            String userInput = input.nextLine();

            // Demonstrates Autoboxing
            Integer index = Integer.valueOf(userInput);

            System.out.println("\nYou selected: " + colors.get(index));

        }
        catch (IndexOutOfBoundsException e) {

            System.out.println("Exception has been thrown: Out of Bounds");

        }
        catch (NumberFormatException e) {

            System.out.println("Exception has been thrown: Out of Bounds");

        }

        input.close();
    }
}