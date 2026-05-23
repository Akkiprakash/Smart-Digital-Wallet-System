package org.InstaDot.Service;

import org.InstaDot.Exception.AccountNotFoundException;
import org.InstaDot.Exception.InsufficientBalanceException;
import org.InstaDot.Model.Account;
import org.InstaDot.Model.BusinessAccount;

import java.util.HashMap;
import java.util.Map;

public class WalletService {

    private Map<String, Account> accounts = new HashMap<>();

    // Add Account
    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
        System.out.println("Account Added Successfully");
    }
    // Deposit
    public void deposit(String accountNumber, double amount)
            throws AccountNotFoundException {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException("Account Not Found");
        }
        account.deposit(amount);
        System.out.println("Amount Deposited Successfully");
    }
    // Withdraw
    public void withdraw(String accountNumber, double amount)
            throws AccountNotFoundException,
            InsufficientBalanceException {

        Account account = accounts.get(accountNumber);

        if (account == null) {

            throw new AccountNotFoundException("Account Not Found");
        }

        if (account.getBalance() < amount) {

            throw new InsufficientBalanceException(
                    "Insufficient Balance");
        }

        account.withdraw(amount);

        System.out.println("Amount Withdrawn Successfully");
    }

    // Transfer
    public void transfer(String senderAccNo,
                         String receiverAccNo,
                         double amount)
            throws AccountNotFoundException,
            InsufficientBalanceException {

        Account sender = accounts.get(senderAccNo);

        Account receiver = accounts.get(receiverAccNo);

        if (sender == null || receiver == null) {

            throw new AccountNotFoundException(
                    "Sender or Receiver Account Not Found");
        }

        if (sender.getBalance() < amount) {

            throw new InsufficientBalanceException(
                    "Insufficient Balance");
        }

        // Business Account Transaction Limit Check
        if (sender instanceof BusinessAccount) {

            BusinessAccount businessAccount =
                    (BusinessAccount) sender;

            if (amount > businessAccount.getTransactionLimit()) {

                System.out.println(
                        "Transaction Limit Exceeded");

                return;
            }
        }
        sender.withdraw(amount);

        receiver.deposit(amount);

        System.out.println("Transfer Successful");
    }

    // Show Balance
    public void showBalance(String accountNumber)
            throws AccountNotFoundException {

        Account account = accounts.get(accountNumber);

        if (account == null) {

            throw new AccountNotFoundException(
                    "Account Not Found");
        }

        System.out.println(
                "Current Balance : "
                        + account.getBalance());
    }
}