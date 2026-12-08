/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
