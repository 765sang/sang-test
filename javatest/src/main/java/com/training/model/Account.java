package com.training.model;

public abstract class Account implements Detailable{
    private double balance;
    private String name;
    private  static double interestRate = 0.1;
    private AccountType accountType;

    public static double getInterestRate() {
        return interestRate;
    }

    public Account() {
        this.balance = 50;
        this.name = "yang";
        this.accountType = AccountType.CHECKING;
    }

    public Account(double balance, String name,AccountType accountType)  throws DodgyNameException{
        if (name.equals("Fingers")){
            throw new DodgyNameException();
        }
        this.balance = balance;
        this.name = name;
        this.accountType = accountType;
    }
    @Override
    public String getDetails() {
        return "Account Details: " + toString();
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public boolean withdraw(double amount){
        if (amount <= balance) {
            balance -= amount;
            System.out.println(name + " now has a balance of " + balance);
            return true;
        } else {
            System.out.println(name + " has insufficient funds for this withdrawal");
            return false;
        }
    }

    public boolean withdraw(){
        return withdraw(20);
    }
    public static void setInterestRate(double interestRate) {
        Account.interestRate = interestRate;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws DodgyNameException{
        if (name.equals("Fingers")){
            throw new DodgyNameException();
        }
        this.name = name;
    }

    public void addInterest() {
        balance *= (1+interestRate);
    }


    @Override
    public String toString() {
        return "Account [balance=" + balance + ", name=" + name + ", accountType=" + accountType + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(balance);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Account other = (Account) obj;
        if (Double.doubleToLongBits(balance) != Double.doubleToLongBits(other.balance))
            return false;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        return true;
    }
}
