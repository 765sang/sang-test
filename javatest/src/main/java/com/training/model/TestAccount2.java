package com.training.model;

public class TestAccount2 {
    public static void main(String[] args) throws DodgyNameException {
        Account[] accounts = new Account[5];
        accounts[0] = new Account(10,"yml",AccountType.SAVING);
        accounts[1] = new Account(20,"wyk",AccountType.SAVING);
        accounts[2] = new Account(30,"zwq",AccountType.SAVING);
        accounts[3] = new Account(40,"lxj",AccountType.SAVING);
        accounts[4] = new Account(60,"pxw",AccountType.SAVING);

        for (int i = 0; i < accounts.length; i++) {
            System.out.println("name: "+ accounts[i].getName() + " balance: " + accounts[i].getBalance());
            accounts[i].addInterest();
            System.out.println("name: "+ accounts[i].getName() + " new balance: " + accounts[i].getBalance());
            System.out.println("name: "+ accounts[i].getName() + " the balance after sub 20yuan: " + withdraw(accounts[i].getBalance()));
        }
        System.out.println("..........");
        accounts[0].withdraw(100);
        accounts[1].withdraw();
        accounts[2].withdraw(2500);
    }
    public static boolean withdraw(double amount){
        boolean result = false;
        amount -= 20;
        if(amount > 0){
            result = true;
        }
        return result;
    }
}
