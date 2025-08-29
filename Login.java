
package bankmanagementsystem;
import javax.swing.*;
import java.awt.*; // for image class
import java.awt.event.*;
import java.sql.*;
public class Login extends JFrame implements ActionListener {
    
    JButton login, signup, clear;
    JTextField cardTextField;
    JPasswordField pinTextField;
    
    Login(){
        setLayout(null); // default setlayout is center
        setTitle("AUTOMATED TAILER MACHINE");
        ImageIcon i1 =new ImageIcon(ClassLoader.getSystemResource("icon\\logo.jpg")); // load image
        Image i2 =i1.getImage().getScaledInstance(100,100 ,Image.SCALE_DEFAULT );
        ImageIcon i3=new ImageIcon(i2);// convert image into image icon
        JLabel label =new JLabel(i3);
        label.setBounds(70, 10, 100, 100);// image layoyt setting (custom)
        add(label);
        
        JLabel text = new JLabel("Welcome to ATM"); // add text
        text.setFont(new Font("Osward",Font.BOLD,38)); // set text size and font 
        text.setBounds(200, 40, 400, 40); // visiable text
        add(text);
       
        JLabel cardno = new JLabel("Card No:"); // add cardno
        cardno.setFont(new Font("Raleway",Font.BOLD,28)); // set text size and font 
        cardno.setBounds(120, 150, 150, 30); // visiable text
        add(cardno);
        cardTextField = new JTextField(); // add text field
        cardTextField.setBounds(300, 150, 230, 30);
        cardTextField.setFont(new Font("Arial" , Font.BOLD,14));
        add(cardTextField);
       
       
        JLabel pin = new JLabel("PIN:"); // add pin no
        pin.setFont(new Font("Raleway",Font.BOLD,28)); // set text size and font 
        pin.setBounds(120, 220, 250, 30); // visiable text
        add(pin);
        pinTextField = new JPasswordField(); // add text field
        pinTextField.setBounds(300, 220, 230, 30);
        pinTextField.setFont(new Font("Arial" , Font.BOLD,14));
        add(pinTextField);
        
        // sign in button 
        login = new JButton("SIGN IN");
        login.setBounds(300, 300, 100, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);
        
        // clear button
        clear = new JButton("CLEAR");
        clear.setBounds(430, 300, 100, 30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);
        
        // signup button
        signup = new JButton("SIGN UP");
        signup.setBounds(300, 350, 230, 30);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        add(signup);
        
        
        getContentPane().setBackground(Color.white); // background color
        setSize(800,430);
        setVisible(true); // visisable frame 
        setLocation(350,200); // for location change , by diffult location is top -left
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== clear){
            cardTextField.setText("");
            pinTextField.setText("");
        }else if(ae.getSource()==login){
            Connections co= new Connections();
            String cardnumber = cardTextField.getText();
            String pinnumber= pinTextField.getText();
            String query = "select * from login where cardnumber = '" + cardnumber + "' and pin = '" + pinnumber + "'";
            try{
                ResultSet rs =co.s.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Transaction(pinnumber).setVisible(true);
                }else {
                    JOptionPane.showMessageDialog(null, "Incorrect card number or pin");
                }
            }catch(Exception e){
                System.out.println(e);
            }

        }else if(ae.getSource()== signup){
            setVisible(false);
            new SignupOne().setVisible(true);
        }
    }
    
    public static void main(String[] args){
        new Login();
    }
}
 