package com.eureka.inheritance;

import java.math.BigDecimal;

public class CheckingAccount extends Account {
    private static final BigDecimal cashBackRate = new BigDecimal("2.0");

    public CheckingAccount(String accountNumber, BigDecimal accountBalance) {
        super(accountNumber, accountBalance);
    }

    /**
     * Custom overrided withDraw method that implements Cash Back feature
     * @param withDrawlAmount
     * @return
     */
    @Override //Annotation
    public BigDecimal withDraw(BigDecimal withDrawlAmount){
        BigDecimal cashBackAmount = withDrawlAmount.multiply(cashBackRate.divide(new BigDecimal("100")));
        accountBalance = accountBalance.subtract(withDrawlAmount);
        deposit(cashBackAmount);
        return getAccountBalance();
    }

    /**
     * This is a method that the child class is forced to implement as it was declared as Abstract method in parent class
     */
    @Override
    void printAccountDetails() {
        System.out.println("Checking Account #:"+getAccountNumber()+", Account Balance : "+getAccountBalance()+
                ", Cashback Rate :"+cashBackRate);
    }

    @Override
    public String toString() {
        return "CheckingAccount{" +
                "accountNumber='" + accountNumber + '\'' +
                ", accountBalance=" + accountBalance + '\''+
                ", cashBackRate=" + cashBackRate +
                '}';
    }
}
