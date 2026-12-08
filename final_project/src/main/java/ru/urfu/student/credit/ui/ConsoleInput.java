package ru.urfu.student.credit.ui;

import java.util.Scanner;

public class ConsoleInput {
    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(scanner.nextLine());

                if (value < min || value > max) {
                    System.out.println("Введите число от " + min + " до " + max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: необходимо ввести целое число");
            }
        }
    }

    public double readDouble(String message, double min, double max) {
        while (true) {
            System.out.print(message);

            try {
                double value = Double.parseDouble(scanner.nextLine().replace(',', '.'));
                if (!Double.isFinite(value)
                        || value < min || value > max) {
                    System.out.println("Введите число от " + min + " до " + max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: необходимо ввести число");
            }
        }
    }

    public String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Строка не должна быть пустой");
        }
    }
}
