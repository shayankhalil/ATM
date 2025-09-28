/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project2;

import java.util.ArrayList;

public class ATMApp{
    public static ArrayList<Account> accounts = new ArrayList<>();

    public static void main(String[] args){
       
        accounts.add(new Account("12345", "1234", 10000));
        accounts.add(new Account("11111", "1111", 50000));
        accounts.add(new Account("22222", "2222", 70000));
        accounts.add(new Account("33333", "3333", 20000));
        accounts.add(new Account("44444", "4444", 13000));
        accounts.add(new Account("55555", "5555", 15000));
        accounts.add(new Account("66666", "6666", 30000));
        accounts.add(new Account("77777", "7777", 40000));
        accounts.add(new Account("88888", "8888", 10000));
        accounts.add(new Account("99999", "9999", 10000));

        javax.swing.SwingUtilities.invokeLater(() -> new ATMGUI(accounts).createLoginGUI());
    }
}
