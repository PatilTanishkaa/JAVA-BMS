package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Pin extends JFrame implements ActionListener {

    JLabel heading, newPinLabel, confirmPinLabel, background;
    JPasswordField newPinField, confirmPinField;
    JButton changeBtn, backBtn;
    String pin;

    Pin(String pin) {

        this.pin = pin;

        setTitle("Change PIN");
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1000, 1180, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);

        background = new JLabel(i3);
        background.setBounds(0, 0, 960, 1080);
        add(background);

        heading = new JLabel("CHANGE YOUR PIN");
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setForeground(Color.WHITE);
        heading.setBounds(270, 330, 250, 30);
        background.add(heading);

        newPinLabel = new JLabel("New PIN:");
        newPinLabel.setForeground(Color.WHITE);
        newPinLabel.setFont(new Font("Arial", Font.BOLD, 16));
        newPinLabel.setBounds(180, 390, 150, 30);
        background.add(newPinLabel);

        confirmPinLabel = new JLabel("Re-enter PIN:");
        confirmPinLabel.setForeground(Color.WHITE);
        confirmPinLabel.setFont(new Font("Arial", Font.BOLD, 16));
        confirmPinLabel.setBounds(180, 440, 150, 30);
        background.add(confirmPinLabel);

        newPinField = new JPasswordField();
        newPinField.setFont(new Font("Arial", Font.BOLD, 20));
        newPinField.setBounds(350, 390, 180, 30);
        background.add(newPinField);

        confirmPinField = new JPasswordField();
        confirmPinField.setFont(new Font("Arial", Font.BOLD, 20));
        confirmPinField.setBounds(350, 440, 180, 30);
        background.add(confirmPinField);

        changeBtn = new JButton("CHANGE");
        changeBtn.setBounds(390, 588, 150, 35);
        changeBtn.setBackground(new Color(0, 153, 76));
        changeBtn.setForeground(Color.WHITE);
        changeBtn.setFocusPainted(false);
        changeBtn.addActionListener(this);
        background.add(changeBtn);

        backBtn = new JButton("BACK");
        backBtn.setBounds(390, 633, 150, 35);
        backBtn.setBackground(new Color(204, 0, 0));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(this);
        background.add(backBtn);

        getRootPane().setDefaultButton(changeBtn);

        setSize(960, 1080);
        setLocation(500, 0);
        setUndecorated(true);
        setVisible(true);
    }
      @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == backBtn) {
            dispose();
            new Transaction(pin);
            return;
        }

        String newPin = new String(newPinField.getPassword()).trim();
        String confirmPin = new String(confirmPinField.getPassword()).trim();

        if (newPin.isEmpty() || confirmPin.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in both PIN fields.");
            return;
        }

        if (!newPin.matches("\\d{4}")) {
            JOptionPane.showMessageDialog(this,
                    "PIN must be exactly 4 digits.");
            return;
        }

        if (!newPin.equals(confirmPin)) {
            JOptionPane.showMessageDialog(this,
                    "PINs do not match.");
            return;
        }

        try {

            Conn conn = new Conn();
            conn.c.setAutoCommit(false);

            PreparedStatement ps1 = conn.c.prepareStatement(
                    "UPDATE bank SET pin=? WHERE pin=?");
            ps1.setString(1, newPin);
            ps1.setString(2, pin);
            ps1.executeUpdate();

            PreparedStatement ps2 = conn.c.prepareStatement(
                    "UPDATE login SET pin=? WHERE pin=?");
            ps2.setString(1, newPin);
            ps2.setString(2, pin);
            ps2.executeUpdate();

            PreparedStatement ps3 = conn.c.prepareStatement(
                    "UPDATE signup3 SET pin=? WHERE pin=?");
            ps3.setString(1, newPin);
            ps3.setString(2, pin);
            ps3.executeUpdate();

            conn.c.commit();

            JOptionPane.showMessageDialog(this,
                    "PIN changed successfully.");

            dispose();
            new Transaction(newPin);

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(this,
                    "Unable to change PIN.");

        }

    }

    public static void main(String[] args) {

        new Pin("").setVisible(true);

    }

} 