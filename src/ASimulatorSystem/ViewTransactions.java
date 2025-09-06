package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ViewTransactions extends JFrame {
    JTable table;
    String[] columnNames = {"Pin", "Date", "Type", "Amount"};
    String[][] data = new String[20][4]; // 4 columns, not 5
//create table bank(pin varchar(10), date varchar(50), type varchar(20), amount varchar(20));

    ViewTransactions() {
        super("All Transactions");
        int i = 0;
        try {
            Conn c1 = new Conn();
            String q = "SELECT * FROM bank";  // Adjust table name if needed
            ResultSet rs = c1.s.executeQuery(q);

            while (rs.next() && i < 20) {
                data[i][0] = rs.getString("pin");
                data[i][1] = rs.getString("date");
                data[i][2] = rs.getString("type");
                data[i][3] = rs.getString("amount");

                i++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable(data, columnNames);
        JScrollPane sp = new JScrollPane(table);

        add(sp);
        setSize(700, 400);
        setLocation(500, 200);
        setVisible(true);
    }
    public static void main(String[] args) {
        new ViewTransactions();
    }
}
