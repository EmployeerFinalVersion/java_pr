package ru.urfu.student.credit.exception;

/**
 * Исключение будет использоваться при нарушении правил предметной области
 * @author User
 */
public class InvalidLoanException extends RuntimeException {
    public InvalidLoanException(String message) {
        super(message);
    }
}
