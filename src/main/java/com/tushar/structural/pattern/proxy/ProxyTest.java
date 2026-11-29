package com.tushar.structural.pattern.proxy;

public class ProxyTest {
    static void main(String[] args) {

        BankAccount account =
                new BankAccountProxy(true, true);

        account.withdraw(2000);

        //What happens if the user is not authenticated
        BankAccount account1 =
                new BankAccountProxy(false, true);

        account1.withdraw(2000);

        //What happens if the user is authenticated but not authorized?
        BankAccount account2 =
                new BankAccountProxy(true, false);

        account2.withdraw(2000);
    }
}