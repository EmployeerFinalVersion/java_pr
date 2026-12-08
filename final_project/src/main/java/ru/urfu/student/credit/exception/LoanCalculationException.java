package ru.urfu.student.credit.exception;

/**
 * Искдючение будет возникать, если программа не может корректно выполнить расчёт платежа по кредиту
 * @author User
 */
public class LoanCalculationException extends Exception {
    public LoanCalculationException(String message) {
        super(message);
    }
}
