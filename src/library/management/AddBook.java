package library.management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddBook extends JFrame implements ActionListener {

    JTextField tfIsbn, tfTitle, tfAuthor, tfPublisher, tfQuantity, tfPrice;
    JButton add, back;

    AddBook() {
        setTitle("Add New Book");
        getContentPane().setBackground(new Color(245, 245, 245));
        setLayout(null);

    
        JLabel heading = new JLabel("Add New Book");
        heading.setBounds(200, 20, 300, 40);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(new Color(0, 102, 153));
        add(heading);

     
        JLabel lblIsbn = new JLabel("ISBN:");
        lblIsbn.setBounds(50, 100, 100, 25);
        add(lblIsbn);
        tfIsbn = new JTextField();
        tfIsbn.setBounds(150, 100, 200, 25);
        add(tfIsbn);

     
        JLabel lblTitle = new JLabel("Title:");
        lblTitle.setBounds(50, 140, 100, 25);
        add(lblTitle);
        tfTitle = new JTextField();
        tfTitle.setBounds(150, 140, 200, 25);
        add(tfTitle);

       
        JLabel lblAuthor = new JLabel("Author:");
        lblAuthor.setBounds(50, 180, 100, 25);
        add(lblAuthor);
        tfAuthor = new JTextField();
        tfAuthor.setBounds(150, 180, 200, 25);
        add(tfAuthor);

       
        JLabel lblPublisher = new JLabel("Publisher:");
        lblPublisher.setBounds(50, 220, 100, 25);
        add(lblPublisher);
        tfPublisher = new JTextField();
        tfPublisher.setBounds(150, 220, 200, 25);
        add(tfPublisher);

      
        JLabel lblQuantity = new JLabel("Quantity:");
        lblQuantity.setBounds(50, 260, 100, 25);
        add(lblQuantity);
        tfQuantity = new JTextField();
        tfQuantity.setBounds(150, 260, 200, 25);
        add(tfQuantity);

        
        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setBounds(50, 300, 100, 25);
        add(lblPrice);
        tfPrice = new JTextField();
        tfPrice.setBounds(150, 300, 200, 25);
        add(tfPrice);

       
        add = new JButton("Add Book");
        add.setBounds(100, 360, 120, 35);
        add.setBackground(new Color(0, 102, 153));
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

       
        back = new JButton("Back");
        back.setBounds(250, 360, 120, 35);
        back.setBackground(new Color(204, 0, 0));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

       
        setSize(500, 500);
        setLocation(400, 150);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add) {
            
            String isbn = tfIsbn.getText();
            String title = tfTitle.getText();
            String author = tfAuthor.getText();
            String publisher = tfPublisher.getText();
            int quantity = Integer.parseInt(tfQuantity.getText());
            double price = Double.parseDouble(tfPrice.getText());

            
            try {
                Conn c = new Conn();
                String query = "INSERT INTO books(isbn, title, author, publisher, quantity, price) " +
                               "VALUES('"+isbn+"','"+title+"','"+author+"','"+publisher+"',"+quantity+","+price+")";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Book added successfully!");
                setVisible(false);
                new Home(); 
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == back) {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new AddBook();
    }
}
