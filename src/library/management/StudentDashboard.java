package library.management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentDashboard extends JFrame implements ActionListener {

    JButton viewBooks, myBooks, logout;
    String username, hallticket;

    StudentDashboard(String username, String hallticket) {

        this.username = username;
        this.hallticket = hallticket;

        setTitle("Student Dashboard");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

       
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("library/management/bg.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 550, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(i2));
        background.setLayout(new BorderLayout());
        setContentPane(background);

        
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(33, 150, 243));
        header.setPreferredSize(new Dimension(900, 70));

        JLabel title = new JLabel("Welcome, " + username + " 🎓");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 0));

        header.add(title, BorderLayout.WEST);
        background.add(header, BorderLayout.NORTH);

      
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setOpaque(false);

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(450, 260));
        card.setBackground(new Color(255, 255, 255, 230));
        card.setLayout(new GridLayout(3, 1, 15, 15));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        viewBooks = new JButton("📚 View Books");
        myBooks = new JButton("📖 My Books");
        logout = new JButton("🚪 Logout");

        viewBooks.addActionListener(this);
        myBooks.addActionListener(this);
        logout.addActionListener(this);

        card.add(viewBooks);
        card.add(myBooks);
        card.add(logout);

        mainPanel.add(card);
        background.add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == viewBooks) {
            new ViewBooks();

        } else if (ae.getSource() == myBooks) {
            new MyBooks(username, hallticket);

        } else if (ae.getSource() == logout) {
            setVisible(false);
            new StudentLogin();
        }
    }

    public static void main(String[] args) {
        new StudentDashboard("demoUser", "HT01");
    }
}