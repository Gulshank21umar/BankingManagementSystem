package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;



public class Transaction extends JFrame implements ActionListener{
    JButton deposite ,withdrawl,fastcash,ministatement,pinchange,balanceenquiry,exit;
    String pinnumber;
    Transaction(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);
        
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon\\atm.jpg"));
        Image i2=i1.getImage().getScaledInstance(900, 900,Image.SCALE_DEFAULT );
        ImageIcon i3= new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        JLabel text = new JLabel("Please select your Transaction");
        text.setBounds(200, 300, 700, 35);
        text.setFont(new Font("Raleway" , Font.BOLD,20));
        text.setForeground(Color.WHITE);
        image.add(text);
        
        
        deposite = new JButton("Deposite");
        deposite.setBounds(170, 415, 150, 30);
        deposite.setBackground(Color.WHITE);
        deposite.setFont(new Font("Raleway" , Font.BOLD,16));
        deposite.addActionListener(this);
        image.add(deposite);
        
        withdrawl = new JButton("Withdrawal");
        withdrawl.setBounds(355, 415, 157, 30);
        withdrawl.setBackground(Color.WHITE);
        withdrawl.setFont(new Font("Raleway" , Font.BOLD,16));
        withdrawl.addActionListener(this);
        image.add(withdrawl);
        
        fastcash= new JButton("Fast Cash");
        fastcash.setBounds(170, 450, 150, 30);
        fastcash.setBackground(Color.WHITE);
        fastcash.setFont(new Font("Raleway" , Font.BOLD,16));
        fastcash.addActionListener(this);
        image.add(fastcash);
        
        ministatement = new JButton("Mini Statement");
        ministatement.setBounds(355, 450, 157, 30);
        ministatement.setBackground(Color.WHITE);
        ministatement.setFont(new Font("Raleway" , Font.BOLD,16));
        ministatement.addActionListener(this);
        image.add(ministatement);
        
        pinchange = new JButton("PIN Change");
        pinchange.setBounds(170, 485, 150, 30);
        pinchange.setBackground(Color.WHITE);
        pinchange.setFont(new Font("Raleway" , Font.BOLD,16));
        pinchange.addActionListener(this);
        image.add(pinchange);
        
        balanceenquiry = new JButton("Balance Enquiry");
        balanceenquiry.setBounds(355, 485, 157, 30);
        balanceenquiry.setBackground(Color.WHITE);
        balanceenquiry.setFont(new Font("Raleway" , Font.BOLD,16));
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);
        
        exit = new JButton("Exit");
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
            System.exit(0);
        }else if(ae.getSource()== deposite){
            setVisible(false);
            new Deposite(pinnumber).setVisible(true);
        }else if(ae.getSource()== withdrawl){
            setVisible(false);
            new Withdrawal(pinnumber).setVisible(true);
        }else if(ae.getSource()==fastcash){
            setVisible(false);
            new FastCash(pinnumber).setVisible(true);
        }else if(ae.getSource()==pinchange){
             setVisible(false);
             new PinChange(pinnumber).setVisible(true);
        }else if(ae.getSource()==balanceenquiry){
            setVisible(false);
            new BalanceEnquiry(pinnumber).setVisible(true);
        }else if(ae.getSource()==ministatement){
            new MiniStatement(pinnumber).setVisible(true);
        }
    }
    
    public static void main(String[] args) {
        
        new Transaction("");
    }
}
