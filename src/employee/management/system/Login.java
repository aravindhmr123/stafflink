package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    
    JTextField tfusername;
    JPasswordField tfpassword;  // more secure than JTextField
    
    JButton loginBtn, cancelBtn;
    
    Login() {
        // Window setup
        setTitle("StaffLink - Login");
        getContentPane().setBackground(new Color(245, 245, 245)); 
        setLayout(null);
        
        // Title
        JLabel heading = new JLabel("StaffLink Login");
        heading.setBounds(180, 20, 300, 40);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(new Color(52, 152, 219));
        add(heading);
        
        // Username label
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(80, 90, 100, 30);
        lblusername.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        add(lblusername);
        
        // Username field
        tfusername = new JTextField();
        tfusername.setBounds(180, 90, 200, 30);
        tfusername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tfusername.setBorder(BorderFactory.createCompoundBorder(
                tfusername.getBorder(), 
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        add(tfusername);
        
        // Password label
        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(80, 140, 100, 30);
        lblpassword.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        add(lblpassword);
        
        // Password field
        tfpassword = new JPasswordField();
        tfpassword.setBounds(180, 140, 200, 30);
        tfpassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tfpassword.setBorder(BorderFactory.createCompoundBorder(
                tfpassword.getBorder(), 
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        add(tfpassword);
        
        // Login button
        loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(180, 200, 90, 35);
        loginBtn.setBackground(new Color(52, 152, 219));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.addActionListener(this);
        
        // Hover effect
        loginBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(new Color(41, 128, 185));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginBtn.setBackground(new Color(52, 152, 219));
            }
        });
        
        add(loginBtn);
        
        // Cancel button
        cancelBtn = new JButton("CANCEL");
        cancelBtn.setBounds(290, 200, 90, 35);
        cancelBtn.setBackground(new Color(231, 76, 60));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelBtn.setFocusPainted(false);
        cancelBtn.setBorderPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelBtn.addActionListener(e -> System.exit(0));
        
        cancelBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                cancelBtn.setBackground(new Color(192, 57, 43));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                cancelBtn.setBackground(new Color(231, 76, 60));
            }
        });
        
        add(cancelBtn);
        
        // Right-side image (optional modern look)
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(420, 60, 200, 200);
        add(image);
        
        // Frame setup
        setSize(700, 350);
        setLocationRelativeTo(null); // Center on screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        try {
            String username = tfusername.getText();
            String password = new String(tfpassword.getPassword());
            
            Conn c = new Conn();
            String query = "select * from login where username = '"+username+"' and password = '"+password+"'";
            
            ResultSet rs = c.s.executeQuery(query);
            if (rs.next()) {
                setVisible(false);
                new Home();
            } else {
                JOptionPane.showMessageDialog(null, "❌ Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        new Login();
    }
}
