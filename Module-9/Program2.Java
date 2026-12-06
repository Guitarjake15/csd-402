/*
 * Name: Jake
 * Course: CSD-402
 * Module: 9
 * Assignment: File Handling
 */

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class Program2 {

    public static void main(String[] args) {

        File file = new File("data.file");
        Random random = new Random();

        try {

            // Create file if it doesn't exist
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists. Appending data.");
            }

            // Append 10 random numbers
            FileWriter writer = new FileWriter(file, true);

            for (int i = 0; i < 10; i++) {
                writer.write(random.nextInt(100) + " ");
            }

            writer.write(System.lineSeparator());

            writer.close();

            // Reopen and read file
            System.out.println("\nContents of data.file:");

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}