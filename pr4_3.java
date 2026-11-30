/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
Возьмите собственную программу из предыдущих практических работ и выполните пункты:

Подготовьте описание предметной области.
Выделите сущности в отдельные классы и сделайте поля private.
Добавьте конструкторы и проверки параметров.
Создайте базовый класс и минимум два производных класса с собственными параметрами.
Переопределите общий метод.
Переопределите toString(), equals() и согласованный hashCode().
Создайте переменную родительского типа, массив родительского типа и разместите в массиве объекты наследников.
Обработайте массив одним циклом с вызовом переопределённого полиморфного метода.
Подготовьте примеры запуска, демонстрацию массива, toString(), equals() и hashCode(), а также краткое объяснение инкапсуляции, наследования, переопределения и полиморфизма.
Рекомендация: для ускорения работы используйте средства среды разработки для генерации геттеров, сеттеров и переопределения методов.
* 
* 

Предметная область: Банковское кредитование физических лиц.
Программа моделирует различные виды кредитных продуктов банка.
* У любого кредита есть общие характеристики: сумма займа, годовая процентная ставка и срок погашения в месяцах.
* Однако в зависимости от типа кредитного продукта расчёт ежемесячного платежа и итоговой стоимости меняется:
* * Потребительский кредит (аннуитетный): платежи равные на протяжении всего срока, дополнительно может взиматься разовая комиссия за выдачу или страховку.
* * Ипотечный кредит: расчёт ведётся с учётом первоначального взноса (который уменьшает тело кредита) и возможной государственной субсидии (снижающей процентную ставку).
*/

import java.util.Scanner;

public class pr4_3 {
    private static final String EXIT_COMMAND = "exit";

    public static final void main() {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("=== Кредитный калькулятор (ООП версия) ===");

        while (isRunning) {
            printMenu();
            System.out.print("Выберите пункт меню: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> handleInteractiveCalculation(scanner);
                case "2" -> demonstratePolymorphismAndMethods();
                case "3" -> System.out.println("\nПрограмма моделирует расчёт потребительских и ипотечных кредитов с применением ООП.");
                case "4" -> {
                    System.out.println("Завершение работы. До свидания!");
                    isRunning = false;
                }
                default -> System.out.println("Ошибка: выберите пункт от 1 до 4.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n------------------ ГЛАВНОЕ МЕНЮ ------------------");
        System.out.println("1. Рассчитать кредит вручную");
        System.out.println("2. Демонстрация ООП (массив, полиморфизм, equals/hashCode)");
        System.out.println("3. О программе");
        System.out.println("4. Выход");
        System.out.println("--------------------------------------------------");
    }

    private static void handleInteractiveCalculation(Scanner scanner) {
        System.out.println("\nВыберите тип кредита: 1 - Потребительский, 2 - Ипотека (или '" + EXIT_COMMAND + "')");
        String type = scanner.nextLine().trim();
        if (type.equalsIgnoreCase(EXIT_COMMAND)) return;

        try {
            Double amount = readDouble(scanner, "Введите сумму (руб.): ");
            if (amount == null) return;
            Double rate = readDouble(scanner, "Введите годовую ставку (%): ");
            if (rate == null) return;
            Double months = readDouble(scanner, "Введите срок (мес.): ");
            if (months == null) return;

            Loan loan;

            switch (type) {
                case "1" -> {
                    Double fee = readDouble(scanner, "Введите комиссию (руб.): ");
                    if (fee == null) return;
                    loan = new ConsumerLoan(amount, rate, months.intValue(), fee);
                }
                case "2" -> {
                    Double downPayment = readDouble(scanner, "Введите первоначальный взнос (руб.): ");
                    if (downPayment == null) return;
                    System.out.print("Есть господдержка? (да/нет): ");
                    boolean support = scanner.nextLine().trim().equalsIgnoreCase("да");
                    loan = new MortgageLoan(amount, rate, months.intValue(), downPayment, support);
                }
                default -> {
                    System.out.println("Неизвестный тип кредита.");
                    return;
                }
            }

            System.out.println("\nСоздан объект: " + loan);
            System.out.printf("Ежемесячный платёж: %.2f руб.%n", loan.calculateMonthlyPayment());
            System.out.printf("Переплата: %.2f руб.%n", loan.calculateOverpayment());

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка валидации данных: " + e.getMessage());
        }
    }

    private static void demonstratePolymorphismAndMethods() {
        System.out.println("\n=== ДЕМОНСТРАЦИЯ ООП ===");

        // создание массива родительского типа и заполнение объектами наследников
        Loan[] portfolio = new Loan[3];
        portfolio[0] = new ConsumerLoan(300_000, 18.5, 24, 5_000);
        portfolio[1] = new MortgageLoan(6_000_000, 14.0, 240, 1_200_000, true);
        portfolio[2] = new ConsumerLoan(100_000, 21.0, 12, 0);

        // обработка массива одним циклом (полиморфизм)
        System.out.println("\n--- Расчёт кредитного портфеля ---");
        for (Loan item : portfolio) {
            System.out.println(item.toString());
            System.out.printf(" -> Ежемесячный платёж: %.2f руб. | Переплата: %.2f руб.%n",
                    item.calculateMonthlyPayment(), item.calculateOverpayment());
        }

        // демонстрация equals() и hashCode()
        System.out.println("\n--- Проверка equals() и hashCode() ---");
        Loan loanA = new ConsumerLoan(300_000, 18.5, 24, 5_000);
        Loan loanB = new ConsumerLoan(300_000, 18.5, 24, 5_000);
        Loan loanC = new ConsumerLoan(300_000, 18.5, 24, 9_000);

        System.out.println("loanA.equals(loanB) [одинаковые]: " + loanA.equals(loanB));
        System.out.println("hashCode A: " + loanA.hashCode() + " | hashCode B: " + loanB.hashCode());
        System.out.println("loanA.equals(loanC) [разная комиссия]: " + loanA.equals(loanC));
        System.out.println("hashCode A: " + loanA.hashCode() + " | hashCode C: " + loanC.hashCode());
    }

    private static Double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().replace(',', '.');
            if (input.equalsIgnoreCase(EXIT_COMMAND)) return null;
            try {
                return Double.valueOf(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное число или '" + EXIT_COMMAND + "'.");
            }
        }
    }
}
