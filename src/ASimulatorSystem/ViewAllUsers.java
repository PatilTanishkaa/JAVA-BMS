package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ViewAllUsers extends JFrame {

    JTextArea textArea;

    ViewAllUsers() {
        setTitle("View All Users");
        setSize(600, 500);
        setLocationRelativeTo(null); // Center the window
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);

        // Header Panel
        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBackground(new Color(0, 102, 204));
        header.setBounds(0, 0, 600, 70);
        add(header);

        JLabel title = new JLabel("📋 Registered Users");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setBounds(180, 20, 300, 30);
        header.add(title);

        // Text area with scroll pane
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(40, 90, 500, 340);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(0, 102, 204), 2));
        add(scrollPane);

        loadUserData();
        setVisible(true);
    }

private void loadUserData() {
    try {
        Conn c = new Conn();

        String query = "SELECT u.formno, u.name, s.cardnumber, s.pin " +
                       "FROM users u JOIN signup3 s ON u.formno = s.formno";

        ResultSet rs = c.s.executeQuery(query);

        StringBuilder sb = new StringBuilder();

        sb.append(String.format("%-12s %-20s %-22s %-10s\n",
                "Form No", "Name", "Card Number", "PIN"));
        sb.append("--------------------------------------------------------------------------\n");

        while (rs.next()) {
            String formno = rs.getString("formno");
            String name = rs.getString("name");
            String cardno = rs.getString("cardnumber");
            String pin = rs.getString("pin");

            sb.append(String.format("%-12s %-20s %-22s %-10s\n",
                    formno, name, cardno, pin));
        }

        textArea.setText(sb.toString());

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null,
                "Error loading data: " + e.getMessage());
    }
}


    public static void main(String[] args) {
        new ViewAllUsers();
    }
}
