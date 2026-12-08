package ru.urfu.student.credit.model;

import ru.urfu.student.credit.exception.InvalidLoanException;
import java.util.Objects;

public class ConsumerLoan extends Loan {
    private double serviceFee;

    public ConsumerLoan(double amount, double annualRate, int months, double serviceFee) {
        super(amount, annualRate, months);
        setServiceFee(serviceFee);
    }

    public double getServiceFee() {
        return serviceFee;
    }

    public final void setServiceFee(double serviceFee) {
        if (!Double.isFinite(serviceFee) || serviceFee < 0 || serviceFee > getAmount() * 0.5) {
            throw new InvalidLoanException("Комиссия не может быть отрицательной или превышать 50% от кредита.");
        }
        this.serviceFee = serviceFee;
    }

    @Override
    public double calculateMonthlyPayment() {
        double totalPrincipal = getAmount() + serviceFee;
        double monthlyRate = (getAnnualRate() / 100.0) / 12.0;
        double factor = Math.pow(1 + monthlyRate, getMonths());
        return totalPrincipal * (monthlyRate * factor) / (factor - 1);
    }

    @Override
    public String toString() {
        return String.format("Потребительский кредит [%s, Комиссия: %.2f руб.]",super.toString(), serviceFee);
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        ConsumerLoan that = (ConsumerLoan) o;
        return Double.compare(that.serviceFee, serviceFee) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), serviceFee);
    }
}
