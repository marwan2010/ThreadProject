
package com.threadproject.threadproject;

class BankAccount {

    private int balance = 0;

    // Deposit Method
    public synchronized void deposit(int amount) {

        balance += amount;
        System.out.println("Deposited: " + amount + " | Balance: " + balance);

        // Notify waiting threads
        notify();
    }

    // Withdraw Method
    public synchronized void withdraw(int amount) {

        while (balance < amount) {
            System.out.println("Not enough balance. Waiting to deposit...");

            try {
                wait(); // Wait until deposit happens
            } catch (InterruptedException e) {
                System.out.println("Interrupted");
            }
        }

        balance -= amount;
        System.out.println("Withdrawn: " + amount + " | Balance: " + balance);
    }
}

// Depositor Thread
class Depositor extends Thread {

    private BankAccount account;

    Depositor(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {
            account.deposit(100);

            try {
                Thread.sleep(2000); // 2 seconds
            } catch (InterruptedException e) {
                System.out.println("Depositor interrupted");
            }
        }
    }
}

// Withdrawer Thread
class Withdrawer extends Thread {

    private BankAccount account;

    Withdrawer(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {
            account.withdraw(150);

            try {
                Thread.sleep(1500); // 1.5 seconds
            } catch (InterruptedException e) {
                System.out.println("Withdrawer interrupted");
            }
        }
    }
}

public class BankApp {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        Depositor depositor = new Depositor(account);
        Withdrawer withdrawer = new Withdrawer(account);

        depositor.start();
        withdrawer.start();
    }
}
