
package bankmanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignupThree extends JFrame implements ActionListener{
    JRadioButton r1 ,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton submit , cancel;
    String formno;
    SignupThree(String formno){
        this.formno=formno;
        setLayout(null);
        
        JLabel l1= new JLabel("Page 3 : Account Details");
        l1.setFont(new Font("Raleay", Font.BOLD , 22));
        l1.setBounds(280, 40, 400, 40);
        add(l1);
        
        JLabel type= new JLabel("Account Type");
        type.setFont(new Font("Raleay", Font.BOLD , 22));
        type.setBounds(100, 140, 200, 30);
        add(type);
        
        r1= new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway" , Font.BOLD,16));
        r1.setBackground(Color.WHITE);
        r1.setBounds(100, 180, 150, 20);
        add(r1);
        
        r2= new JRadioButton("Fixed Deposite Account");
        r2.setFont(new Font("Raleway" , Font.BOLD,16));
        r2.setBackground(Color.WHITE);
        r2.setBounds(350, 180, 250, 20);
        add(r2);
        
        r3= new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway" , Font.BOLD,16));
        r3.setBackground(Color.WHITE);
        r3.setBounds(100, 220, 200, 20);
        add(r3);
        
        r4= new JRadioButton("Reccuring Deposite Account");
        r4.setFont(new Font("Raleway" , Font.BOLD,16));
        r4.setBackground(Color.WHITE);
        r4.setBounds(350, 220, 250, 20);
        add(r4);
        
        ButtonGroup groupaccount = new ButtonGroup();
        groupaccount.add(r1);
        groupaccount.add(r2);
        groupaccount.add(r3);
        groupaccount.add(r4);
          
        
        JLabel card= new JLabel("Card Number");
        card.setFont(new Font("Raleay", Font.BOLD , 22));
        card.setBounds(100, 300, 200, 30);
        add(card);
        

        JLabel number= new JLabel("xxxx-xxxx-xxxx-4141");
        number.setFont(new Font("Raleay", Font.BOLD , 22));
        number.setBounds(330, 300, 300, 30);
        add(number);
        
        JLabel cardDetails= new JLabel("This is your 16 Digit card Number");
        cardDetails.setFont(new Font("Raleay", Font.BOLD , 12));
        cardDetails.setBounds(100, 330, 370, 20);
        add(cardDetails);
        

        JLabel pin= new JLabel("PIN: ");
        pin.setFont(new Font("Raleay", Font.BOLD , 22));
        pin.setBounds(100, 370, 200, 30);
        add(pin);
        
        JLabel pinDetails= new JLabel("This is your 4 Digit pin Number");
        pinDetails.setFont(new Font("Raleay", Font.BOLD , 12));
        pinDetails.setBounds(100, 400, 370, 20);
        add(pinDetails);
        
        
        JLabel pinnumber= new JLabel("xxxx");
        pinnumber.setFont(new Font("Raleay", Font.BOLD , 22));
        pinnumber.setBounds(330, 370, 300, 30);
        add(pinnumber);
        
        JLabel services= new JLabel("Services Required: ");
        services.setFont(new Font("Raleay", Font.BOLD , 22));
        services.setBounds(100, 450, 300, 30);
        add(services);
        
        c1= new JCheckBox("ATM CARD");
        c1.setBackground(Color.WHITE);
        c1.setFont(new Font("Raleay", Font.BOLD , 16));
        c1.setBounds(100,500,150,20);
        add(c1);
        
        c2= new JCheckBox("Internet Banking");
        c2.setBackground(Color.WHITE);
        c2.setFont(new Font("Raleay", Font.BOLD , 16));
        c2.setBounds(300,500,200,20);
        add(c2);
        
        c3= new JCheckBox("Mobile Banking");
        c3.setBackground(Color.WHITE);
        c3.setFont(new Font("Raleay", Font.BOLD , 16));
        c3.setBounds(100,550,150,20);
        add(c3);
        
        c4= new JCheckBox("Email & SMS Alerts");
        c4.setBackground(Color.WHITE);
        c4.setFont(new Font("Raleay", Font.BOLD , 16));
        c4.setBounds(300,550,200,20);
        add(c4);
        
        c5= new JCheckBox("Cheque Book");
        c5.setBackground(Color.WHITE);
        c5.setFont(new Font("Raleay", Font.BOLD , 16));
        c5.setBounds(100,600,150,20);
        add(c5);
        
        c6= new JCheckBox("Estatement");
        c6.setBackground(Color.WHITE);
        c6.setFont(new Font("Raleay", Font.BOLD , 16));
        c6.setBounds(300,600,200,20);
        add(c6);
        
        c7= new JCheckBox("Above entered all details are correct ");
        c7.setBackground(Color.WHITE);
        c7.setFont(new Font("Raleay", Font.BOLD , 16));
        c7.setBounds(100,650,350,20);
        add(c7);
        
        submit = new JButton("Submit");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Raleway" , Font.BOLD,14));
        submit.setBounds(300,720,100, 30);
        submit.addActionListener(this);
        add(submit);
        
        
        cancel = new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Raleway" , Font.BOLD,14));
        cancel.setBounds(450,720,100, 30);
        cancel.addActionListener(this);
        add(cancel);
        
        getContentPane().setBackground(Color.WHITE); // for changing the page background
        
        
        setSize(850,820);
        setLocation(350,0); 
        setVisible(true);
        
    }
    
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== submit){
            String accountType=null;
            if(r1.isSelected()){
                accountType ="Saving Account";
            }else if(r2.isSelected()){
                accountType="Fixed Deposite Account";
            }else if(r3.isSelected()){
                accountType="Current Account";
            }else if(r4.isSelected()){
                accountType ="Reccuring Deposite Account";
            }
            
            Random random= new Random();
            String cardnumber= ""+ Math.abs((random.nextLong() % 90000000L) + 5040936000000000L);
            String pinnumber = String.format("%04d", random.nextInt(10000));

            
            String facility="";
            if(c1.isSelected()){
                facility = facility+" ATM Card";
            }else if(c2.isSelected()){
                facility= facility +" Internet Banking";
            }else if(c3.isSelected()){
                facility= facility +" Mobile Banking";
            }else if(c4.isSelected()){
                facility= facility + " Email & SMS Alerts";
            }else if(c5.isSelected()){
                facility= facility + " Cheque Book";
            }else if(c6.isSelected()){
                facility= facility + " Estatement";
            }else if(c7.isSelected()){
                facility= facility + " Above entered all details are correct ";
            }
            
            try{
                
                if(accountType.equals("")){
                    JOptionPane.showMessageDialog(null, "Account Type is Required");
                }
                else {
                    Connections conn= new Connections();
                    String query1 = "insert into SignupThree values ('"+formno+"' , '"+accountType+"' , '"+cardnumber+"' , '"+pinnumber+"' ,'"+facility+"')";
                    String query2 = "insert into login values ('"+formno+"' ,'"+cardnumber+"' ,'"+pinnumber+"')";
                    conn.s.executeUpdate(query1);
                     conn.s.executeUpdate(query2);
                    JOptionPane.showMessageDialog(null,"card number "+ cardnumber+"\n pin " + pinnumber);
                
                    setVisible(false);
                    new Deposite(pinnumber).setVisible(true);
                
                }
                
            }catch(Exception e){
                System.out.println(e);
            }
        }
        
        else if(ae.getSource()==cancel){
            setVisible(false);
            new Login().setVisible(rootPaneCheckingEnabled);
        }
    }
    
    public static void main(String[] args) {
        
        new SignupThree("");
    }
    
}

 