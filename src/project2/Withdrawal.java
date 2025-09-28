/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project2;

import javax.swing.*;

public class Withdrawal extends Transaction{
    public Withdrawal(double amount){
        super(amount);
    }

    @Override
    public void execute(Account account){
        if(account.withdraw(amount)){
            JOptionPane.showMessageDialog(null, "Withdrawn: Rs " + amount);
        }else{
            JOptionPane.showMessageDialog(null, "You have that much money?");
        }
    }
}
