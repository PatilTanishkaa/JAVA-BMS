package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class BalanceEnquiry extends JFrame implements ActionListener {

    JLabel balanceLabel, background;
    JButton backButton;
    String pin;

    BalanceEnquiry(String pin) {

        this.pin = pin;

        setTitle("Balance Enquiry");
        setLayout(null);

        // ATM Background Image
        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("ASimulatorSystem/icons/atm.jpg"));

        Image i2 = i1.getImage().getScaledInstance(1000, 1180,
                Image.SCALE_SMOOTH);

        ImageIcon i3 = new ImageIcon(i2);

        background = new JLabel(i3);
        background.setBounds(0, 0, 960, 1080);
        add(background);

        // Heading
        JLabel heading = new JLabel("ACCOUNT BALANCE");
        heading.setBounds(210, 300, 300, 30);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        background.add(heading);

        // Balance Label
        balanceLabel = new JLabel();
        balanceLabel.setBounds(120, 350, 500, 40);
        balanceLabel.setForeground(Color.WHITE);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        balanceLabel.setHorizontalAlignment(JLabel.CENTER);
        background.add(balanceLabel);

        // Back Button
        backButton = new JButton("BACK");
        backButton.setBounds(390, 633, 150, 35);
        backButton.setBackground(new Color(0, 102, 204));
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setFocusPainted(false);
        backButton.addActionListener(this);
        background.add(backButton);

        // Calculate Balance
        int balance = 0;

        try {

            Conn conn = new Conn();

            String query = "SELECT * FROM bank WHERE pin=?";

            PreparedStatement ps = conn.c.prepareStatement(query);
            ps.setString(1, pin);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {

                String type = rs.getString("type");
                int amount = Integer.parseInt(rs.getString("amount"));

                if (type.equalsIgnoreCase("Deposit")) {

                    balance += amount;

                } else if (type.equalsIgnoreCase("Withdrawl")) {

                    balance -= amount;

                }

            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(this,
                    "Unable to fetch balance.");

        }

        balanceLabel.setText("Available Balance : ₹ " + balance);

        setSize(960, 1080);
        setLocation(500, 0);
        setUndecorated(true);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == backButton) {

            dispose();

            new Transaction(pin);

        }

    }

    public static void main(String[] args) {

        new BalanceEnquiry("");

    }

}