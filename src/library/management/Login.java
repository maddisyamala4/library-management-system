package library.management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener {

    JButton adminBtn, studentBtn;

    Login() {

        setTitle("Library Management System");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("library/management/b1.jpg"));
        Image i2 = i1.getImage().getScaledInstance(800, 500, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel background = new JLabel(i3);
        background.setLayout(null);
        setContentPane(background);

        JPanel panel = new JPanel();
        panel.setBounds(250, 150, 300, 180);
        panel.setBackground(new Color(0, 0, 0, 150));
        panel.setLayout(null);
        background.add(panel);

        JLabel heading = new JLabel("Select Login Type");
        heading.setBounds(60, 20, 200, 30);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(heading);

        adminBtn = new JButton("Login as Admin");
        adminBtn.setBounds(70, 70, 160, 30);
        panel.add(adminBtn);

        studentBtn = new JButton("Login as Student");
        studentBtn.setBounds(70, 110, 160, 30);
        panel.add(studentBtn);

        adminBtn.addActionListener(this);
        studentBtn.addActionListener(this);

        setSize(800, 500);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == adminBtn) {
            new AdminLogin();
            setVisible(false);
        } else if (ae.getSource() == studentBtn) {
            new StudentLogin();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}