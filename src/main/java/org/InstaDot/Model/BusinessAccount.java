package org.InstaDot.Model;

public class BusinessAccount extends Account {

    private double transactionLimit;

    public BusinessAccount(String accountNumber,
                           String accountHolderName,
                           double balance,
                           double transactionLimit) {

        super(accountNumber, accountHolderName, balance);
        this.transactionLimit = transactionLimit;
    }

    public double getTransactionLimit() {
        return transactionLimit;
    }

    @Override
    public void applyRules() {
        System.out.println("Business transaction limit: " + transactionLimit);
    }
}
