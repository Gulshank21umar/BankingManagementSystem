
package bankmanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener {
    JTextField   panTextField , aadharTextField ;
    JRadioButton eno ,eyes,syes,sno;
    JComboBox religion,category,occuptional,education , income;
     String formno;
    SignupTwo(String formno){
        this.formno=formno;
        setLayout(null);
        setTitle("NEW APPLICATION FORM PAGE 2");
        
        JLabel additionalDetails=new JLabel("Page No.2 Additional Details");
        additionalDetails.setFont(new Font("Raleway" , Font.BOLD ,22));
        additionalDetails.setBounds(290,80,400,30);
        add(additionalDetails);
        
        JLabel name=new JLabel("Religion:");
        name.setFont(new Font("Raleway" , Font.BOLD ,20));
        name.setBounds(100,140,100,30);
        add(name);
        
        String valReligion[] ={"Hindu","Muslim" , "Sikh", "Christan", "Other"};
        religion= new JComboBox(valReligion);
        religion.setBounds(300, 140, 400, 30);
        religion.setBackground(Color.WHITE);
        add(religion);
       
        
        
        
        JLabel fname=new JLabel("Category:");
        fname.setFont(new Font("Raleway" , Font.BOLD ,20));
        fname.setBounds(100,190,200,30);
        add(fname);
        
       
        String valcategory []={"General" , "OBC" , "EBC", "SC" , "ST" , "Other"};
        category = new JComboBox(valcategory);
        category.setBounds(300, 190, 400, 30);
        category.setBackground(Color.WHITE);
        add(category);
        
        JLabel incomes=new JLabel("Income:");
        incomes.setFont(new Font("Raleway" , Font.BOLD ,20));
        incomes.setBounds(100,240,400,30);
        add(incomes);
        
        String incomecategory []={"Null" , "< 1,50,000" , "< 2,50,000", "< 5,000,00" , "upto10,000,00" };
        income = new JComboBox(incomecategory);
        income.setBounds(300, 240, 400, 30);
        income.setBackground(Color.WHITE);
        add(income);
        
        
        
 
        JLabel edu=new JLabel("Educational:");
        edu.setFont(new Font("Raleway" , Font.BOLD ,20));
        edu.setBounds(100,290,200,30);
        add(edu);
        
        
        JLabel qua=new JLabel("Qualification:");
        qua.setFont(new Font("Raleway" , Font.BOLD ,20));
        qua.setBounds(100,315,200,30);
        add(qua);
        
        String educationValue[]={"10th" , "12th" , "Diploma", "UG" , "PG" , "Others"};
        education= new JComboBox(educationValue);
        education.setBounds(300, 315, 400, 30);
        education.setBackground(Color.WHITE);
        add(education);

                
        
        JLabel occ=new JLabel("Occupation:");
        occ.setFont(new Font("Raleway" , Font.BOLD ,20));
        occ.setBounds(100,390,200,30);
        add(occ);
        
        String occupationalValue[]={"Farmer" , "Businessman" , "Teacher", "Doctor" , "Student" , "Others"};
        occuptional= new JComboBox(occupationalValue);
        occuptional.setBounds(300, 390, 400, 30);
        occuptional.setBackground(Color.WHITE);
        add(occuptional);

        
        
        JLabel pan=new JLabel("PAN Number:");
        pan.setFont(new Font("Raleway" , Font.BOLD ,20));
        pan.setBounds(100,440,200,30);
        add(pan);
        panTextField=new JTextField();
        panTextField.setBounds(300, 440, 400, 30);
        panTextField.setFont(new Font("Raleway",Font.BOLD,14));
        add(panTextField);
        

        
        JLabel aadhar=new JLabel("Aadhar Number:");
        aadhar.setFont(new Font("Raleway" , Font.BOLD ,20));
        aadhar.setBounds(100,490,200,30);
        add(aadhar);
        aadharTextField=new JTextField();
        aadharTextField.setBounds(300, 490, 400, 30);
        aadharTextField.setFont(new Font("Raleway",Font.BOLD,14));
        add(aadharTextField);
        
        
        JLabel senior=new JLabel("Senior Citizen:");
        senior.setFont(new Font("Raleway" , Font.BOLD ,20));
        senior.setBounds(100,540,200,30);
        add(senior);
        
        syes= new JRadioButton("Yes");
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);
        sno = new JRadioButton("No");
        sno.setBounds(400,540,150,30);
        sno.setBackground(Color.WHITE);
        add(sno);
        ButtonGroup seniorgroup=new ButtonGroup();
        seniorgroup.add(syes);
        seniorgroup.add(sno);
        
        JLabel ExistAc=new JLabel("Existing Account:");
        ExistAc.setFont(new Font("Raleway" , Font.BOLD ,20));
        ExistAc.setBounds(100,590,200,30);
        add(ExistAc);
        
        eyes= new JRadioButton("Yes");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        eno = new JRadioButton("No");
        eno.setBounds(400,590,150,30);
        eno.setBackground(Color.WHITE);
        add(eno);
        ButtonGroup exist=new ButtonGroup();
        exist.add(eyes);
        exist.add(eno);
        
        
        
        
       JButton next = new JButton("NEXT");
       next.setBackground(Color.BLACK);
       next.setForeground(Color.WHITE);
       next.setFont(new Font("Ralewy" , Font.BOLD,14));
       next.setBounds(620,660,80,30);
       next.addActionListener(this);
       add(next);
        
        
        getContentPane().setBackground(Color.WHITE);
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        String sreligion=""+religion.getSelectedItem();
        String scategory=""+category.getSelectedItem();
        String sincome= ""+income.getSelectedItem();
        String seducation=""+education.getSelectedItem();
        String soccuption=""+occuptional.getSelectedItem();
        String senior=null;
        if(syes.isSelected()){
            senior="yes";
        }
        else if(sno.isSelected()){
            senior="No";
        }
        String ExistAc=null;
        if(eyes.isSelected()){
            ExistAc = "Yes";
        }
        else if(eno.isSelected()){
            ExistAc="No";
        }
        
        String pan= panTextField.getText();
        String aadhar=aadharTextField.getText();
        
        try {
                Connections c=new Connections();
                String query = "insert into signupTwo values ('"+formno+"', '"+sreligion+"','"+scategory+"', '"+sincome+"', '"+seducation+"', '"+soccuption+"', '"+pan+"', '"+aadhar+"', '"+senior+"', '"+ExistAc+"')";
                c.s.executeUpdate(query);
                setVisible(false);
                new SignupThree(formno).setVisible(true);
                
        }
      
        catch(Exception e){
            System.out.println(e);
        }
    }
     
    public static void main(String[] args) {
        new SignupTwo("");
    }
}
