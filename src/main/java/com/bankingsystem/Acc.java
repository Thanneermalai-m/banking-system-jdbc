package com.bankingsystem;

public class Acc {

    private int id;
    private String name;
    private double balance;
    private String type;

    public Acc(int id, String name, double balance, String type) {
        this.id = id;
        this.name = name;
        this.balance = balance;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public String getType() {
        return type;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Balance: " + balance +
                ", Type: " + type;
    }
}