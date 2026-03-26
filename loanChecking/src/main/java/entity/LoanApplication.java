package entity;

public class LoanApplication {

    private int id;
    private int customerId;
    private double loanAmount;
    private String status;

    public LoanApplication() {}

    public LoanApplication(int customerId, double loanAmount) {
        this.customerId = customerId;
        this.loanAmount = loanAmount;
    }

    public LoanApplication(int id, int customerId, double loanAmount, String status) {
        this.id = id;
        this.customerId = customerId;
        this.loanAmount = loanAmount;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(double loanAmount) { this.loanAmount = loanAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}