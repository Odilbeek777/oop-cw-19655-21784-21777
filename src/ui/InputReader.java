package ui;

import java.util.Scanner;

public class InputReader {
    private Scanner scanner;

    public InputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                System.out.println();
                System.out.println("No more input. The program will close.");
                System.exit(0);
            }
            String line = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(line);
                if (number < min || number > max) {
                    System.out.println("Error: please enter a number from " + min + " to " + max + ".");
                } else {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a number, not text.");
            }
        }
    }

    public String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                System.out.println();
                System.out.println("No more input. The program will close.");
                System.exit(0);
            }
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Error: this field cannot be empty.");
            } else {
                return line;
            }
        }
    }

    public double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                System.out.println();
                System.out.println("No more input. The program will close.");
                System.exit(0);
            }
            String line = scanner.nextLine().trim();
            try {
                double number = Double.parseDouble(line);
                if (number <= 0) {
                    System.out.println("Error: the number must be positive.");
                } else {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a number, not text.");
            }
        }
    }

    public String readDigits(String prompt, int length) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                System.out.println();
                System.out.println("No more input. The program will close.");
                System.exit(0);
            }
            String line = scanner.nextLine().trim().replace(" ", "");
            if (line.length() != length || !line.matches("[0-9]+")) {
                System.out.println("Error: please enter exactly " + length + " digits.");
            } else {
                return line;
            }
        }
    }
}
