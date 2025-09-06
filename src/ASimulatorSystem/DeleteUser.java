package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteUser extends JFrame implements ActionListener {

    JTextField frnoField;
    JButton deleteBtn, backBtn;

    DeleteUser() {
        setTitle("Delete User Account");

        JLabel title = new JLabel("Delete User");
        title.setFont(new Font("Raleway", Font.BOLD, 24));
        title.setBounds(150, 30, 200, 30);
        add(title);

        JLabel cardLabel = new JLabel("Enter form Number:");
        cardLabel.setFont(new Font("Raleway", Font.PLAIN, 16));
        cardLabel.setBounds(50, 100, 200, 25);
        add(cardLabel);

        frnoField = new JTextField();
        frnoField.setFont(new Font("Raleway", Font.PLAIN, 16));
        frnoField.setBounds(220, 100, 200, 25);
        add(frnoField);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(100, 180, 100, 30);
        deleteBtn.setBackground(Color.BLACK);
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(250, 180, 100, 30);
        backBtn.setBackground(Color.GRAY);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        add(backBtn);

        setLayout(null);
        setSize(500, 300);
        setLocation(600, 300);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == deleteBtn) {
            String frno = frnoField.getText();

            if (frno.isEmpty()) {
                JOptionPane.showMessageDialog(null, "from number cannot be empty.");
                return;
            }

            try {
                Conn c = new Conn();
                String checkQuery = "SELECT * FROM users WHERE formno = '" + frno + "'";
                ResultSet rs = c.s.executeQuery(checkQuery);

                if (rs.next()) {
                    int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this account?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        String deleteQuery = "DELETE FROM users WHERE formno = '" + frno + "'";
                        c.s.executeUpdate(deleteQuery);
                        JOptionPane.showMessageDialog(null, "User deleted successfully.");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "User not found.");
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } else if (ae.getSource() == backBtn) {
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new DeleteUser();
    }
}
