import java.util.ArrayList;
import java.util.Scanner;

public class Program1 {

    public static void main(String[] args) {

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

        System.out.println("Contents of ArrayList:");

        // For-each loop
        for (String color : colors) {
            System.out.println(color);
        }

        Scanner input = new Scanner(System.in);

        System.out.print("\nEnter an index number (0-9): ");

        // Autoboxing
        Integer userChoice = input.nextInt();

        try {
            String selectedColor = colors.get(userChoice);

            System.out.println("Element selected: " + selectedColor);

        } catch (IndexOutOfBoundsException e) {

            System.out.println("Exception thrown: Out of Bounds");
        }

        input.close();
    }
}