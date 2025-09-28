/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project2;

import javax.swing.*;

public class Deposit extends Transaction{
    public Deposit(double amount){
        super(amount);
    }

    @Override
    public void execute(Account account){
        account.deposit(amount);
        JOptionPane.showMessageDialog(null, "Deposited: Rs " + amount);
    }
}
