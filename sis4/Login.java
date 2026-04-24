package sis4;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Login extends JFrame {
    private JPanel Main;
    private JTextField textField1;
    private JPasswordField passwordField1;
    private JButton loginButton;
    private JButton registerButton;

    public Login() {
        setContentPane(Main);
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null);
        setVisible(true);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = textField1.getText();
                String password = String.valueOf(passwordField1.getPassword());

                try (Connection con = DBConnection.getConnection()) {
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM info WHERE username = ? AND password = ?");
                    ps.setString(1, name);
                    ps.setString(2, password);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        JOptionPane.showMessageDialog(Main, "Login Successful");
                        dispose();
                        new Board(name);
                    }else{
                        JOptionPane.showMessageDialog(Main, "Login failed");
                    }
                }catch (SQLException ex) {
                    JOptionPane.showMessageDialog(Main, ex.getMessage());
                }
            }
        });
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new Register();
            }
        });
    }

    public static void main(String[] args) {
        new Login();
    }
}
