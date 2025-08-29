package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;


public class FastCash extends JFrame implements ActionListener{
    JButton hundred ,fivehundred,thousand,twothousand,fivethousand,tenthousand,exit;
    String pinnumber;
    FastCash(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);
        
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon\\atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900, 900,Image.SCALE_DEFAULT );
        ImageIcon i3= new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        JLabel text = new JLabel("SELECT WITHDRAWAL AMOUNT:");
        text.setBounds(200, 300, 700, 35);
        text.setFont(new Font("Raleway" , Font.BOLD,20));
        text.setForeground(Color.WHITE);
        image.add(text);
        
        
        hundred = new JButton("RS 100");
        hundred.setBounds(170, 415, 150, 30);
        hundred.setBackground(Color.WHITE);
        hundred.setFont(new Font("Raleway" , Font.BOLD,16));
        hundred.addActionListener(this);
        image.add(hundred);
        
        fivehundred = new JButton("RS 500");
        fivehundred.setBounds(355, 415, 157, 30);
        fivehundred.setBackground(Color.WHITE);
        fivehundred.setFont(new Font("Raleway" , Font.BOLD,16));
        fivehundred.addActionListener(this);
        image.add(fivehundred);
        
        thousand= new JButton("RS 1000");
        thousand.setBounds(170, 450, 150, 30);
        thousand.setBackground(Color.WHITE);
        thousand.setFont(new Font("Raleway" , Font.BOLD,16));
        thousand.addActionListener(this);
        image.add(thousand);
        
        twothousand = new JButton("RS 2000");
        twothousand.setBounds(355, 450, 157, 30);
        twothousand.setBackground(Color.WHITE);
        twothousand.setFont(new Font("Raleway" , Font.BOLD,16));
        twothousand.addActionListener(this);
        image.add(twothousand);
        
        fivethousand = new JButton("RS 5000");
        fivethousand.setBounds(170, 485, 150, 30);
        fivethousand.setBackground(Color.WHITE);
        fivethousand.setFont(new Font("Raleway" , Font.BOLD,16));
        fivethousand.addActionListener(this);
        image.add(fivethousand);
        
        tenthousand = new JButton("RS 10000");
        tenthousand.setBounds(355, 485, 157, 30);
        tenthousand.setBackground(Color.WHITE);
        tenthousand.setFont(new Font("Raleway" , Font.BOLD,16));
        tenthousand.addActionListener(this);
        image.add(tenthousand);
        
        exit = new JButton("BACK");
        exit.setBounds(170, 520, 150, 30);
        exit.setBackground(Color.WHITE);
        exit.setFont(new Font("Raleway" , Font.BOLD,16));
        exit.addActionListener(this);
        image.add(exit);
        
    
        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);
        
        
    }
    
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==exit){
            setVisible (false);
            new Transaction(pinnumber).setVisible(true);
        }else {
           String amount=((JButton)ae.getSource()).getText().substring(3); // here i directly took the text from the fast cash amount and then i used that text as a fast cash amount withdrawal
           Connections conn=new Connections();
           try{
               ResultSet rs= conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
               // calculate balance
               int balance =0;
               while(rs.next()){
                   if(rs.getString("type").equals("Deposite")){
                       balance += Integer.parseInt(rs.getString("amount"));
                       
                   }else{
                       balance -= Integer.parseInt(rs.getString("amount"));
                   }
               }
               
               // here i am checking the balance is sufficient or not
               if(ae.getSource() != exit && balance < Integer.parseInt(amount)){
                   JOptionPane.showMessageDialog(null, "Inufficient Balance");
                   return ;
               }
               
               Date date = new Date();
               String query = "insert into bank values ('"+pinnumber+"', '"+date+"', 'Withdrawal' ,'"+amount+"')";
               conn.s.executeUpdate(query);
               JOptionPane.showMessageDialog(null, "RS "+amount + " Debited Successfully.");
               setVisible(false);
               new Transaction(pinnumber).setVisible(true);
               
               
               
           }catch(Exception e){
               System.out.println(e);
           }
        }
    }
    
    public static void main(String[] args) {
        
        new FastCash("");
    }
}
