package service;

import repository.LoanRepository;
import entity.LoanApplication;

public class LoanService {

    LoanRepository repo = new LoanRepository();

    // 🔥 Eligibility Logic
    public String checkEligibility(int age, double salary, int creditScore, double loanAmount) {

        if (age < 21 || age > 60) return "REJECTED";
        if (salary < 20000) return "REJECTED";
        if (creditScore < 650) return "REJECTED";
        if (loanAmount > salary * 10) return "REJECTED";

        return "APPROVED";
    }

    public void applyLoan(int customerId, int age, double salary, int creditScore, double amount) {

        String status = checkEligibility(age, salary, creditScore, amount);

        LoanApplication loan = new LoanApplication(customerId, amount);
        loan.setStatus(status);

        repo.addLoan(loan);

        System.out.println("Loan Status: " + status);
    }

    public void view() {
        repo.viewLoans();
    }
}