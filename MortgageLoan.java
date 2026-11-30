/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

import java.util.Objects;

public class MortgageLoan extends Loan {
    private double downPayment; // первоначальный взнос
    private boolean hasStateSupport; // наличие льготной программы (-2% к ставке)

    public MortgageLoan(double amount, double annualRate, int months, double downPayment, boolean hasStateSupport) {
        super(amount, annualRate, months);
        setDownPayment(downPayment);
        this.hasStateSupport = hasStateSupport;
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

    public boolean isHasStateSupport() {
        return hasStateSupport;
    }

    public void setHasStateSupport(boolean hasStateSupport) {
        this.hasStateSupport = hasStateSupport;
    }

    @Override
    public double calculateMonthlyPayment() {
        double loanBody = getAmount() - downPayment;
        double effectiveRate = hasStateSupport ? Math.max(0.1, getAnnualRate() - 2.0) : getAnnualRate();
        double monthlyRate = (effectiveRate / 100.0) / 12.0;
        double factor = Math.pow(1 + monthlyRate, getMonths());
        return loanBody * (monthlyRate * factor) / (factor - 1);
    }

    @Override
    public double calculateOverpayment() {
        double loanBody = getAmount() - downPayment;
        return (calculateMonthlyPayment() * getMonths()) - loanBody;
    }

    @Override
    public String toString() {
        return String.format("Ипотека [%s, Перв. взнос: %.2f руб., Господдержка: %s]",
                super.toString(), downPayment, hasStateSupport ? "Да" : "Нет");
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        MortgageLoan that = (MortgageLoan) o;
        return Double.compare(that.downPayment, downPayment) == 0 &&
               hasStateSupport == that.hasStateSupport;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), downPayment, hasStateSupport);
    }
}
