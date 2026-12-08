package ru.urfu.student.credit.model;

import ru.urfu.student.credit.exception.InvalidLoanException;
import java.util.Objects;

public abstract class Loan implements Comparable<Loan> {
    private double amount;
    private double annualRate;
    private int months;

    public Loan(double amount, double annualRate, int months) {
        setAmount(amount);
        setAnnualRate(annualRate);
        setMonths(months);
    }

    public double getAmount() {
        return amount;
    }

    public final void setAmount(double amount) {
        if (!Double.isFinite(amount) || amount < 1.0 || amount > 1_000_000_000.0) {
            throw new InvalidLoanException("Сумма кредита должна быть от 1 до 1 000 000 000 руб.");
        }
        this.amount = amount;
    }

    public double getAnnualRate() {
        return annualRate;
    }

    public final void setAnnualRate(double annualRate) {
        if (!Double.isFinite(annualRate) || annualRate < 0.01 || annualRate > 1000.0) {
            throw new InvalidLoanException("Ставка должна быть от 0.01% до 1000%.");
        }
        this.annualRate = annualRate;
    }

    public int getMonths() {
        return months;
    }

    public final void setMonths(int months) {
        if (months < 1 || months > 600) {
            throw new InvalidLoanException("Срок должен быть от 1 до 600 месяцев.");
        }
        this.months = months;
    }

    public abstract double calculateMonthlyPayment();

    public double calculateOverpayment() {
        return calculateMonthlyPayment() * months - amount;
    }

    @Override
    public int compareTo(Loan other) {
        return Double.compare(calculateOverpayment(),other.calculateOverpayment());
    }

    @Override
    public String toString() {
        return String.format("Сумма: %.2f руб., Ставка: %.2f%%, Срок: %d мес.",amount, annualRate, months);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        Loan loan = (Loan) o;
        
        return Double.compare(loan.amount, amount) == 0
               && Double.compare(loan.annualRate, annualRate) == 0
               && months == loan.months;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, annualRate, months);
    }
}
