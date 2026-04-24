package sis4;


import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Register extends JFrame {
    private JPanel Main;
    private JTextField textField1;
    private JPasswordField passwordField1;
    private JButton registerButton;
    private JButton backButton;

    public Register() {
        setContentPane(Main);
        setTitle("Register");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null);
        setVisible(true);
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = textField1.getText();
                String password = String.valueOf(passwordField1.getPassword());

                if (name.equals("") || password.equals("")) {
                    JOptionPane.showMessageDialog(Main, "Please enter all the details");
                }
                try(Connection conn = DBConnection.getConnection()) {
                    PreparedStatement ps = conn.prepareStatement("insert into info(username,password) values(?,?)");
                    ps.setString(1, name);
                    ps.setString(2, password);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(Main, "Register Successfully");

                } catch (SQLException ex) {
                    if(ex.getMessage().contains("duplicate key")) {
                        JOptionPane.showMessageDialog(Main, "Username already exists");
                    }else{
                        JOptionPane.showMessageDialog(Main, ex.getMessage());
                    }
                }
            }
        });
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new Login();
            }
        });
    }
    public static void main(String[] args) {
        new Register();
    }
}
