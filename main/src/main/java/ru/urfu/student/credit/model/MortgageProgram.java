package ru.urfu.student.credit.model;

public enum MortgageProgram {

    STANDARD(0.0, "Стандартная ипотека"),
    STATE_SUPPORT(2.0, "Ипотека с господдержкой");

    private final double rateDiscount;
    private final String description;

    MortgageProgram(double rateDiscount, String description) {
        this.rateDiscount = rateDiscount;
        this.description = description;
    }

    public double getRateDiscount() {
        return rateDiscount;
    }

    public String getDescription() {
        return description;
    }
}
