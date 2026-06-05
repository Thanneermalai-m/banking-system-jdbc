package com.bankingsystem;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AccDAO accountDAO =
                new AccDAO();

        TransactionDAO transactionDAO =
                new TransactionDAO();

        while (true) {

            System.out.println("\n===== BANKING SYSTEM =====");

            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Transfer Money");
            System.out.println("7. Transaction History");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Initial Balance: ");
                    double balance = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Type (Savings/Current): ");
                    String type = sc.nextLine();

                    accountDAO.createAccount(
                            name,
                            balance,
                            type
                    );

                    break;

                case 2:

                    List<Acc> accounts =
                            accountDAO.getAllAccounts();

                    for (Acc account : accounts) {

                        System.out.println(account);
                    }

                    break;

                case 3:

                    System.out.print("Account ID: ");
                    int depositId = sc.nextInt();

                    System.out.print("Amount: ");
                    double depositAmount = sc.nextDouble();

                    accountDAO.deposit(
                            depositId,
                            depositAmount
                    );

                    break;

                case 4:

                    System.out.print("Account ID: ");
                    int withdrawId = sc.nextInt();

                    System.out.print("Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    accountDAO.withdraw(
                            withdrawId,
                            withdrawAmount
                    );

                    break;

                case 5:

                    System.out.print("Account ID: ");

                    int balanceId =
                            sc.nextInt();

                    accountDAO.checkBalance(
                            balanceId
                    );

                    break;

                case 6:

                    System.out.print("From Account ID: ");
                    int fromId = sc.nextInt();

                    System.out.print("To Account ID: ");
                    int toId = sc.nextInt();

                    System.out.print("Amount: ");
                    double transferAmount =
                            sc.nextDouble();

                    transactionDAO.transferMoney(
                            fromId,
                            toId,
                            transferAmount
                    );

                    break;

                case 7:

                    transactionDAO.showTransactions();

                    break;

                case 8:

                    System.out.println("Thank You!");

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice"
                    );
            }
        }
    }
}