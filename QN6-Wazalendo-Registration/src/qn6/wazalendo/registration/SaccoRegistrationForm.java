package qn6.wazalendo.registration;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SaccoRegistrationForm extends JFrame {
    private JTextField txtId, txtName, txtNin, txtPhone, txtDeposit;
    private JButton btnRegister, btnClear, btnExit;

    public SaccoRegistrationForm() {
        setTitle("Wazalendo SACCO - Member Registration");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel(" Member ID:"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel(" Full Name:"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel(" National ID (NIN):"));
        txtNin = new JTextField();
        add(txtNin);

        add(new JLabel(" Phone Number:"));
        txtPhone = new JTextField();
        add(txtPhone);

        add(new JLabel(" Initial Deposit (UGX):"));
        txtDeposit = new JTextField();
        add(txtDeposit);

        btnRegister = new JButton("Register");
        btnClear = new JButton("Clear");
        btnExit = new JButton("Exit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnRegister);
        buttonPanel.add(btnClear);
        add(buttonPanel);
        add(btnExit);

        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtId.setText("");
                txtName.setText("");
                txtNin.setText("");
                txtPhone.setText("");
                txtDeposit.setText("");
            }
        });

        btnRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = txtId.getText().trim();
                String name = txtName.getText().trim();
                String nin = txtNin.getText().trim();
                String phone = txtPhone.getText().trim();
                String depositStr = txtDeposit.getText().trim();

                if (id.isEmpty() || name.isEmpty() || nin.isEmpty() || phone.isEmpty() || depositStr.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Error: All fields must be filled!");
                    return;
                }

                if (nin.length() != 14) {
                    JOptionPane.showMessageDialog(null, "Error: NIN must be exactly 14 characters long!");
                    return;
                }

                if (phone.length() != 10 || !phone.matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "Error: Phone must be 10 digits and numbers only!");
                    return;
                }

                double deposit = 0;
                try {
                    deposit = Double.parseDouble(depositStr);
                    if (deposit <= 0) {
                        JOptionPane.showMessageDialog(null, "Error: Initial deposit must be a positive number!");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Error: Deposit must be a valid number format!");
                    return;
                }

                try {
                    String url = "jdbc:ucanaccess://database/SaccoDatabase.accdb";
                    Connection conn = DriverManager.getConnection(url);
                    String sql = "INSERT INTO Members (MemberID, FullName, NIN, PhoneNumber, InitialDeposit) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement pstmt = conn.prepareStatement(sql);
                    pstmt.setString(1, id);
                    pstmt.setString(2, name);
                    pstmt.setString(3, nin);
                    pstmt.setString(4, phone);
                    pstmt.setDouble(5, deposit);
                    
                    pstmt.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Member registered successfully into database!");
                    
                    txtId.setText("");
                    txtName.setText("");
                    txtNin.setText("");
                    txtPhone.setText("");
                    txtDeposit.setText("");
                    
                    pstmt.close();
                    conn.close();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Database Connection Error: " + ex.getMessage());
                }
            }
        });
    }
}