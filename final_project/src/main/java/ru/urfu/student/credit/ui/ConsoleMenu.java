package ru.urfu.student.credit.ui;

import ru.urfu.student.credit.model.BankOffer;
import ru.urfu.student.credit.model.ConsumerLoan;
import ru.urfu.student.credit.model.Loan;
import ru.urfu.student.credit.model.MortgageLoan;
import ru.urfu.student.credit.model.MortgageProgram;
import ru.urfu.student.credit.service.LoanComparisonService;
import ru.urfu.student.credit.service.LoanService;
import ru.urfu.student.credit.service.OfferService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private final ConsoleInput input;
    private final LoanService loanService;
    private final OfferService offerService;
    private final LoanComparisonService comparisonService;

    private final List<Loan> loans = new ArrayList<>();

    public ConsoleMenu(Scanner scanner, LoanService loanService, OfferService offerService, LoanComparisonService comparisonService) {
        this.input = new ConsoleInput(scanner);
        this.loanService = loanService;
        this.offerService = offerService;
        this.comparisonService = comparisonService;
    }

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();

            int choice = input.readInt("Выберите действие: ", 0, 5);

            try {
                switch (choice) {
                    case 1 -> showOffers();
                    case 2 -> addOffer();
                    case 3 -> createConsumerLoan();
                    case 4 -> createMortgageLoan();
                    case 5 -> showSortedLoans();
                    case 0 -> running = false;
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Кредитный калькулятор ---");
        System.out.println("1. Показать банковские предложения");
        System.out.println("2. Добавить банковское предложение");
        System.out.println("3. Рассчитать потребительский кредит");
        System.out.println("4. Рассчитать ипотеку");
        System.out.println("5. Показать кредиты по размеру переплаты");
        System.out.println("0. Выход");
    }

    private void showOffers() {
        List<BankOffer> offers = offerService.getOffers();

        if (offers.isEmpty()) {
            System.out.println("Банковских предложений пока нет.");
            return;
        }

        for (BankOffer offer : offers) {
            System.out.println(offer);
        }
    }

    private void addOffer() throws IOException {
        String name = input.readText("Название банка: ");
        double amount = input.readDouble("Сумма кредита: ", 1, 1_000_000_000);
        double rate = input.readDouble("Годовая ставка: ", 0.01, 1000);
        int months = input.readInt("Срок в месяцах: ", 1, 600);

        BankOffer offer = new BankOffer(name, amount, rate, months);
        offerService.addOffer(offer);

        System.out.println("Предложение добавлено и сохранено.");
    }

    private void createConsumerLoan() {
        double amount = input.readDouble("Сумма кредита: ", 1, 1_000_000_000);
        double rate = input.readDouble("Годовая ставка: ", 0.01, 1000);
        int months = input.readInt("Срок в месяцах: ", 1, 600);
        double fee = input.readDouble("Комиссия: ", 0, amount * 0.5);

        Loan loan = new ConsumerLoan(amount, rate, months, fee);
        loans.add(loan);

        printLoanResult(loan);
    }

    private void createMortgageLoan() {
        double amount = input.readDouble("Стоимость недвижимости: ", 1, 1_000_000_000);
        double rate = input.readDouble("Годовая ставка: ", 0.01, 1000);
        int months = input.readInt("Срок в месяцах: ", 1, 600);
        double downPayment = input.readDouble("Первоначальный взнос: ", 0, amount - 0.01);

        System.out.println("1. Стандартная ипотека");
        System.out.println("2. Ипотека с господдержкой");

        int programChoice = input.readInt("Выберите программу: ", 1, 2);

        MortgageProgram program = programChoice == 1 ? MortgageProgram.STANDARD : MortgageProgram.STATE_SUPPORT;

        Loan loan = new MortgageLoan(amount, rate, months, downPayment, program);

        loans.add(loan);
        printLoanResult(loan);
    }

    private void printLoanResult(Loan loan) {
        try {
            double payment = loanService.calculateMonthlyPayment(loan);

            System.out.println("\nРезультат расчёта:");
            System.out.println(loan);
            System.out.printf("Ежемесячный платёж: %.2f%n", payment);
            System.out.printf("Переплата: %.2f%n", loan.calculateOverpayment());
        } catch (Exception e) {
            System.out.println("Не удалось рассчитать кредит: " + e.getMessage());
        }
    }

    private void showSortedLoans() {
        if (loans.isEmpty()) {
            System.out.println("Сначала рассчитайте хотя бы один кредит.");
            return;
        }

        List<Loan> sorted = comparisonService.sortByOverpayment(loans);

        System.out.println("\nКредиты по возрастанию переплаты:");

        for (Loan loan : sorted) {
            System.out.printf("%s — переплата: %.2f%n", loan.getClass().getSimpleName(), loan.calculateOverpayment());
        }
    }
}
