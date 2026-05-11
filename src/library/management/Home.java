package library.management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener {

    JButton addBook, viewBook, issueBook, returnBook, logout;

    Home() {

        setTitle("Library Dashboard");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

     
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("library/management/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 550, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(i2));
        background.setLayout(new BorderLayout());
        setContentPane(background);

      
        JPanel header = new JPanel();
        header.setBackground(new Color(33, 150, 243));
        header.setPreferredSize(new Dimension(900, 60));
        header.setLayout(new FlowLayout(FlowLayout.CENTER));

        JLabel title = new JLabel("Library Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title);

        background.add(header, BorderLayout.NORTH);

        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setOpaque(false);

       
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(500, 260));
        card.setBackground(Color.WHITE);
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

       
        addBook = createButton("Add Book");
        viewBook = createButton("View Books");
        issueBook = createButton("Issue Book");
        returnBook = createButton("Return Book");
        logout = createButton("Logout");

        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        
        gbc.gridx = 0;
        gbc.gridy = 0;
        card.add(addBook, gbc);

        gbc.gridx = 1;
        card.add(viewBook, gbc);

        // Row 2
        gbc.gridx = 0;
        gbc.gridy = 1;
        card.add(issueBook, gbc);

        gbc.gridx = 1;
        card.add(returnBook, gbc);

        
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        card.add(logout, gbc);

        mainPanel.add(card);
        background.add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    
    JButton createButton(String text) {

        JButton btn = new JButton(text);

        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setBackground(new Color(245, 245, 245));
        btn.setForeground(new Color(60, 60, 60));
        btn.setFocusPainted(false);

        btn.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

        btn.addActionListener(this);
        return btn;
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == addBook) {
            new AddBook();

        } else if (ae.getSource() == viewBook) {
            new ViewBooks();

        } else if (ae.getSource() == issueBook) {
            new IssueBook();

        } else if (ae.getSource() == returnBook) {
            new ReturnBook();

        } else if (ae.getSource() == logout) {
            setVisible(false);
            new Login();
        }
    }
}