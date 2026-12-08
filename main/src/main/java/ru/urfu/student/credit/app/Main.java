package ru.urfu.student.credit.app;

/*
import ru.urfu.student.credit.model.*;
import ru.urfu.student.credit.service.LoanService;
import ru.urfu.student.credit.exception.LoanCalculationException;
import ru.urfu.student.credit.exception.InvalidLoanException;
*/

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
//import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import ru.urfu.student.credit.model.BankOffer;
import ru.urfu.student.credit.service.OfferStorageService;

public class Main {
    public static void main() {
        OfferStorageService storage = new OfferStorageService( Path.of("data", "offers.json") );

        List<BankOffer> offers;

        // Загрузка данных
        try {
            offers = storage.loadOffers();
            System.out.println("Данные успешно загружены.");

        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return;
        }

        if (offers.isEmpty()) { // Если файл пустой
            offers = new ArrayList<>();
            offers.add(new BankOffer("Сбербанк", 500000, 12.5, 36));
            offers.add(new BankOffer("ВТБ", 700000, 11.9, 48));
            offers.add(new BankOffer("Альфа-Банк", 300000, 13.2, 24));
            offers.add(new BankOffer("Газпромбанк", 900000, 10.8, 60));
            try {
                storage.saveOffers(offers);
                System.out.println("Начальные данные сохранены.");
            } catch (IOException e) {
                System.out.println("Ошибка сохранения: " + e.getMessage());
                return;
            }
        }
        
        System.out.println("--- Банковские предложения ---");
        
        BankOffer newOffer = new BankOffer("Автокредит", 900000, 11.5, 60);

        if (!offers.contains(newOffer)) {
            offers.add(newOffer);
            try {
                storage.saveOffers(offers);
                System.out.println("Новое предложение сохранено.");
            } catch (IOException e) {
                System.out.println("Ошибка сохранения: " + e.getMessage());
                return;
            }
        }
        
        offers.sort(Comparator.comparingDouble(
                BankOffer::annualRate
        ));

        System.out.println("\nБанковские предложения:");

        for (BankOffer offer : offers) {
            System.out.println(offer);
        }

        System.out.println("\nВсего предложений: " + offers.size());
        /*
        LoanService service = new LoanService();
        List<BankOffer> offers = new ArrayList<>();

        BankOffer offer1 = new BankOffer("Потребительский кредит №1", 500000, 15, 36);
        BankOffer offer2 = new BankOffer("Потребительский кредит №2", 200000, 12, 24);
        BankOffer offer3 = new BankOffer("Ипотека №1", 3000000, 8, 240);
        BankOffer offer4 = new BankOffer("Ипотека №2", 2500000, 9, 180);

        offers.add(offer1);
        offers.add(offer2);
        offers.add(offer3);
        offers.add(offer4);
        

        Collections.sort(offers);

        for (BankOffer offer : offers) {
            System.out.printf(
                "%s | Сумма: %.2f руб. | Ставка: %.2f%% | Срок: %d мес.%n",
          offer.name(),offer.amount(), offer.annualRate(), offer.months()
            );
        }

        List<Loan> loans = new ArrayList<>();

        
        loans.add(new ConsumerLoan(offer1.amount(), offer1.annualRate(), offer1.months(), 10000));
        loans.add(new ConsumerLoan(offer2.amount(), offer2.annualRate(), offer2.months(), 5000));
        loans.add(new MortgageLoan(offer3.amount(), offer3.annualRate(), offer3.months(), 600000, MortgageProgram.STATE_SUPPORT));
        loans.add(new MortgageLoan(offer4.amount(), offer4.annualRate(), offer4.months(), 500000, MortgageProgram.STANDARD));

        System.out.println("\n--- Информация о кредитах ---");
        for (Loan loan : loans) {
            System.out.println("\n" + loan);
            try {
                double payment = service.calculateMonthlyPayment(loan);
                System.out.printf("Ежемесячный платёж: %.2f руб.%n", payment);
                System.out.printf("Переплата: %.2f руб.%n", loan.calculateOverpayment());
            } catch (LoanCalculationException e) {
                System.out.println("Ошибка расчёта: " + e.getMessage());
            }
        }

        Collections.sort(loans);
        System.out.println("\n--- Сортировка по переплате ---");

        for (Loan loan : loans) {
            System.out.printf("%s | Переплата: %.2f руб.%n", loan.getClass().getSimpleName(), loan.calculateOverpayment());
        }

        System.out.println("\n--- Стандартные исключения ---");
        try {
            service.parseMonths("abc");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода срока: необходимо ввести целое число");
        }

        try {
            service.getOffer(offers, 10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Ошибка выбора предложения: предложение с таким номером отсутствует");
        }

        System.out.println("\n--- Проверяемое исключение ---");
        try {
            service.calculateMonthlyPayment(null);
        } catch (LoanCalculationException e) {
            System.out.println("Ошибка расчёта кредита: " + e.getMessage());
        }

        System.out.println("\n--- Непроверяемое исключение ---");
        try {
            ConsumerLoan invalidLoan = new ConsumerLoan(
                -100000, // Попытка создать кредит с отрицательной суммой
                15, 36, 5000);
            loans.add(invalidLoan);
        } catch (InvalidLoanException e) {
            System.out.println("Ошибка создания кредита: " + e.getMessage());
        }
        */
    }
}
