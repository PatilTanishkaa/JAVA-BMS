package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomePage extends JFrame implements ActionListener {

    JButton customerLogin, adminLogin;

    HomePage() {

        setTitle("ATM Simulator System");
        setSize(900, 550);
        setLocationRelativeTo(null);   // Center window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(230, 242, 255));

        JLabel heading = new JLabel("Swift ATM Simulator System");
        heading.setBounds(180, 30, 600, 45);
        heading.setFont(new Font("Arial", Font.BOLD, 32));
        heading.setForeground(new Color(0, 51, 153));
        add(heading);

        JLabel subHeading = new JLabel("Choose your login type");
        subHeading.setBounds(320, 80, 250, 25);
        subHeading.setFont(new Font("Arial", Font.PLAIN, 18));
        add(subHeading);

        // Customer Image
        ImageIcon c1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/customer.jpeg"));
        Image i1 = c1.getImage().getScaledInstance(120,120,Image.SCALE_SMOOTH);
        JLabel customerImage = new JLabel(new ImageIcon(i1));
        customerImage.setBounds(160,150,120,120);
        add(customerImage);

        customerLogin = new JButton("Customer Login");
        customerLogin.setBounds(145,290,150,40);
        customerLogin.setBackground(new Color(34,139,34));
        customerLogin.setForeground(Color.WHITE);
        customerLogin.setFont(new Font("Arial",Font.BOLD,15));
        customerLogin.addActionListener(this);
        add(customerLogin);

        // Admin Image
        ImageIcon c2 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/admin.jpg"));
        Image i2 = c2.getImage().getScaledInstance(120,120,Image.SCALE_SMOOTH);
        JLabel adminImage = new JLabel(new ImageIcon(i2));
        adminImage.setBounds(590,150,120,120);
        add(adminImage);

        adminLogin = new JButton("Admin Login");
        adminLogin.setBounds(575,290,150,40);
        adminLogin.setBackground(new Color(178,34,34));
        adminLogin.setForeground(Color.WHITE);
        adminLogin.setFont(new Font("Arial",Font.BOLD,15));
        adminLogin.addActionListener(this);
        add(adminLogin);

        JLabel footer = new JLabel("© 2026 Swift ATM Simulator");
        footer.setBounds(330,470,250,20);
        footer.setFont(new Font("Arial",Font.ITALIC,14));
        add(footer);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if(ae.getSource()==customerLogin){
            dispose();
            new Login();
        }

        if(ae.getSource()==adminLogin){
            dispose();
            new AdminLogin();
        }
    }

    public static void main(String[] args) {
        new HomePage();
    }
}