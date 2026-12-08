package com.mycompany.main;

import java.util.Objects;

public class MortgageLoan extends Loan {
    private double downPayment; // первоначальный взнос
    //private boolean hasStateSupport; // наличие льготной программы (-2% к ставке)
    private MortgageProgram mortgageProgram;

    public MortgageLoan(double amount, double annualRate, int months, double downPayment,
            //boolean hasStateSupport
            MortgageProgram mortgageProgram)
    {
        super(amount, annualRate, months);
        setDownPayment(downPayment);
        //this.hasStateSupport = hasStateSupport;
        setMortgageProgram(mortgageProgram);
    }

    public double getDownPayment() {
        return downPayment;
    }

    public final void setDownPayment(double downPayment) {
        if (downPayment < 0 || downPayment >= getAmount()) {
            throw new IllegalArgumentException("Первоначальный взнос должен быть от 0 и меньше стоимости жилья.");
        }
        this.downPayment = downPayment;
    }

    /*
    public boolean isHasStateSupport() {
        return hasStateSupport;
    }
    
    public void setHasStateSupport(boolean hasStateSupport) {
        this.hasStateSupport = hasStateSupport;
    }
    */
    public MortgageProgram getMortgageProgram() {
        return mortgageProgram;
    }
    
    public void setMortgageProgram(MortgageProgram mortgageProgram) {
        this.mortgageProgram = Objects.requireNonNull(mortgageProgram, "Ипотечная программа не может быть null.");
    }
    
    /*
    Если выбрана STANDARD, процентная ставка остаётся прежней
    Если выбрана STATE_SUPPORT, из ставки вычитается 2%
    Минимальная эффективная ставка составляет 0,1%
    */
    private double calculateEffectiveRate() {
        return switch (mortgageProgram) {
            case STANDARD -> getAnnualRate();

            case STATE_SUPPORT -> Math.max(
                0.1,
                getAnnualRate() - mortgageProgram.getRateDiscount()
            );
        };
    }
    
    /*
    @Override
    public double calculateMonthlyPayment() {
        double loanBody = getAmount() - downPayment;
        double effectiveRate = hasStateSupport ? Math.max(0.1, getAnnualRate() - 2.0) : getAnnualRate();
        double monthlyRate = (effectiveRate / 100.0) / 12.0;
        double factor = Math.pow(1 + monthlyRate, getMonths());
        return loanBody * (monthlyRate * factor) / (factor - 1);
    }
    */
    @Override
    public double calculateMonthlyPayment() {
        double loanBody = getAmount() - downPayment;
        double monthlyRate = (calculateEffectiveRate() / 100.0) / 12.0;
        double factor = Math.pow(1 + monthlyRate, getMonths());
        return loanBody * (monthlyRate * factor) / (factor - 1);
    }

    /*
    @Override
    public double calculateOverpayment() {
        double loanBody = getAmount() - downPayment;
        return (calculateMonthlyPayment() * getMonths()) - loanBody;
    }
    */
    @Override
    public double calculateOverpayment() {
        double loanBody = getAmount() - downPayment;
        return calculateMonthlyPayment() * getMonths() - loanBody;
    }


    @Override
    public String toString() {
        return String.format("Ипотека [%s, Перв. взнос: %.2f руб., Господдержка: %s]",
                super.toString(), downPayment, 
                //hasStateSupport ? "Да" : "Нет"
                mortgageProgram.getDescription()
        );
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        MortgageLoan that = (MortgageLoan) o;
        return Double.compare(that.downPayment, downPayment) == 0 &&
               //hasStateSupport == that.hasStateSupport;
               mortgageProgram == that.mortgageProgram;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), downPayment, 
                //hasStateSupport
                mortgageProgram
        );
    }
}
