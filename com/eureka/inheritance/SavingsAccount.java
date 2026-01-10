package com.eureka.inheritance;

import java.math.BigDecimal;

public class SavingsAccount extends Account{

    private static final BigDecimal savingsAPR = new BigDecimal("3.0");

    public SavingsAccount(String accountNumber, BigDecimal accountBalance) {
        super(accountNumber, accountBalance);//Calling the super class Account's parameterized constructor
    }

    /**
     * This is a method that the child class is forced to implement as it was declared as Abstract method in parent class
     */
    @Override
    void printAccountDetails() {
        System.out.println("Savings Account #:"+getAccountNumber()+", Account Balance : "+getAccountBalance()+
                ", Interest APR :"+savingsAPR);
    }

    /**
     * Method that is used to calculate interest amount to be deposited each month into the Savings Account.
     * @return accountBalance
     */
    public BigDecimal depositInterestIntoAccount(){
        BigDecimal interestAmount = accountBalance.multiply(savingsAPR.divide(new BigDecimal("100")));
        super.deposit(interestAmount);
        return getAccountBalance();
    }
}
