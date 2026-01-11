package com.eureka.inheritance;

import java.math.BigDecimal;
//import Stock;

public class AccountsPlayground {
    public static void main(String[] args) {
        CheckingAccount checkingAccount1 = new CheckingAccount("CHK1",new BigDecimal("100"));
        System.out.println("Balance after deposit  in Checking Account "+checkingAccount1.getAccountNumber()+
                " is "+checkingAccount1.deposit(new BigDecimal("20")));
        System.out.println("Balance after withdrawl in Checking Account "+checkingAccount1.getAccountNumber()+
                " is "+checkingAccount1.withDraw(new BigDecimal("10")));

        SavingsAccount savingsAccount1 = new SavingsAccount("SAV1", new BigDecimal("100"));
        System.out.println("Balance after deposit  in Savings Account "+savingsAccount1.getAccountNumber()+
                " is "+savingsAccount1.deposit(new BigDecimal("20")));
        System.out.println("Balance after withdrawl in Savings Account "+savingsAccount1.getAccountNumber()+
                " is "+savingsAccount1.withDraw(new BigDecimal("10")));
        System.out.println("Balance after interest Deposit in Savings Account "+savingsAccount1.getAccountNumber()+
                " is "+savingsAccount1.depositInterestIntoAccount());

        //Polymorphism - Super class reference variable point to a subclass object
        Account checkingAccount2 = new CheckingAccount("CHK2", new BigDecimal("250"));
        Account savingsAccount2 = new SavingsAccount("SAV2", new BigDecimal("300"));

        checkingAccount2.deposit(new BigDecimal("15"));
        checkingAccount2.withDraw(new BigDecimal("15"));
        System.out.println("Balance in Checking Account "+checkingAccount2.getAccountNumber()+" is "+checkingAccount2.getAccountBalance());
        System.out.println("Checking Accnt 2 is "+checkingAccount2);
        System.out.println("Savings Accnt 2 is "+savingsAccount2);

        savingsAccount2.deposit(new BigDecimal("15"));
        savingsAccount2.withDraw(new BigDecimal("15"));
        System.out.println("Balance in Savings Account "+savingsAccount2.getAccountNumber()+" is "+savingsAccount2.getAccountBalance());

        //BigDecimal testBD = new BigDecimal("100");

        System.out.println("Is checking Account2 an Account ? "+(checkingAccount2 instanceof Account));
        System.out.println("Is checking Account1 an Account ? "+(checkingAccount1 instanceof Account));
        //System.out.println("Is saving Account1 an Checking Account ? "+(savingsAccount1 instanceof CheckingAccount));
       // System.out.println("Is BigDecimal an Account ? "+(testBD instanceof Account)); //Not even compiling as BigDecimal is not part of Account's inheritance heirarchy

        checkingAccount1.printAccountDetails();
        checkingAccount2.printAccountDetails();
        savingsAccount1.printAccountDetails();
        savingsAccount2.printAccountDetails();

        //This only works because of Java's polymorphism
        Account[] accountsArray = new Account[]{checkingAccount1,checkingAccount2,savingsAccount1,savingsAccount2};
        calculateTotalBankDepositBalance(accountsArray);

        //Equals checking
        CheckingAccount checkingAccount3 = new CheckingAccount("CHK3", new BigDecimal("1"));
        Account savingsAccount3 = new SavingsAccount("CHK3", new BigDecimal("5"));
        if(checkingAccount3.equals(savingsAccount3)){
            System.out.println("Both savings and checking acconts are the same");
        }else{
            System.out.println("Both are not the same");
        }

    }

    /**
     * Method that takes an Account Array and calculates the sum of all bank balances
     * @param accountsArray that contains all Checking and Savings Accounts in the bank - Polymorphism in action
     */
    private static void calculateTotalBankDepositBalance(Account[] accountsArray) {
        BigDecimal totalBankBalance = BigDecimal.ZERO;
        for (Account eachAccount : accountsArray) {
            totalBankBalance = totalBankBalance.add(eachAccount.getAccountBalance());
        }
        System.out.println("Total Bank Deposit Balance is "+totalBankBalance);
    }
}
