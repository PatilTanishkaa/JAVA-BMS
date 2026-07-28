package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame implements ActionListener {

    JButton viewUsersBtn, deleteUserBtn, updateEmailBtn, viewTransactionsBtn, logoutBtn;

    AdminDashboard() {

        setTitle("Swift ATM - Admin Dashboard");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        // ================= HEADER =================

        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(new Color(0, 102, 204));
        header.setBounds(0, 0, 650, 80);

        JLabel title = new JLabel("Admin Dashboard");
        title.setBounds(200, 20, 300, 35);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 28));

        header.add(title);
        add(header);

        // Welcome Label

        JLabel welcome = new JLabel("Welcome Administrator");
        welcome.setBounds(215, 95, 250, 25);
        welcome.setFont(new Font("Arial", Font.BOLD, 18));
        add(welcome);

        // ================= BUTTONS =================

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 15, 15));
        panel.setBounds(170, 140, 300, 250);
        panel.setBackground(Color.WHITE);

        Font font = new Font("Arial", Font.BOLD, 16);

        viewUsersBtn = new JButton("View All Users");
        deleteUserBtn = new JButton("Delete User");
        updateEmailBtn = new JButton("Update Email");
        viewTransactionsBtn = new JButton("View Transactions");
        logoutBtn = new JButton("Logout");

        JButton[] buttons = {
                viewUsersBtn,
                deleteUserBtn,
                updateEmailBtn,
                viewTransactionsBtn,
                logoutBtn
        };

        for (JButton btn : buttons) {

            btn.setFont(font);
            btn.setBackground(new Color(230, 242, 255));
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2));

            btn.addMouseListener(new MouseAdapter() {

                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(new Color(180, 220, 255));
                }

                public void mouseExited(MouseEvent e) {
                    btn.setBackground(new Color(230, 242, 255));
                }

            });

            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel);

        // Footer

        JLabel footer = new JLabel("© 2026 Swift ATM Simulator");
        footer.setBounds(220, 430, 220, 20);
        footer.setForeground(Color.GRAY);
        add(footer);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == viewUsersBtn) {

            new ViewAllUsers();

        }

        else if (ae.getSource() == deleteUserBtn) {

            new DeleteUser();

        }

        else if (ae.getSource() == updateEmailBtn) {

            new UpdateEmail();

        }

        else if (ae.getSource() == viewTransactionsBtn) {

            new ViewTransactions();

        }

        else if (ae.getSource() == logoutBtn) {

            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (option == JOptionPane.YES_OPTION) {
                dispose();
                new AdminLogin();
            }

        }

    }

    public static void main(String[] args) {

        new AdminDashboard();

    }
}