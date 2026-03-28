package org.example;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter TIME_FORMATTER =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Console Time Application");
        System.out.println("Press 1 to show the current time.");
        System.out.println("Press Q to quit.");

        while (true) {
            System.out.print("Enter your choice: ");
            String input = scanner.nextLine().trim();

            if ("1".equals(input)) {
                System.out.println("Current time: " + LocalTime.now().format(TIME_FORMATTER));
            } else if ("Q".equalsIgnoreCase(input)) {
                System.out.println("Program finished.");
                break;
            } else {
                System.out.println("Invalid choice. Press 1 to show time or Q to quit.");
            }
        }

        scanner.close();
    }
}