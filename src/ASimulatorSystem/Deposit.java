package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {

    JLabel l1, background;
    JTextField amountField;
    JButton depositBtn, backBtn;
    String pin;

    Deposit(String pin) {

        this.pin = pin;

        setTitle("Deposit");
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1000, 1180, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);

        background = new JLabel(i3);
        background.setBounds(0, 0, 960, 1080);
        add(background);

        l1 = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(170, 350, 420, 35);
        background.add(l1);

        amountField = new JTextField();
        amountField.setFont(new Font("Arial", Font.BOLD, 20));
        amountField.setBounds(190, 420, 320, 30);
        background.add(amountField);

        depositBtn = new JButton("DEPOSIT");
        depositBtn.setBounds(390, 588, 150, 35);
        depositBtn.setBackground(new Color(0, 153, 76));
        depositBtn.setForeground(Color.WHITE);
        depositBtn.setFocusPainted(false);
        depositBtn.setFont(new Font("Arial", Font.BOLD, 14));
        depositBtn.addActionListener(this);
        background.add(depositBtn);

        backBtn = new JButton("BACK");
        backBtn.setBounds(390, 633, 150, 35);
        backBtn.setBackground(new Color(204, 0, 0));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.addActionListener(this);
        background.add(backBtn);

        getRootPane().setDefaultButton(depositBtn);

        setSize(960, 1080);
        setLocation(500, 0);
        setUndecorated(true);
        setVisible(true);
    }
        @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == backBtn) {

            dispose();
            new Transaction(pin);
            return;
        }

        if (ae.getSource() == depositBtn) {

            String amount = amountField.getText().trim();

            if (amount.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please enter the deposit amount.");
                return;
            }

            try {

                int amt = Integer.parseInt(amount);

                if (amt <= 0) {

                    JOptionPane.showMessageDialog(this,
                            "Amount must be greater than zero.");
                    return;
                }

                Date date = new Date();

                Conn conn = new Conn();

                String query =
                        "INSERT INTO bank(pin,date,type,amount) VALUES(?,?,?,?)";

                PreparedStatement ps = conn.c.prepareStatement(query);

                ps.setString(1, pin);
                ps.setString(2, date.toString());
                ps.setString(3, "Deposit");
                ps.setString(4, amount);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "₹ " + amount + " deposited successfully.");

                dispose();
                new Transaction(pin);

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Please enter a valid numeric amount.");

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(this,
                        "Unable to complete deposit.");

            }

        }

    }

    public static void main(String[] args) {

        new Deposit("").setVisible(true);

    }

}