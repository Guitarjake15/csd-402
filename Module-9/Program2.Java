/*
 * Name: Jacob Richman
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

            FileWriter writer = new FileWriter(file, true);

            for (int i = 0; i < 10; i++) {

                int number = random.nextInt(100);

                writer.write(number + " ");
            }

            writer.write(System.lineSeparator());

            writer.close();

            Scanner reader = new Scanner(file);

            System.out.println("Contents of data.file:");

            while (reader.hasNextLine()) {

                System.out.println(reader.nextLine());
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Error processing file.");
        }
    }
}