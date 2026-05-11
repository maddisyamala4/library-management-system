package library.management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminLogin extends JFrame implements ActionListener {

    JTextField tfuser;
    JPasswordField tfpass;
    JButton login, back;

    AdminLogin() {

        setTitle("Admin Login");

        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("library/management/b2.jpg"));
        Image i2 = i1.getImage().getScaledInstance(800, 500, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(i2));
        background.setLayout(null);
        setContentPane(background);

      
        JPanel panel = new JPanel();
        panel.setBounds(200, 120, 400, 250);
        panel.setBackground(new Color(0, 0, 0, 150));
        panel.setLayout(null);
        background.add(panel);

     
        JLabel heading = new JLabel("Admin Login");
        heading.setBounds(130, 20, 200, 30);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setForeground(Color.WHITE);
        panel.add(heading);

       
        JLabel l1 = new JLabel("Username:");
        l1.setBounds(40, 70, 100, 25);
        l1.setForeground(Color.WHITE);
        panel.add(l1);

        tfuser = new JTextField();
        tfuser.setBounds(150, 70, 180, 25);
        panel.add(tfuser);

        
        JLabel l2 = new JLabel("Password:");
        l2.setBounds(40, 110, 100, 25);
        l2.setForeground(Color.WHITE);
        panel.add(l2);

        tfpass = new JPasswordField();
        tfpass.setBounds(150, 110, 180, 25);
        panel.add(tfpass);

    
        login = new JButton("Login");
        login.setBounds(80, 170, 100, 30);
        panel.add(login);

        back = new JButton("Back");
        back.setBounds(200, 170, 100, 30);
        panel.add(back);

        login.addActionListener(this);
        back.addActionListener(this);

       
        setSize(800, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == login) {

            String username = tfuser.getText();
            String password = new String(tfpass.getPassword());

            try {
                Conn c = new Conn();

                String query = "SELECT * FROM users WHERE username=? AND password=? AND role='admin'";
                PreparedStatement pst = c.c.prepareStatement(query);

                pst.setString(1, username);
                pst.setString(2, password);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "Admin Login Successful");
                    setVisible(false);
                    new Home();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Admin Credentials");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        else if (ae.getSource() == back) {
            new Login();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AdminLogin();
    }
}