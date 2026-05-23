package org.InstaDot.Service;

import org.InstaDot.Model.Transaction;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

public class StatementService {

    private List<Transaction> transactions =
            new ArrayList<>();

    // Add Transaction
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        saveTransactionToFile(transaction);
    }

    // Save Transaction To File
    public void saveTransactionToFile(
            Transaction transaction) {
        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(
                                     "transactions.txt",
                                     true))) {
            writer.write(transaction.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    // Filter Transactions Above Amount
    public void filterTransactions(double amount) {
        transactions.stream()
                .filter(transaction ->
                        transaction.getAmount() > amount)
                .forEach(System.out::println);
    }
    // Monthly Expenditure
    public void monthlyExpenditure(Month month) {

        double total = transactions.stream()

                .filter(transaction ->
                        transaction.getDate()
                                .getMonth() == month)
                .mapToDouble(Transaction::getAmount)
                .sum();
        System.out.println(
                "Total Expenditure : " + total);
    }
}