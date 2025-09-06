package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomePage extends JFrame implements ActionListener {

    JButton customerLogin, adminLogin;

    public HomePage() {
        setTitle("Welcome to ATM Simulator System");
        setSize(800, 500);
        setLocation(300, 150);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel heading = new JLabel("Welcome to Swift ATM Simulator");
        heading.setFont(new Font("Raleway", Font.BOLD, 26));
        heading.setBounds(200, 30, 500, 40);
        heading.setForeground(new Color(0, 102, 204));
        add(heading);

        ImageIcon custIcon = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/customer.jpeg"));
        Image custImg = custIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel custLabel = new JLabel(new ImageIcon(custImg));
        custLabel.setBounds(150, 100, 100, 100);
        add(custLabel);

        customerLogin = new JButton("Customer Login");
        customerLogin.setBounds(130, 220, 150, 40);
        customerLogin.setBackground(new Color(0, 153, 76));
        customerLogin.setForeground(Color.WHITE);
        customerLogin.setFont(new Font("Arial", Font.BOLD, 14));
        customerLogin.setFocusPainted(false);
        customerLogin.addActionListener(this);
        add(customerLogin);

        ImageIcon adminIcon = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/admin.jpg"));
        Image adminImg = adminIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel adminLabel = new JLabel(new ImageIcon(adminImg));
        adminLabel.setBounds(500, 100, 100, 100);
        add(adminLabel);

        adminLogin = new JButton("Admin Login");
        adminLogin.setBounds(480, 220, 150, 40);
        adminLogin.setBackground(new Color(204, 0, 0));
        adminLogin.setForeground(Color.WHITE);
        adminLogin.setFont(new Font("Arial", Font.BOLD, 14));
        adminLogin.setFocusPainted(false);
        adminLogin.addActionListener(this);
        add(adminLogin);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == customerLogin) {
            setVisible(false);
            new Login();
        } else if (ae.getSource() == adminLogin) {
            setVisible(false);
            new AdminLogin();
        }
    }

    public static void main(String[] args) {
        new HomePage();
    }
}