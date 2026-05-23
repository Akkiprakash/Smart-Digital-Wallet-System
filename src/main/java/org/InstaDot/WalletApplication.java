package org.InstaDot;

import org.InstaDot.Model.BusinessAccount;
import org.InstaDot.Model.SavingsAccount;
import org.InstaDot.Model.Transaction;
import org.InstaDot.Service.StatementService;
import org.InstaDot.Service.WalletService;

import java.time.LocalDate;
import java.time.Month;

public class WalletApplication {

    public static void main(String[] args) {

        WalletService walletService =
                new WalletService();

        StatementService statementService =
                new StatementService();

        // Create Accounts
        SavingsAccount savingsAccount =
                new SavingsAccount(
                        "S101",
                        "Prakash",
                        10000,
                        5);

        BusinessAccount businessAccount =
                new BusinessAccount(
                        "B201",
                        "Company",
                        50000,
                        20000);

        // Add Accounts
        walletService.addAccount(savingsAccount);
        walletService.addAccount(businessAccount);
        try {
            // Deposit
            walletService.deposit("S101",
                    2000);
            // Withdraw
            walletService.withdraw("S101",
                    1000);
            // Transfer
            walletService.transfer(
                    "B201",
                    "S101",
                    10000);

            // Show Balance
            walletService.showBalance("S101");
            // Add Transactions
            statementService.addTransaction(
                    new Transaction(
                            "DEPOSIT",
                            2000,
                            LocalDate.now()));

            statementService.addTransaction(
                    new Transaction(
                            "TRANSFER",
                            10000,
                            LocalDate.now()));

            // Streams API
            statementService.filterTransactions(
                    5000);
            statementService.monthlyExpenditure(
                    Month.MAY);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        statementService.filterTransactions(50000.00);

    }
}