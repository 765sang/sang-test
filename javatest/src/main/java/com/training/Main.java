package com.training;

import com.training.model.Account;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Account b1 = new Account();
        b1.setBalance(500);
        b1.setName("icbc");

        System.out.println("b1.name : " + b1.getName());
        System.out.println("b1.balance: " + b1.getBalance());

        Account b2 = new Account(250,"hsbc");
        System.out.println(b2.getBalance() + ", " + b2.getName());
    }
}