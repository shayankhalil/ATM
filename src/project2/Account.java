/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project2;

public class Account{
    private String accountNumber;
    private String pin;
    private double balance;

    public Account(String accountNumber, String pin, double balance){
        this.accountNumber=accountNumber;
        this.pin = pin;
        this.balance=balance;
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public boolean validatePIN(String inputPin){
        return this.pin.equals(inputPin);
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        if (amount > 0) balance += amount;
    }
    public boolean withdraw(double amount) {
        if(amount > 0 && amount <= balance){
            balance -= amount;
            return true;
        }
        return false;
    }
}
