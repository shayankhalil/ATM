/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project2;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ATMGUI{
    private JFrame frame;
    private JTextField accountField;
    private JPasswordField pinField;
    private Account currentAccount;
    private ArrayList<Account> accounts;

    
    public ATMGUI(ArrayList<Account> accounts){
        this.accounts = accounts;
    }

    public void createLoginGUI(){
        frame = new JFrame("ATM Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        JLabel accLabel = new JLabel("   Account Number:");
        JLabel pinLabel = new JLabel("   PIN:");

        accountField = new JTextField(10);
        pinField = new JPasswordField(10);
        accountField = new JTextField(10);
        pinField = new JPasswordField(10);


        accountField.setFont(new Font("Arial", Font.PLAIN, 18));
        pinField.setFont(new Font("Arial", Font.PLAIN, 18));


        accountField.setPreferredSize(new Dimension(200, 30));
        pinField.setPreferredSize(new Dimension(200, 30));

        
        accLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        pinLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));


        JButton loginButton = new JButton("Login");

        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.add(accLabel);
        panel.add(accountField);
        panel.add(pinLabel);
        panel.add(pinField);
        panel.add(new JLabel());
        panel.add(loginButton);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        loginButton.addActionListener(e -> authenticate());
    }

    private void authenticate(){
        String accNum = accountField.getText();
        String pin = new String(pinField.getPassword());

        for (int i = 0; i < accounts.size(); i++) {
            Account acc = accounts.get(i);
            if (acc.getAccountNumber().equals(accNum) && acc.validatePIN(pin)) {
                currentAccount = acc;
                showMainMenu();
                return;
            }
        }
        JOptionPane.showMessageDialog(frame, "Invalid account number or PIN.");
    }

    private void showMainMenu(){
        frame.getContentPane().removeAll();

        JButton balanceBtn = new JButton("Check Balance");
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton logoutBtn = new JButton("Logout");

        balanceBtn.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Your Balance: Rs " + currentAccount.getBalance()));

        depositBtn.addActionListener(e -> {
            String amountStr = JOptionPane.showInputDialog(frame, "Enter amount to deposit:");
            if(amountStr != null && !amountStr.isEmpty()){
                try{
                    double amount = Double.parseDouble(amountStr);
                    new Deposit(amount).execute(currentAccount);
                } catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(frame, "Invalid amount.");
                }
            }
        });

        withdrawBtn.addActionListener(e ->{
            String amountStr = JOptionPane.showInputDialog(frame, "Enter amount to withdraw:");
            if (amountStr != null && !amountStr.isEmpty()){
                try {
                    double amount = Double.parseDouble(amountStr);
                    new Withdrawal(amount).execute(currentAccount);
                } catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(frame, "Invalid amount.");
                }
            }
        });

        logoutBtn.addActionListener(e ->{
            currentAccount = null;
            frame.dispose();
            createLoginGUI();
        });

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.add(balanceBtn);
        panel.add(depositBtn);
        panel.add(withdrawBtn);
        panel.add(logoutBtn);

        frame.add(panel);
        frame.revalidate();
        frame.repaint();
        frame.setSize(300, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
