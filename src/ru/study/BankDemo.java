package ru.study;

public class BankDemo {
    public static void main(String[] args) {
        BankAccount visa = new BankAccount("Петров Олег", 0);
        visa.addDeposit(100);
        visa.printBalance();
        visa.withdraw(30);
        visa.printBalance();
        visa.withdraw(500);
        visa.printBankaccount();


    }
}