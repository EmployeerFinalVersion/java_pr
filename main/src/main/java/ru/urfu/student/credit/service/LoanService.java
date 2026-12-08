package ru.urfu.student.credit.service;

import ru.urfu.student.credit.model.Loan;
import ru.urfu.student.credit.model.BankOffer;
import ru.urfu.student.credit.exception.LoanCalculationException;

import java.util.List;

public class LoanService {

    // Расчёт ежемесячного платежа
    public double calculateMonthlyPayment(Loan loan)
            throws LoanCalculationException {

        if (loan == null) {
            throw new LoanCalculationException("Невозможно рассчитать платёж: кредит не выбран.");
        }

        double payment = loan.calculateMonthlyPayment();

        if (!Double.isFinite(payment) || payment <= 0) {
            throw new LoanCalculationException("Не удалось выполнить расчёт ежемесячного платежа.");
        }

        return payment;
    }

    // Получение банковского предложения по индексу
    public BankOffer getOffer(List<BankOffer> offers, int index) {
        return offers.get(index);
    }

    // Проверка срока кредитования
    public int parseMonths(String value) {
        int months = Integer.parseInt(value);

        if (months < 1 || months > 600) {
            throw new NumberFormatException("Срок кредитования должен быть от 1 до 600 месяцев.");
        }

        return months;
    }
}
