package com.mycompany.main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 Продолжаем работу над собственным проектом из предыдущих практических работ:

Создать иерархию минимум из абстрактного базового класса и двух конкретных наследников либо создать собственный интерфейс и реализовать его минимум в двух классах.
Обработать объекты через общий тип: ссылку абстрактного класса или интерфейса, массив либо список общего типа.
Выбрать и реализовать один интерфейс: Comparable<T> — чтобы сортировать объекты стандартными средствами Java по осмысленному критерию, или Iterable<T> — чтобы собственную коллекцию объектов можно было обходить через for-each.
Показать запуск программы и объяснить, за что отвечают абстрактный класс или выбранный интерфейс в этой модели.
 */
public class pr5 {
    public static void main() {
        List<Loan> loans = new ArrayList<>();

        loans.add(new ConsumerLoan(500000, 15, 36, 10000));
        loans.add(new ConsumerLoan(200000, 12, 24, 5000));

        loans.add(new MortgageLoan(3000000, 8, 240, 600000, true));
        loans.add(new MortgageLoan(2500000, 9, 180, 500000, false));

        System.out.println("--- Список кредитов ---");
        for (Loan loan : loans) {
            System.out.println("\n" + loan);
            System.out.printf("Ежемесячный платёж: %.2f руб.%n", loan.calculateMonthlyPayment());
            System.out.printf("Общая переплата: %.2f руб.%n", loan.calculateOverpayment());
        }

        System.out.println("\n--- Господдержка ---");
        MortgageLoan mortgageWithSupport = new MortgageLoan(3000000, 8, 240, 600000, true);
        MortgageLoan mortgageWithoutSupport = new MortgageLoan(3000000, 8, 240, 600000, false);

        System.out.printf("Платёж с господдержкой: %.2f руб.%n", mortgageWithSupport.calculateMonthlyPayment());
        System.out.printf("Платёж без господдержки: %.2f руб.%n", mortgageWithoutSupport.calculateMonthlyPayment());

        System.out.println("\n---= Сортировка по перплате ---");
        Collections.sort(loans);

        for (Loan loan : loans) {
            System.out.printf("%s | Переплата: %.2f руб.%n", loan.getClass().getSimpleName(), loan.calculateOverpayment());
        }
    }
}
