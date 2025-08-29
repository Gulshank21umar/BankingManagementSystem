package bankmanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;   // for ResultSet
import java.util.*;

public class Withdrawal extends JFrame implements ActionListener{
     
    JTextField amount;
    JButton back , withdraw;
    String pinnumber;
    
    Withdrawal(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);
        
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon\\atm.jpg"));
        Image i2= i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        JLabel text = new JLabel("Enter the amount you want to Withdraw");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("Raleway" ,Font.BOLD,16));
        text.setBounds(190, 300, 400, 20);
        image.add(text);
        
        amount = new JTextField();
        amount.setFont(new Font("Raleway" , Font.BOLD,14));
        amount.setBounds(190, 340, 300, 30);
        amount.setBackground(Color.WHITE);
        image.add(amount);
        
        withdraw = new JButton("Withdraw");
        withdraw.setBounds(355,485, 150, 30);
        withdraw.setBackground(Color.WHITE);
        withdraw.setFont(new Font("Raleway" , Font.BOLD,16));
        withdraw.addActionListener(this);
        image.add(withdraw);
        
        back = new JButton("Back");
        back.setBounds(355,520, 150, 30);
        back.setBackground(Color.WHITE);
        back.setFont(new Font("Raleway" , Font.BOLD,16));
        back.addActionListener(this);
        image.add(back);
        
        setSize(900,900);
        setLocation(300,0);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
       if(ae.getSource()== withdraw){
           String number = amount.getText().trim();  // trim spaces
           Date date = new Date();

           if(number.equals("")){
               JOptionPane.showMessageDialog(null,"Enter Withdrawal amount");
           } else {
               try{
                   Connections conn = new Connections();

                   // Step 1: Calculate current balance
                   ResultSet rs = conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
                   int balance = 0;
                   while(rs.next()){
                       String ttype = rs.getString("type").trim();  // remove extra spaces
                       int amt = Integer.parseInt(rs.getString("amount").trim());
                       
                       if(ttype.equalsIgnoreCase("Deposit")){
                           balance += amt;
                       } else {
                           balance -= amt;
                       }
                   }

                   // Debugging line (you can remove later)
                   System.out.println("DEBUG -> Current Balance = " + balance);

                   // Step 2: Check if balance is sufficient
                   int enteredAmount = Integer.parseInt(number);
                   if(balance < enteredAmount){
                       JOptionPane.showMessageDialog(null,"Insufficient Balance");
                       return; // stop, do not insert
                   }

                   // Step 3: Insert withdrawal transaction
                   String query ="insert into bank values('"+pinnumber+"' , '"+date+"' , 'Withdrawal' , '"+number+"')";
                   conn.s.executeUpdate(query);

                   JOptionPane.showMessageDialog(null, "Rs " + number + " Withdrawn Successfully");
                   setVisible(false);
                   new Transaction(pinnumber).setVisible(true);
               
               } catch(Exception e){
                   System.out.println(e);
               }
           }
       } else if(ae.getSource()== back){
           setVisible(false);
           new Transaction(pinnumber).setVisible(true);
       }
    }
    
    public static void main(String[] args) {
        new Withdrawal("");
    }
}
