/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

import java.util.Scanner;

/**
 Доработать программу из лабораторной работы №2:
 * применить массивы для хранения параметров вычисления и передачи данных между статическими методами;
 * выделить методы ввода, вычисления, вывода и проверки;
 * сохранить меню и обработку ошибок.
 */
public class pr3_5 {

    private static final String EXIT_COMMAND = "exit";

    // индексы для массива входных параметров
    private static final int IDX_AMOUNT = 0;
    private static final int IDX_RATE = 1;
    private static final int IDX_MONTHS = 2;
    private static final int INPUT_PARAMS_COUNT = 3;

    // индексы для массива результатов вычислений
    private static final int IDX_MONTHLY_PAYMENT = 0;
    private static final int IDX_TOTAL_PAYMENT = 1;
    private static final int IDX_OVERPAYMENT = 2;
    private static final int RESULTS_COUNT = 3;

    public static void main() {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("=== Добро пожаловать в Кредитный калькулятор ===");

        while (isRunning) {
            printMenu();
            System.out.print("Выберите пункт меню: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> performCalculationFlow(scanner);
                case "2" -> printProgramInfo();
                case "3" -> printDeveloperInfo();
                case "4" -> {
                    System.out.println("Завершение работы программы. До свидания!");
                    isRunning = false;
                }
                default -> System.out.println("Ошибка: неверный пункт меню. Пожалуйста, выберите 1, 2, 3 или 4.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n------------------ ГЛАВНОЕ МЕНЮ ------------------");
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.println("--------------------------------------------------");
    }

    private static void printProgramInfo() {
        System.out.println("\n--- Информация о программе ---");
        System.out.println("Программа предназначена для расчёта аннуитетного платежа по кредиту.");
        System.out.println("Используемая формула: P = S * (i * (1 + i)^n) / ((1 + i)^n - 1),");
        System.out.println("где S — сумма кредита, i — месячная ставка, n — срок в месяцах.");
    }

    private static void printDeveloperInfo() {
        System.out.println("\n--- Информация о разработчике ---");
        System.out.println("Разработчик: Ходченко А.А.");
    }


    private static void performCalculationFlow(Scanner scanner) {
        System.out.println("\n--- Расчёт кредита (для возврата в меню введите '" + EXIT_COMMAND + "') ---");

        double[] inputParams = inputLoanParameters(scanner);
        if (inputParams == null) {
            System.out.println("Расчёт отменён пользователем.");
            return;
        }

        double[] results = calculateLoanMetrics(inputParams);

        printCalculationResults(results);
    }


    /**
     * Запрашивает у пользователя параметры кредита и сохраняет их в массив
     */
    private static double[] inputLoanParameters(Scanner scanner) {
        double[] params = new double[INPUT_PARAMS_COUNT];

        Double amount = readValidNumber(scanner, "Введите сумму кредита (в рублях): ", 1.0, 1_000_000_000.0, false);
        if (amount == null) return null;
        params[IDX_AMOUNT] = amount;

        Double rate = readValidNumber(scanner, "Введите годовую процентную ставку (в %): ", 0.01, 1000.0, false);
        if (rate == null) return null;
        params[IDX_RATE] = rate;

        Double months = readValidNumber(scanner, "Введите срок кредита (в месяцах): ", 1, 600, true);
        if (months == null) return null;
        params[IDX_MONTHS] = months;

        return params;
    }

    /**
     * Универсальный метод чтения числа с консоли с обработкой исключений
     */
    private static Double readValidNumber(Scanner scanner, String prompt, double min, double max, boolean isInteger) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().replace(',', '.');

            if (input.equalsIgnoreCase(EXIT_COMMAND)) {
                return null;
            }

            try {
                double value = isInteger ? Integer.parseInt(input) : Double.parseDouble(input);

                if (isValidValue(value, min, max)) {
                    return value;
                }

                if (isInteger) {
                    System.out.printf("Ошибка: значение должно быть целым числом от %.0f до %.0f. Попробуйте снова или введите '%s'.%n", min, max, EXIT_COMMAND);
                } else {
                    System.out.printf("Ошибка: значение должно быть в диапазоне от %.2f до %.2f. Попробуйте снова или введите '%s'.%n", min, max, EXIT_COMMAND);
                }
            } catch (NumberFormatException e) {
                String typeMsg = isInteger ? "целое число" : "число";
                System.out.printf("Ошибка: введено не %s. Попробуйте снова или введите '%s'.%n", typeMsg, EXIT_COMMAND);
            }
        }
    }

    private static boolean isValidValue(double value, double min, double max) {
        return value >= min && value <= max;
    }


    /**
     * Выполняет расчёт показателей кредита на основе массива входных параметров
     */ 
    private static double[] calculateLoanMetrics(double[] params) {
        double loanAmount = params[IDX_AMOUNT];
        double annualRate = params[IDX_RATE];
        int months = (int) params[IDX_MONTHS];

        double monthlyRate = (annualRate / 100.0) / 12.0;
        double factor = Math.pow(1 + monthlyRate, months);
        double monthlyPayment = loanAmount * (monthlyRate * factor) / (factor - 1);

        double totalPayment = monthlyPayment * months;
        double overpayment = totalPayment - loanAmount;

        double[] results = new double[RESULTS_COUNT];
        results[IDX_MONTHLY_PAYMENT] = monthlyPayment;
        results[IDX_TOTAL_PAYMENT] = totalPayment;
        results[IDX_OVERPAYMENT] = overpayment;

        return results;
    }

    
    private static void printCalculationResults(double[] results) {
        System.out.println("--------------------------------------------------");
        System.out.println("Результаты расчёта:");
        System.out.printf("Ежемесячный платёж: %.2f руб.%n", results[IDX_MONTHLY_PAYMENT]);
        System.out.printf("Общая сумма выплат: %.2f руб.%n", results[IDX_TOTAL_PAYMENT]);
        System.out.printf("Итоговая переплата: %.2f руб.%n", results[IDX_OVERPAYMENT]);
        System.out.println("--------------------------------------------------");
    }
}
