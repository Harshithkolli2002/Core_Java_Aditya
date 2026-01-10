package com.eureka.inheritance;

import java.math.BigDecimal;

public abstract class Account { //Abstract classes cannot have objects created from them

    protected String accountNumber;
    protected BigDecimal accountBalance;

    private Account() {
    }

    public Account(String accountNumber, BigDecimal accountBalance) {
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getAccountBalance() {
        return accountBalance;
    }


    /**
     * Method that withDraws money from an account
     * @param withDrawlAmount
     * @return accountBalance
     */
    public BigDecimal withDraw(BigDecimal withDrawlAmount){
        accountBalance = accountBalance.subtract(withDrawlAmount);
        return getAccountBalance();
    }

    /**
     * Method that deposits  money into an account
     * @param depositAmount
     * @return accountBalance
     */
    public BigDecimal deposit(BigDecimal depositAmount){
        accountBalance = accountBalance.add(depositAmount);
        return getAccountBalance();
    }

    //abstract methods don't have any implementation, implementation should be provided by subclasses
    abstract void printAccountDetails();
}
