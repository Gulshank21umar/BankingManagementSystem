
package bankmanagementsystem;

import java.awt.Color;
import javax.swing.*;

import java.sql.*;

public class MiniStatement extends JFrame {
   String pinnumber;
    MiniStatement(String pinnumber){
        this.pinnumber=pinnumber;
        setTitle("Mini Statement");
        setLayout(null);
      
       
       JLabel mini = new JLabel();
       add(mini);
       
       JLabel bank=new JLabel("State Bank Of India");
       bank.setBounds(150, 20, 200, 20);
       add(bank);
       
       JLabel card= new JLabel();
       card.setBounds(20, 80, 300, 20);
       add(card);
       
       JLabel balance = new JLabel();
       balance.setBounds(20, 400, 300, 20);
       add(balance);
       
       try{
           
           Connections conn= new Connections();
           ResultSet rs= conn.s.executeQuery("select * from login where pin = '"+pinnumber+"'");
           while(rs.next()){
               card.setText("Card Number "+ rs.getString("cardnumber").substring(0,4)+"xxxxxxxx" + rs.getString("cardnumber").substring(12));
           }
           
       }catch(Exception e){
           System.out.println(e);
       }
       
       
       try{
           int balances =0;
           Connections conn= new Connections();
           ResultSet rs= conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
           while(rs.next()){
               mini.setText(mini.getText()+"<html>"+rs.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("amount")+"<br><br><html>");
           
               if(rs.getString("type").equals("Deposite")){
                       balances += Integer.parseInt(rs.getString("amount"));
                       
                   }else{
                       balances -= Integer.parseInt(rs.getString("amount"));
                   }
           }
           balance.setText("Your current account balance is RS: "+balances);
           
       }catch(Exception e){
           System.out.println(e);
       }
       
       mini.setBounds(20, 150,400, 200);
       
       setSize(400,600);
       setLocation(20,20);
       getContentPane().setBackground(Color.WHITE);
       setVisible(true);
    }
    
    public static void main(String[] args) {
        
        
        new MiniStatement("");
    }
}
