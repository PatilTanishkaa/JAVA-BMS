package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteUser extends JFrame implements ActionListener {

    JLabel title, formLabel;
    JTextField formField;
    JButton deleteBtn, backBtn;

    DeleteUser() {

        setTitle("Delete User");
        setSize(500,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        title = new JLabel("Delete User Account");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(0,102,204));
        title.setBounds(120,20,300,30);
        add(title);

        formLabel = new JLabel("Form Number");
        formLabel.setFont(new Font("Arial", Font.BOLD,16));
        formLabel.setBounds(50,90,120,30);
        add(formLabel);

        formField = new JTextField();
        formField.setBounds(180,90,220,30);
        add(formField);

        deleteBtn = new JButton("DELETE");
        deleteBtn.setBounds(90,170,120,35);
        deleteBtn.setBackground(new Color(204,0,0));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        backBtn = new JButton("BACK");
        backBtn.setBounds(250,170,120,35);
        backBtn.setBackground(new Color(0,102,204));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(this);
        add(backBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if(ae.getSource()==deleteBtn){

            String formno = formField.getText().trim();

            if(formno.isEmpty()){
                JOptionPane.showMessageDialog(this,
                        "Please enter Form Number.");
                return;
            }

            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this user?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION);

            if(option != JOptionPane.YES_OPTION){
                return;
            }

            try{

                Conn conn = new Conn();

                conn.c.setAutoCommit(false);

                // Get PIN from login table
                PreparedStatement ps =
                        conn.c.prepareStatement(
                                "SELECT pin FROM login WHERE formno=?");

                ps.setString(1, formno);

                ResultSet rs = ps.executeQuery();

                if(!rs.next()){

                    JOptionPane.showMessageDialog(this,
                            "User not found.");

                    conn.c.rollback();
                    return;
                }

                String pin = rs.getString("pin");

                // Delete Bank Transactions
                PreparedStatement p1 =
                        conn.c.prepareStatement(
                                "DELETE FROM bank WHERE pin=?");

                p1.setString(1,pin);
                p1.executeUpdate();

                // Delete Login
                PreparedStatement p2 =
                        conn.c.prepareStatement(
                                "DELETE FROM login WHERE formno=?");

                p2.setString(1,formno);
                p2.executeUpdate();

                // Delete Signup3
                PreparedStatement p3 =
                        conn.c.prepareStatement(
                                "DELETE FROM signup3 WHERE formno=?");

                p3.setString(1,formno);
                p3.executeUpdate();

                // Delete Signup2
                PreparedStatement p4 =
                        conn.c.prepareStatement(
                                "DELETE FROM signup2 WHERE formno=?");

                p4.setString(1,formno);
                p4.executeUpdate();

                // Delete Signup
                PreparedStatement p5 =
                        conn.c.prepareStatement(
                                "DELETE FROM signup WHERE formno=?");

                p5.setString(1,formno);
                p5.executeUpdate();

                conn.c.commit();

                JOptionPane.showMessageDialog(this,
                        "User deleted successfully.");

                formField.setText("");

            }catch(Exception e){

                e.printStackTrace();

                JOptionPane.showMessageDialog(this,
                        "Error while deleting user.");

            }

        }

        if(ae.getSource()==backBtn){

            dispose();
            new AdminDashboard();

        }

    }

    public static void main(String args[]){

        new DeleteUser();

    }

}