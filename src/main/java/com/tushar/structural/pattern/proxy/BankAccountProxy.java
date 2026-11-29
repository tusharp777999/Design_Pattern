package com.tushar.structural.pattern.proxy;

public class BankAccountProxy implements BankAccount {

    private RealBankAccount realAccount;

    private boolean authenticated;
    private boolean authorized;

    public BankAccountProxy(
            boolean authenticated,
            boolean authorized) {

        this.authenticated = authenticated;
        this.authorized = authorized;
    }

    @Override
    public void withdraw(double amount) {

        if (!authenticated) {

            System.out.println(
                    "Access denied: User not authenticated"
            );

            return;
        }

        if (!authorized) {

            System.out.println(
                    "Access denied: User not authorized"
            );

            return;
        }

        if (realAccount == null) {

            realAccount = new RealBankAccount();
        }

        System.out.println("Proxy: Access granted");

        realAccount.withdraw(amount);
    }
}
