package ru.urfu.student.credit.model;

import ru.urfu.student.credit.exception.InvalidLoanException;
import java.util.Objects;

public class MortgageLoan extends Loan {

    private double downPayment;
    private MortgageProgram mortgageProgram;

    public MortgageLoan(double amount, double annualRate, int months, double downPayment, MortgageProgram mortgageProgram) {
        super(amount, annualRate, months);
        setDownPayment(downPayment);
        setMortgageProgram(mortgageProgram);
    }

    public double getDownPayment() {
        return downPayment;
    }

    public final void setDownPayment(double downPayment) {
        if (!Double.isFinite(downPayment) || downPayment < 0 || downPayment >= getAmount()) {
            throw new InvalidLoanException("Первоначальный взнос должен быть от 0 и меньше стоимости жилья.");
        }
        this.downPayment = downPayment;
    }

    public MortgageProgram getMortgageProgram() {
        return mortgageProgram;
    }

    public void setMortgageProgram(MortgageProgram mortgageProgram) {
        this.mortgageProgram = Objects.requireNonNull(mortgageProgram, "Ипотечная программа не может быть null.");
    }

    private double calculateEffectiveRate() {
        return switch (mortgageProgram) {
            case STANDARD -> getAnnualRate();
            case STATE_SUPPORT -> Math.max(0.1, getAnnualRate() - mortgageProgram.getRateDiscount());
        };
    }

    @Override
    public double calculateMonthlyPayment() {
        double loanBody = getAmount() - downPayment;
        double monthlyRate = (calculateEffectiveRate() / 100.0) / 12.0;
        double factor = Math.pow(1 + monthlyRate, getMonths());
        return loanBody * (monthlyRate * factor) / (factor - 1);
    }

    @Override
    public double calculateOverpayment() {
        double loanBody = getAmount() - downPayment;
        return calculateMonthlyPayment() * getMonths() - loanBody;
    }

    @Override
    public String toString() {
        return String.format("Ипотека [%s, Первоначальный взнос: %.2f руб., Программа: %s]",
                                 super.toString(),          downPayment, mortgageProgram.getDescription()
        );
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;

        MortgageLoan that = (MortgageLoan) o;

        return Double.compare(that.downPayment, downPayment) == 0 && mortgageProgram == that.mortgageProgram;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), downPayment, mortgageProgram);
    }
}
