package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateEmail extends JFrame implements ActionListener {
    JLabel l1, l2;
    JTextField tfCardNo, tfEmail;
    JButton b1;

    UpdateEmail() {
        super("Update Email");

        l1 = new JLabel("Enter Form Number:");
        l1.setBounds(50, 50, 200, 30);
        l1.setFont(new Font("Raleway", Font.BOLD, 16));
        add(l1);

        tfCardNo = new JTextField();
        tfCardNo.setBounds(250, 50, 200, 30);
        add(tfCardNo);

        l2 = new JLabel("Enter New Email:");
        l2.setBounds(50, 100, 200, 30);
        l2.setFont(new Font("Raleway", Font.BOLD, 16));
        add(l2);

        tfEmail = new JTextField();
        tfEmail.setBounds(250, 100, 200, 30);
        add(tfEmail);

        b1 = new JButton("Update");
        b1.setBounds(180, 160, 120, 30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        add(b1);

        setLayout(null);
        setSize(500, 300);
        setLocation(500, 250);
        setVisible(true);
        getContentPane().setBackground(Color.WHITE);
    }

    public void actionPerformed(ActionEvent ae) {
        String cardno = tfCardNo.getText();
        String newEmail = tfEmail.getText();

        if (!newEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                JOptionPane.showMessageDialog(null, "Please enter a valid email address");
                return;
            }

        if (cardno.equals("") || newEmail.equals("")) {
            JOptionPane.showMessageDialog(null, "All fields are required");
        } else {
            try {
                Conn c = new Conn();
                String query = "UPDATE users SET email = '" + newEmail + "' WHERE formno = '" + cardno + "'";

                int rows = c.s.executeUpdate(query);

                if (rows > 0) {
                    JOptionPane.showMessageDialog(null, "Email updated successfully");
                } else {
                    JOptionPane.showMessageDialog(null, "Form number not found");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
    }

    public static void main(String[] args) {
        new UpdateEmail();
    }
}
