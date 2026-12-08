package ru.urfu.student.credit.service;

import ru.urfu.student.credit.model.Loan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LoanComparisonService {

    public List<Loan> sortByOverpayment(List<Loan> loans) {
        List<Loan> sortedLoans = new ArrayList<>(loans);
        Collections.sort(sortedLoans);
        return sortedLoans;
    }
}
