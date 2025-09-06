package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame implements ActionListener {
    JButton viewUsersBtn, deleteUserBtn, updateEmailBtn, viewTransactionsBtn, logoutBtn;

    AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(600, 450);
        setLocationRelativeTo(null); // Center the frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Header Panel
        JPanel header = new JPanel();
        header.setBackground(new Color(0, 102, 204));
        header.setBounds(0, 0, 600, 70);
        header.setLayout(null);

        JLabel heading = new JLabel("Admin Dashboard");
        heading.setFont(new Font("SansSerif", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        heading.setBounds(200, 15, 300, 40);
        header.add(heading);
        add(header);

        // Button Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 15, 15));
        panel.setBounds(150, 100, 300, 250);
        panel.setBackground(Color.WHITE);

        Font btnFont = new Font("SansSerif", Font.PLAIN, 16);

        viewUsersBtn = new JButton("👥 View All Users");
        deleteUserBtn = new JButton("🗑️ Delete User");
        updateEmailBtn = new JButton("✉️ Update Email");
        viewTransactionsBtn = new JButton("💳 View Transactions");
        logoutBtn = new JButton("🚪 Logout");

        JButton[] buttons = {viewUsersBtn, deleteUserBtn, updateEmailBtn, viewTransactionsBtn, logoutBtn};

        for (JButton btn : buttons) {
            btn.setFont(btnFont);
            btn.setBackground(new Color(224, 242, 255));
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            panel.add(btn);
            btn.addActionListener(this);
        }

        add(panel);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == viewUsersBtn) {
            new ViewAllUsers();
        } else if (ae.getSource() == deleteUserBtn) {
            new DeleteUser();
        } else if (ae.getSource() == updateEmailBtn) {
            new UpdateEmail();
        } else if (ae.getSource() == viewTransactionsBtn) {
            new ViewTransactions();
        } else if (ae.getSource() == logoutBtn) {
            setVisible(false);
            new AdminLogin();
        }
    }

    public static void main(String[] args) {
        new AdminDashboard();
    }
}
