package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminLogin extends JFrame implements ActionListener {

    JTextField userField;
    JPasswordField passField;
    JButton loginBtn, backBtn;
    JCheckBox showPassword;

    AdminLogin() {

        setTitle("Swift ATM Simulator - Admin Login");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // ================= LEFT PANEL =================

        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(450, 500));
        leftPanel.setLayout(null);
        leftPanel.setBackground(new Color(208, 230, 255));

        // Bank Logo
        ImageIcon bankIcon = new ImageIcon(
                ClassLoader.getSystemResource("ASimulatorSystem/icons/bank.png"));

        Image bankImg = bankIcon.getImage().getScaledInstance(80, 80,
                Image.SCALE_SMOOTH);

        JLabel logo = new JLabel(new ImageIcon(bankImg));
        logo.setBounds(20, 20, 80, 80);
        leftPanel.add(logo);

        JLabel bankName = new JLabel("Swift ATM Simulator");
        bankName.setFont(new Font("Arial", Font.BOLD, 24));
        bankName.setBounds(110, 35, 300, 30);
        leftPanel.add(bankName);

        // Admin Image
        ImageIcon adminIcon = new ImageIcon(
                ClassLoader.getSystemResource("ASimulatorSystem/icons/admin.jpg"));

        Image adminImg = adminIcon.getImage().getScaledInstance(80, 80,
                Image.SCALE_SMOOTH);

        JLabel adminImage = new JLabel(new ImageIcon(adminImg));
        adminImage.setBounds(185, 110, 80, 80);
        leftPanel.add(adminImage);

        JLabel loginLabel = new JLabel("ADMIN LOGIN");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 18));
        loginLabel.setBounds(165, 195, 150, 25);
        leftPanel.add(loginLabel);

        // Username
        JLabel user = new JLabel("Username");
        user.setBounds(70, 240, 100, 25);
        user.setFont(new Font("Arial", Font.BOLD, 15));
        leftPanel.add(user);

        userField = new JTextField();
        userField.setBounds(180, 240, 180, 30);
        leftPanel.add(userField);

        // Password
        JLabel pass = new JLabel("Password");
        pass.setBounds(70, 285, 100, 25);
        pass.setFont(new Font("Arial", Font.BOLD, 15));
        leftPanel.add(pass);

        passField = new JPasswordField();
        passField.setBounds(180, 285, 180, 30);
        leftPanel.add(passField);

        // Show Password
        showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(180, 320, 150, 20);
        showPassword.setBackground(new Color(208,230,255));

        showPassword.addActionListener(e -> {
            if(showPassword.isSelected())
                passField.setEchoChar((char)0);
            else
                passField.setEchoChar('•');
        });

        leftPanel.add(showPassword);

        // Buttons

        loginBtn = new JButton("LOGIN");
        backBtn = new JButton("BACK");

        loginBtn.setBounds(90, 360, 120, 35);
        backBtn.setBounds(240, 360, 120, 35);

        loginBtn.setBackground(new Color(0,102,204));
        loginBtn.setForeground(Color.WHITE);

        backBtn.setBackground(new Color(204,0,0));
        backBtn.setForeground(Color.WHITE);

        loginBtn.setFocusPainted(false);
        backBtn.setFocusPainted(false);

        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));

        loginBtn.addActionListener(this);
        backBtn.addActionListener(this);

        leftPanel.add(loginBtn);
        leftPanel.add(backBtn);

        // Enter key
        getRootPane().setDefaultButton(loginBtn);

        // ================= RIGHT PANEL =================

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(Color.WHITE);

        ImageIcon img = new ImageIcon(
                ClassLoader.getSystemResource(
                        "ASimulatorSystem/icons/login-illustration.jpg"));

        Image image = img.getImage().getScaledInstance(430, 430,
                Image.SCALE_SMOOTH);

        JLabel pic = new JLabel(new ImageIcon(image));
        pic.setHorizontalAlignment(JLabel.CENTER);

        rightPanel.add(pic, BorderLayout.CENTER);

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if(ae.getSource()==loginBtn){

            String username = userField.getText().trim();
            String password = String.valueOf(passField.getPassword());

            if(username.isEmpty() || password.isEmpty()){

                JOptionPane.showMessageDialog(this,
                        "Please enter Username and Password.");

                return;
            }

            try{

                Conn conn = new Conn();

                String query =
                        "SELECT * FROM admin WHERE username=? AND password=?";

                PreparedStatement ps =
                        conn.c.prepareStatement(query);

                ps.setString(1, username);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();
                if(rs.next()){
                    JOptionPane.showMessageDialog(this,
                            "Login Successful!");
                    dispose();
                    new AdminDashboard();
                }else{
                    JOptionPane.showMessageDialog(this,
                            "Invalid Username or Password");
                    passField.setText("");
                }
            }catch(Exception e){
                e.printStackTrace();
                JOptionPane.showMessageDialog(this,
                        "Database Connection Failed");
            }
        }
        if(ae.getSource()==backBtn){
            dispose();
            new HomePage();
        }
    }
    public static void main(String args[]){
        new AdminLogin();
    }
}