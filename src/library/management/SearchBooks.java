package library.management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class SearchBooks extends JFrame implements ActionListener {

    JTextField tfsearch;
    JButton search, back;
    JTable table;
    DefaultTableModel model;

    SearchBooks() {

        setTitle("Search Book");
        setLayout(null);

   
        JLabel heading = new JLabel("Search Book");
        heading.setBounds(200, 30, 300, 40);
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        add(heading);

        // Search field
        JLabel lbl = new JLabel("Enter Title:");
        lbl.setBounds(50, 80, 120, 30);
        add(lbl);

        tfsearch = new JTextField();
        tfsearch.setBounds(170, 80, 200, 30);
        add(tfsearch);

        
        search = new JButton("Search");
        search.setBounds(400, 80, 100, 30);
        search.addActionListener(this);
        add(search);

        back = new JButton("Back");
        back.setBounds(520, 80, 100, 30);
        back.addActionListener(this);
        add(back);

        
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "ISBN", "Title", "Author", "Publisher", "Quantity", "Price"
        });

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 140, 600, 250);
        add(sp);

        setSize(650, 450);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == search) {
            searchBook();
        } else {
            setVisible(false);
            new Home();
        }
    }

    private void searchBook() {
        try {
            Conn c = new Conn();

            String text = tfsearch.getText();

            String query = "SELECT * FROM books WHERE title LIKE '%" + text + "%'";
            ResultSet rs = c.s.executeQuery(query);

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("isbn"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("publisher"),
                    rs.getInt("quantity"),
                    rs.getDouble("price")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SearchBooks();
    }
}
