/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

import java.util.Objects;

public class ConsumerLoan extends Loan {
    private double serviceFee; // разовая комиссия за оформление

    public ConsumerLoan(double amount, double annualRate, int months, double serviceFee) {
        super(amount, annualRate, months);
        setServiceFee(serviceFee);
    }

    public double getServiceFee() {
        return serviceFee;
    }

    public final void setServiceFee(double serviceFee) {
        if (serviceFee < 0 || serviceFee > getAmount() * 0.5) {
            throw new IllegalArgumentException("Комиссия не может быть отрицательной или превышать 50% от кредита.");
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
        return String.format("Потребительский кредит [%s, Комиссия: %.2f руб.]",
                super.toString(), serviceFee);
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
