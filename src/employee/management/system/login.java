package employee.management.system;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.*;

public class login extends JFrame implements ActionListener {
    JTextField tusername;
    JPasswordField tpassword;
    JButton Login, Back;

    login() {

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/LoginB.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0, 0, 600, 300);
        add(img);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 600, 300);
        panel.setOpaque(false);

        JLabel username = new JLabel("Username");
        username.setBounds(40, 20, 100, 30);
        panel.add(username);

        tusername = new JTextField();
        tusername.setBounds(150, 20, 150, 30);
        panel.add(tusername);

        JLabel password = new JLabel("Password");
        password.setBounds(40, 70, 100, 30);
        panel.add(password);

        tpassword = new JPasswordField();
        tpassword.setBounds(150, 70, 150, 30);
        panel.add(tpassword);

        Login = new JButton("LOGIN");
        Login.setBounds(150, 140, 150, 30);
        Login.setBackground(Color.BLACK);
        Login.setForeground(Color.WHITE);
        Login.addActionListener(this);
        panel.add(Login);

        Back = new JButton("BACK");
        Back.setBounds(150, 180, 150, 30);
        Back.setBackground(Color.BLACK);
        Back.setForeground(Color.WHITE);
        Back.addActionListener(this);
        panel.add(Back);

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i22 = i11.getImage().getScaledInstance(600, 400, Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel imgg = new JLabel(i33);
        imgg.setBounds(350, 10, 600, 400);
        panel.add(imgg);

        img.add(panel);

        setSize(600, 300);
        setLocation(450, 200);
        setLayout(null);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Login) {
            try{
                String username= tusername.getText();
                String password= tpassword.getText();

                conn conn= new conn();

                String query= "select * from login where username = '"+username+"' and password = '"+password+"'";
                ResultSet resultSet= conn.statement.executeQuery(query);
                if(resultSet.next()){
                    setVisible(false);
                    new Main_class();
                }else{
                    JOptionPane.showMessageDialog(null, "Invalid username or password");
                }

            }catch(Exception E){
                E.printStackTrace();
            }
        } else if (e.getSource() == Back) {
            System.exit(0); // Proper way to close
        }

    }

    public static void main(String[] args) {
        new login();
    }
}
