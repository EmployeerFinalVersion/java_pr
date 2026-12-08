package com.mycompany.main;

/**
 *
 * @author User
 */
public record BankOffer(String name, double amount, double annualRate, int months) implements Comparable<BankOffer> {
    public BankOffer {
        if (name == null || name.isBlank()) 
            throw new IllegalArgumentException("Название предложения не может быть пустым.");
        
        if (amount < 1 || amount > 1_000_000_000) 
            throw new IllegalArgumentException( "Некорректная сумма кредита.");
        
        if (annualRate < 0.01 || annualRate > 1000) 
            throw new IllegalArgumentException("Некорректная процентная ставка.");
        
        if (months < 1 || months > 600) 
            throw new IllegalArgumentException("Некорректный срок кредитования.");
    }

    @Override
    public int compareTo(BankOffer other) {
        return Double.compare(this.annualRate(), other.annualRate());
    }
}