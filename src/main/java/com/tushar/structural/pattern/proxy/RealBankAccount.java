package com.tushar.structural.pattern.proxy;

public class RealBankAccount implements BankAccount {

    private double balance = 10000;

    @Override
    public void withdraw(double amount) {

        if (amount <= balance) {

            balance = balance - amount;

            System.out.println(
                    "Withdrawal successful: " + amount
            );

            System.out.println(
                    "Remaining balance: " + balance
            );

        } else {

            System.out.println("Insufficient balance");
        }
    }
}
