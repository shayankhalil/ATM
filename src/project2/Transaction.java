/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project2;

public abstract class Transaction{
    protected double amount;

    public Transaction(double amount){
        this.amount = amount;
    }

    public abstract void execute(Account account);
}
