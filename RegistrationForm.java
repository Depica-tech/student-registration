import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RegistrationForm extends JFrame implements ActionListener {
    JTextField nameField, middleField, contactField, addressField;
    JRadioButton male, female;
    JButton submitButton;
    ButtonGroup genderGroup;

    public RegistrationForm() {
        setTitle("Registration Form");
        setSize(400, 400);
        setLayout(new GridLayout(7, 2));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Middle:"));
        middleField = new JTextField();
        add(middleField);

        add(new JLabel("Contact:"));
        contactField = new JTextField();
        add(contactField);

        add(new JLabel("Address:"));
        addressField = new JTextField();
        add(addressField);

        add(new JLabel("Gender:"));
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        JPanel genderPanel = new JPanel();
        genderPanel.add(male);
        genderPanel.add(female);
        add(genderPanel);

        submitButton = new JButton("Add Record to Database");
        submitButton.addActionListener(this);
        add(submitButton);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText();
        String middle = middleField.getText();
        String contact = contactField.getText();
        String address = addressField.getText();
        String gender = male.isSelected() ? "Male" : "Female";

        try {
            
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb", "root", ""
            );
            String query = "INSERT INTO registration (name, middle, contact, address, gender) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setString(2, middle);
            stmt.setString(3, contact);
            stmt.setString(4, address);
            stmt.setString(5, gender);
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "Record added successfully!");
            conn.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }


    public static void main(String[] args) {
        new RegistrationForm();
    }
}