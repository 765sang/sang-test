package com.training.model;

public class TestAccount {
    public static void main(String[] args) throws DodgyNameException {
        Account myAccount = new Account(500,"sang",AccountType.SAVING);
//        System.out.println("name: " + myAccount.getName() + " balance:" + myAccount.getBalance() );

//        myAccount.addInterest();
        System.out.println(myAccount.toString());
    }
}
