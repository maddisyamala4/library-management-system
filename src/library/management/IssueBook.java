package library.management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class IssueBook extends JFrame implements ActionListener {

    JTextField tfbookid, tfuser, tfhall;
    JButton issueBtn, back;

    IssueBook() {

        setTitle("Issue Book");
        setLayout(null);

        JLabel heading = new JLabel("Issue Book");
        heading.setBounds(130, 20, 200, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        // ISBN
        JLabel lblbookid = new JLabel("ISBN:");
        lblbookid.setBounds(50, 70, 100, 25);
        add(lblbookid);

        tfbookid = new JTextField();
        tfbookid.setBounds(150, 70, 150, 25);
        add(tfbookid);

     
        JLabel lbluser = new JLabel("Username:");
        lbluser.setBounds(50, 110, 100, 25);
        add(lbluser);

        tfuser = new JTextField();
        tfuser.setBounds(150, 110, 150, 25);
        add(tfuser);

        
        JLabel lblhall = new JLabel("Hallticket:");
        lblhall.setBounds(50, 150, 100, 25);
        add(lblhall);

        tfhall = new JTextField();
        tfhall.setBounds(150, 150, 150, 25);
        add(tfhall);

        
        issueBtn = new JButton("Issue");
        issueBtn.setBounds(60, 200, 100, 30);
        issueBtn.addActionListener(this);
        add(issueBtn);

        back = new JButton("Back");
        back.setBounds(200, 200, 100, 30);
        back.addActionListener(this);
        add(back);

        setSize(400, 300);
        setLocation(500, 250);
        setVisible(true);
    }

   
    public void issueBook() {

        String isbn = tfbookid.getText();
        String username = tfuser.getText();
        String hall = tfhall.getText();

        if (isbn.equals("") || username.equals("") || hall.equals("")) {
            JOptionPane.showMessageDialog(null, "Please fill all fields");
            return;
        }

        try {
            Conn c = new Conn();

            
            String checkBook = "SELECT * FROM books WHERE isbn=?";
            PreparedStatement pst1 = c.c.prepareStatement(checkBook);
            pst1.setString(1, isbn);
            ResultSet rs1 = pst1.executeQuery();

            if (rs1.next()) {

                int quantity = rs1.getInt("quantity");

                if (quantity > 0) {

                    
                    String checkStudent = "SELECT * FROM student WHERE username=? AND hallticket=?";
                    PreparedStatement pst2 = c.c.prepareStatement(checkStudent);
                    pst2.setString(1, username);
                    pst2.setString(2, hall);
                    ResultSet rs2 = pst2.executeQuery();

                    if (rs2.next()) {

                        
                        String issueQuery = "INSERT INTO issue (book_id, username, hallticket, issue_date) VALUES (?, ?, ?, NOW())";
                        PreparedStatement pst3 = c.c.prepareStatement(issueQuery);

                        pst3.setString(1, isbn);
                        pst3.setString(2, username);
                        pst3.setString(3, hall);
                        pst3.executeUpdate();

                        
                        String updateQuery = "UPDATE books SET quantity = quantity - 1 WHERE isbn=?";
                        PreparedStatement pst4 = c.c.prepareStatement(updateQuery);

                        pst4.setString(1, isbn);
                        pst4.executeUpdate();

                        JOptionPane.showMessageDialog(null, "Book Issued Successfully");

                        tfbookid.setText("");
                        tfuser.setText("");
                        tfhall.setText("");

                    } else {
                        JOptionPane.showMessageDialog(null, "Student not found");
                    }

                } else {
                    JOptionPane.showMessageDialog(null, "Book Out of Stock");
                }

            } else {
                JOptionPane.showMessageDialog(null, "Book Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == issueBtn) {
            issueBook();
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new IssueBook();
    }
}