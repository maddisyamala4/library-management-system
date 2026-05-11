package library.management;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class ViewBooks extends JFrame {

    JTable table;
    DefaultTableModel model;

    ViewBooks() {
        setTitle("View All Books");
        setLayout(null);

        // Heading
        JLabel heading = new JLabel("All Books");
        heading.setBounds(200, 20, 400, 40);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(new Color(0, 102, 153));
        add(heading);

        // Table Model
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "ISBN", "Title", "Author", "Publisher", "Quantity", "Price"
        });

        // JTable
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 80, 600, 300);
        add(scrollPane);

        // Load data
        loadData();

        // Frame settings
        setSize(650, 450);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadData() {
        try {
            Conn c = new Conn();
            String query = "SELECT isbn, title, author, publisher, quantity, price FROM books";
            ResultSet rs = c.s.executeQuery(query);

            // Clear old rows
            model.setRowCount(0);

            // Add rows manually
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
        new ViewBooks();
    }
}