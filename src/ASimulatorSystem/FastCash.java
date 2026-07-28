package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {

    JLabel heading, background;
    JButton b100, b500, b1000, b2000, b5000, b10000, back;
    String pin;

    FastCash(String pin) {

        this.pin = pin;

        setTitle("Fast Cash");
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1000,1180,Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);

        background = new JLabel(i3);
        background.setBounds(0,0,960,1080);
        add(background);

        heading = new JLabel("SELECT WITHDRAWAL AMOUNT");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial",Font.BOLD,18));
        heading.setBounds(200,400,350,30);
        background.add(heading);

        b100 = new JButton("Rs 100");
        b500 = new JButton("Rs 500");
        b1000 = new JButton("Rs 1000");
        b2000 = new JButton("Rs 2000");
        b5000 = new JButton("Rs 5000");
        b10000 = new JButton("Rs 10000");
        back = new JButton("BACK");

        JButton[] buttons={
                b100,b500,b1000,b2000,
                b5000,b10000,back
        };

        int x1=170,x2=390,y=499;

        for(int i=0;i<buttons.length;i++){

            JButton btn=buttons[i];

            btn.setBounds((i%2==0)?x1:x2,y,150,35);

            if(btn==back){
                btn.setBounds(390,633,150,35);
                btn.setBackground(new Color(204,0,0));
            }else{
                btn.setBackground(new Color(0,102,204));
            }

            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Arial",Font.BOLD,14));
            btn.addActionListener(this);

            background.add(btn);

            if(i%2==1)
                y+=45;
        }

        setSize(960,1080);
        setLocation(500,0);
        setUndecorated(true);
        setVisible(true);

    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {

        if(ae.getSource()==back){

            dispose();
            new Transaction(pin);
            return;
        }

        try{

            String amount=((JButton)ae.getSource()).getText().substring(3).trim();

            Conn conn=new Conn();

            PreparedStatement ps=
                    conn.c.prepareStatement(
                            "SELECT * FROM bank WHERE pin=?");

            ps.setString(1,pin);

            ResultSet rs=ps.executeQuery();

            int balance=0;

            while(rs.next()){

                String type=rs.getString("type");
                int amt=Integer.parseInt(rs.getString("amount"));

                if(type.equalsIgnoreCase("Deposit")){

                    balance+=amt;

                }else if(type.equalsIgnoreCase("Withdrawl")){

                    balance-=amt;

                }

            }

            if(balance<Integer.parseInt(amount)){

                JOptionPane.showMessageDialog(this,
                        "Insufficient Balance");

                return;

            }

            PreparedStatement insert=
                    conn.c.prepareStatement(
                            "INSERT INTO bank(pin,date,type,amount) VALUES(?,?,?,?)");

            insert.setString(1,pin);
            insert.setString(2,new Date().toString());
            insert.setString(3,"Withdrawl");
            insert.setString(4,amount);

            insert.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "₹ "+amount+" Debited Successfully");

            dispose();

            new Transaction(pin);

        }

        catch(Exception e){

            e.printStackTrace();

            JOptionPane.showMessageDialog(this,
                    "Transaction Failed.");

        }

    }

    public static void main(String args[]){

        new FastCash("").setVisible(true);

    }

}