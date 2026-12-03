package org.five9testing;

public class Player {

    private final String name;
    private double balance;


    //constructor
    public Player(String name, double startingBalance){
        this.name = name;
        this.balance = startingBalance;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deductBet(double amount) {
        balance -= amount;
    }

    public void addWinnings(double amount) {
        balance += amount;
    }
}
