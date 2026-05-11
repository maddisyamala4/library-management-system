package library.management;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class MyBooks extends JFrame {

    JTable table;

    MyBooks(String username, String hallticket) {

        setTitle("My Books");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

      
        JLabel heading = new JLabel("My Issued Books", JLabel.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(heading, BorderLayout.NORTH);

        
        table = new JTable();
        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);


        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "Book ID", "Issue Date", "Return Date", "Fine"
        });

        try {
            Conn c = new Conn();

            String query = "SELECT book_id, issue_date, return_date, fine FROM issue WHERE username=? AND hallticket=?";
            PreparedStatement pst = c.c.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, hallticket);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("book_id"),
                        rs.getString("issue_date"),
                        rs.getString("return_date"),
                        rs.getString("fine")
                });
            }

            table.setModel(model);

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "No books issued");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        setVisible(true);
    }
}