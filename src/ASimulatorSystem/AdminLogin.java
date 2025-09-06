package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminLogin extends JFrame implements ActionListener {
    JTextField userField;
    JPasswordField passField;
    JButton loginBtn, backBtn;

    AdminLogin() {
        setTitle("Admin Login");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Left Panel (Login Area)
        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(450, 500));
        leftPanel.setLayout(null);
        leftPanel.setBackground(new Color(208, 230, 255)); // Light Blue

        // Bank Icon (Top-left)
        ImageIcon bankIcon = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/bank.png")); // Replace with your path
        Image bankImg = bankIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel iconLabel = new JLabel(new ImageIcon(bankImg));
        iconLabel.setBounds(20, 20, 80, 80);
        leftPanel.add(iconLabel);

        // Welcome Title
        JLabel title = new JLabel("WELCOME TO THE BANK");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(110, 40, 300, 30);
        leftPanel.add(title);

        // Admin Icon (centered)
        ImageIcon adminIcon = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/admin.jpg")); // Replace with your path
        Image adminImg = adminIcon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
        JLabel adminLabel = new JLabel(new ImageIcon(adminImg));
        adminLabel.setBounds(190, 100, 70, 70);
        leftPanel.add(adminLabel);

        JLabel loginText = new JLabel("ADMIN LOGIN");
        loginText.setFont(new Font("Arial", Font.BOLD, 14));
        loginText.setBounds(185, 175, 100, 20);
        leftPanel.add(loginText);

        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setBounds(80, 210, 100, 25);
        leftPanel.add(userLabel);

        userField = new JTextField();
        userField.setBounds(180, 210, 180, 25);
        leftPanel.add(userField);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passLabel.setBounds(80, 250, 100, 25);
        leftPanel.add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(180, 250, 180, 25);
        leftPanel.add(passField);

        // Buttons
        loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(100, 300, 100, 30);
        loginBtn.setBackground(new Color(0, 102, 204));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 13));
        loginBtn.addActionListener(this);
        leftPanel.add(loginBtn);

        backBtn = new JButton("BACK");
        backBtn.setBounds(220, 300, 100, 30);
        backBtn.setBackground(new Color(204, 0, 0));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setFont(new Font("Arial", Font.BOLD, 13));
        backBtn.addActionListener(this);
        leftPanel.add(backBtn);

        // Optional: Bottom Illustration
        ImageIcon handshake = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/handshake.jpg")); // Replace with your path
        Image handshakeImg = handshake.getImage().getScaledInstance(300, 100, Image.SCALE_SMOOTH);
        JLabel handLabel = new JLabel(new ImageIcon(handshakeImg));
        handLabel.setBounds(80, 350, 300, 100);
        leftPanel.add(handLabel);

        // Right Panel (Illustration)
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(208, 230, 255));
        rightPanel.setLayout(new BorderLayout());

        ImageIcon loginIllustration = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/login-illustration.jpg")); // Replace with your path
        Image loginImg = loginIllustration.getImage().getScaledInstance(450, 450, Image.SCALE_SMOOTH);
        JLabel illustrationLabel = new JLabel(new ImageIcon(loginImg));
        illustrationLabel.setHorizontalAlignment(JLabel.CENTER);
        rightPanel.add(illustrationLabel, BorderLayout.CENTER);

        // Add panels to Frame
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String username = userField.getText();
        String password = new String(passField.getPassword());

        if (ae.getSource() == loginBtn) {
            if (username.equals("admin") && password.equals("admin123")) {
                JOptionPane.showMessageDialog(null, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                setVisible(false);
                new AdminDashboard().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (ae.getSource() == backBtn) {
            setVisible(false);
            new Login().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new AdminLogin().setVisible(true);
    }
}
