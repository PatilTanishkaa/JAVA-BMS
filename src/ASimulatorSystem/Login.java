package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JLabel l1, l2, l3;
    JTextField tf1;
    JPasswordField pf2;
    JButton b1, b2, b3;
    JCheckBox showPin;

    Login() {

        setTitle("ATM Simulator System");
        setSize(800, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Logo
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(i2));
        logo.setBounds(70, 10, 100, 100);
        add(logo);

        // Heading
        l1 = new JLabel("WELCOME TO ATM");
        l1.setFont(new Font("Raleway", Font.BOLD, 36));
        l1.setBounds(180, 40, 450, 40);
        l1.setForeground(new Color(0, 102, 204));
        add(l1);

        // Card Number
        l2 = new JLabel("Card Number");
        l2.setFont(new Font("Arial", Font.BOLD, 24));
        l2.setBounds(120, 150, 180, 30);
        add(l2);

        tf1 = new JTextField();
        tf1.setBounds(300, 150, 250, 35);
        tf1.setFont(new Font("Arial", Font.PLAIN, 16));
        add(tf1);

        // PIN
        l3 = new JLabel("PIN");
        l3.setFont(new Font("Arial", Font.BOLD, 24));
        l3.setBounds(120, 220, 180, 30);
        add(l3);

        pf2 = new JPasswordField();
        pf2.setBounds(300, 220, 250, 35);
        pf2.setFont(new Font("Arial", Font.PLAIN, 16));
        add(pf2);

        // Show PIN Checkbox
        showPin = new JCheckBox("Show PIN");
        showPin.setBounds(300, 260, 120, 20);
        showPin.setBackground(Color.WHITE);

        showPin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (showPin.isSelected()) {
                    pf2.setEchoChar((char) 0);
                } else {
                    pf2.setEchoChar('•');
                }
            }
        });

        add(showPin);

        // Buttons
        b1 = new JButton("SIGN IN");
        b2 = new JButton("CLEAR");
        b3 = new JButton("SIGN UP");

        b1.setBounds(300, 300, 110, 35);
        b2.setBounds(440, 300, 110, 35);
        b3.setBounds(300, 355, 250, 35);

        Font buttonFont = new Font("Arial", Font.BOLD, 14);

        b1.setFont(buttonFont);
        b2.setFont(buttonFont);
        b3.setFont(buttonFont);

        b1.setBackground(new Color(0, 102, 204));
        b2.setBackground(Color.GRAY);
        b3.setBackground(new Color(0, 153, 76));

        b1.setForeground(Color.WHITE);
        b2.setForeground(Color.WHITE);
        b3.setForeground(Color.WHITE);

        b1.setFocusPainted(false);
        b2.setFocusPainted(false);
        b3.setFocusPainted(false);

        add(b1);
        add(b2);
        add(b3);

        // Button Actions
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        // Press Enter = Login
        getRootPane().setDefaultButton(b1);

        getContentPane().setBackground(Color.WHITE);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == b1) {

            String cardno = tf1.getText().trim();
            String pin = String.valueOf(pf2.getPassword());

            if (cardno.isEmpty() || pin.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter Card Number and PIN");
                return;
            }

            try {

                Conn c1 = new Conn();

                String query = "select * from login where cardnumber='" + cardno + "' and pin='" + pin + "'";

                ResultSet rs = c1.s.executeQuery(query);

                if (rs.next()) {

                    dispose();
                    new Transaction(pin).setVisible(true);

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Incorrect Card Number or PIN");

                    pf2.setText("");

                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                        "Database Connection Error");
                e.printStackTrace();
            }

        }

        else if (ae.getSource() == b2) {

            tf1.setText("");
            pf2.setText("");

        }

        else if (ae.getSource() == b3) {

            dispose();
            new Signup().setVisible(true);

        }

    }

    public static void main(String[] args) {
        new Login();
    }
}