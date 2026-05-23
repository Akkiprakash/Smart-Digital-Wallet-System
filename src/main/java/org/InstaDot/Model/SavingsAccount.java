package org.InstaDot.Model;

public class SavingsAccount extends Account {

    private double interestRate;

    // Constructor
    public SavingsAccount(String accountNumber,
                          String accountHolderName,
                          double balance,
                          double interestRate) {

        super(accountNumber,
                accountHolderName,
                balance);

        this.interestRate = interestRate;
    }

    // Getter
    public double getInterestRate() {
        return interestRate;
    }

    // Apply Interest
    @Override
    public void applyRules() {

        double interest =
                getBalance() * interestRate / 100;

        deposit(interest);

        System.out.println(
                "Interest Added Successfully");
    }
}
