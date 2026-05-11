package library.management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ReturnBook extends JFrame implements ActionListener {

    JTextField tfbookid, tfuser, tfhall;
    JButton returnBtn, back;

    ReturnBook() {

        setTitle("Return Book");
        setLayout(null);

        JLabel heading = new JLabel("Return Book");
        heading.setBounds(130, 20, 200, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

      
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

    
        returnBtn = new JButton("Return");
        returnBtn.setBounds(60, 200, 100, 30);
        returnBtn.setBackground(Color.BLACK);
        returnBtn.setForeground(Color.WHITE);
        returnBtn.addActionListener(this);
        add(returnBtn);

        back = new JButton("Back");
        back.setBounds(200, 200, 100, 30);
        back.setBackground(Color.GRAY);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setSize(400, 300);
        setLocation(500, 250);
        setVisible(true);
    }

    
    public void returnBook() {

        String isbn = tfbookid.getText();
        String username = tfuser.getText();
        String hall = tfhall.getText();

        if (isbn.equals("") || username.equals("") || hall.equals("")) {
            JOptionPane.showMessageDialog(null, "Please fill all fields");
            return;
        }

        try {
            Conn c = new Conn();

            
            String checkQuery = "SELECT * FROM issue WHERE book_id=? AND username=? AND hallticket=? AND return_date IS NULL";
            PreparedStatement pst = c.c.prepareStatement(checkQuery);

            pst.setString(1, isbn);
            pst.setString(2, username);
            pst.setString(3, hall);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                
                Date issueDate = rs.getDate("issue_date");
                Date today = new Date(System.currentTimeMillis());

                long diff = today.getTime() - issueDate.getTime();
                long days = diff / (1000 * 60 * 60 * 24);

                int fine = 0;

                if (days > 30) {
                    fine = (int) ((days - 30) * 2); // ₹2 per day
                }

                // ✅ Update return
                String returnQuery = "UPDATE issue SET return_date=NOW(), fine=? WHERE book_id=? AND username=? AND hallticket=? AND return_date IS NULL";
                PreparedStatement pst2 = c.c.prepareStatement(returnQuery);

                pst2.setInt(1, fine);
                pst2.setString(2, isbn);
                pst2.setString(3, username);
                pst2.setString(4, hall);

                pst2.executeUpdate();


                String updateQuery = "UPDATE books SET quantity = quantity + 1 WHERE isbn=?";
                PreparedStatement pst3 = c.c.prepareStatement(updateQuery);

                pst3.setString(1, isbn);
                pst3.executeUpdate();

                JOptionPane.showMessageDialog(null, "Book Returned Successfully\nFine: ₹" + fine);

                tfbookid.setText("");
                tfuser.setText("");
                tfhall.setText("");

            } else {
                JOptionPane.showMessageDialog(null, "No record found for this student & book");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == returnBtn) {
            returnBook();
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new ReturnBook();
    }
}