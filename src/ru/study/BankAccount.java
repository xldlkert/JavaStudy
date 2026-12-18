package ru.study;

public class BankAccount {
    private String name;
    private int balance;
    BankAccount(String name , int balance) {
        this.name = name;
        this.balance = balance;
    }
    public int getBalance() {
        return balance;
    }

    void withdraw(int withdraw) {
        if (withdraw <= balance) {
            balance = balance - withdraw;
        }
        if (withdraw > balance) {
            System.out.println("Недостаточно средств.");
        }
    }
        void addDeposit(int deposit) {
               balance = balance + deposit;
            }
        void printBalance() {
        balance = balance + 0;
        System.out.println("Баланс: " + balance);
        }
         void printBankaccount() {
        System.out.println("Имя: " + name + " Баланс: " + balance);
         }
        }


