package library.management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentRegister extends JFrame implements ActionListener {

    JTextField tfuser, tfhall;
    JButton register, back;

    StudentRegister() {

        setTitle("Student Register");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("library/management/b2.jpg"));
        Image i2 = i1.getImage().getScaledInstance(800, 500, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(i2));
        background.setLayout(null);
        setContentPane(background);

        JPanel panel = new JPanel();
        panel.setBounds(200, 120, 400, 280);
        panel.setBackground(new Color(0, 0, 0, 150));
        panel.setLayout(null);
        background.add(panel);

        JLabel heading = new JLabel("Student Register");
        heading.setBounds(120, 20, 200, 30);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setForeground(Color.WHITE);
        panel.add(heading);

        JLabel l1 = new JLabel("Username:");
        l1.setBounds(40, 70, 120, 25);
        l1.setForeground(Color.WHITE);
        panel.add(l1);

        tfuser = new JTextField();
        tfuser.setBounds(150, 70, 180, 25);
        panel.add(tfuser);

        JLabel l2 = new JLabel("Hallticket:");
        l2.setBounds(40, 110, 120, 25);
        l2.setForeground(Color.WHITE);
        panel.add(l2);

        tfhall = new JTextField();
        tfhall.setBounds(150, 110, 180, 25);
        panel.add(tfhall);

        register = new JButton("Register");
        register.setBounds(140, 160, 120, 30);
        panel.add(register);

        back = new JButton("Back");
        back.setBounds(140, 200, 120, 30);
        panel.add(back);

        register.addActionListener(this);
        back.addActionListener(this);

        setSize(800, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == register) {

            String username = tfuser.getText();
            String hall = tfhall.getText();

            if (username.equals("") || hall.equals("")) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
                return;
            }

            try {
                Conn c = new Conn();

                // Check if user already exists
                String checkQuery = "SELECT * FROM student WHERE username=?";
                PreparedStatement pst1 = c.c.prepareStatement(checkQuery);
                pst1.setString(1, username);

                ResultSet rs = pst1.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "User already exists!");
                    return;
                }

                // Insert new user
                String query = "INSERT INTO student(username, hallticket) VALUES(?, ?)";
                PreparedStatement pst = c.c.prepareStatement(query);

                pst.setString(1, username);
                pst.setString(2, hall);

                pst.executeUpdate();

                JOptionPane.showMessageDialog(null, "Registration Successful!");

                new StudentLogin();
                setVisible(false);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        else if (ae.getSource() == back) {
            new StudentLogin();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new StudentRegister();
    }
}