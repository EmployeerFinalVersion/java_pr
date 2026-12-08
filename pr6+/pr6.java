package com.mycompany.main;

/*
Продолжаем работу над проектом из предыдущих практических.

Доработайте проект:

Изучите вашу предметную область, найдите значения с конечным набором допустимых вариантов. Реализуйте его в качестве перечисления (enum). Обновите проект, используя новый тип перечисления. Это может быть тип события, вид действия, категории и пр.
Используйте enum в switch-инструкции или выражении минимум в одном осмысленном сценарии проекта.

Расширьте enum дополнительным полем.
Изучите вашу предметную область, найдите сущность, свойства которой не меняются в течение работы программы, либо их модификация редка, что такое изменение можно смоделировать созданием новой сущности. Реализуйте ее как запись (record).
Проверьте возможности наследования и реализации интерфейсов в записях. Реализуйте для записи интерфейс, чтобы можно было применить встроенную сортировку, либо иной интерфейс.
Для демонстрации работы используйте запись и перечисление в рабочих сценариях проекта, а не просто в main.
*/
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class pr6 {
    public static void main() {

        List<BankOffer> offers = new ArrayList<>();

        offers.add(new BankOffer("Потребительский кредит №1", 500000, 15, 36));
        offers.add(new BankOffer("Потребительский кредит №2",200000, 12, 24));
        offers.add(new BankOffer("Ипотека №1",3000000, 8, 240));
        offers.add(new BankOffer("Ипотека №2",2500000, 9, 180));

        Collections.sort(offers);

        System.out.println("--- Банковские предложения ---");
        for (BankOffer offer : offers) {
            System.out.printf("%s | Сумма: %.2f руб. | Ставка: %.2f%% | Срок: %d мес.%n",
                       offer.name(),  offer.amount(), offer.annualRate(), offer.months());
        }

        List<Loan> loans = new ArrayList<>();

        BankOffer offer1 = offers.get(3);
        BankOffer offer2 = offers.get(2);
        BankOffer offer3 = offers.get(0);
        BankOffer offer4 = offers.get(1);

        loans.add(new ConsumerLoan(offer1.amount(), offer1.annualRate(), offer1.months(), 10000));
        loans.add(new ConsumerLoan(offer2.amount(), offer2.annualRate(), offer2.months(), 5000));
        loans.add(new MortgageLoan(offer3.amount(), offer3.annualRate(), offer3.months(), 600000, MortgageProgram.STATE_SUPPORT));
        loans.add(new MortgageLoan(offer4.amount(), offer4.annualRate(), offer4.months(), 500000, MortgageProgram.STANDARD));
        
        System.out.println("\n--- Информация о кредитах ---");
        for (Loan loan : loans) {
            System.out.println("\n" + loan);
            System.out.printf("Ежемесячный платеж: %.2f руб.%n", loan.calculateMonthlyPayment());
            System.out.printf("Общая переплата: %.2f руб.%n",loan.calculateOverpayment());
        }

        System.out.println("\n--- Ипотечные программы ---");
        for (MortgageProgram program : MortgageProgram.values()) {
            System.out.printf("%s | Скидка: %.2f%%%n", program.getDescription(), program.getRateDiscount());
        }

        Collections.sort(loans);
        System.out.println("\n--- Сортировка поп переплате ---");
        for (Loan loan : loans) {
            System.out.printf("%s | Переплата: %.2f руб.%n",loan.getClass().getSimpleName(),loan.calculateOverpayment());
        }
    }
}
