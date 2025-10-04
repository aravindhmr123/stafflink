package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class RemoveEmployee extends JFrame implements ActionListener {
    
    Choice cEmpId;
    JButton delete, back;
    JLabel lblname, lblphone, lblemail;
    
    RemoveEmployee() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        // Heading
        JLabel heading = new JLabel("Remove Employee");
        heading.setBounds(350, 20, 400, 40);
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));
        heading.setForeground(new Color(0, 102, 204)); // Blue
        add(heading);
        
        // Employee ID
        JLabel labelempId = new JLabel("Employee ID:");
        labelempId.setBounds(50, 100, 120, 30);
        labelempId.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labelempId);
        
        cEmpId = new Choice();
        cEmpId.setBounds(200, 105, 200, 30);
        add(cEmpId);
        
        try {
            Conn c = new Conn();
            String query = "select * from employee";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()) {
                cEmpId.add(rs.getString("empId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Name
        JLabel labelname = new JLabel("Name:");
        labelname.setBounds(50, 150, 120, 30);
        labelname.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labelname);
        
        lblname = new JLabel();
        lblname.setBounds(200, 150, 200, 30);
        lblname.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblname.setForeground(new Color(51, 51, 51));
        add(lblname);
        
        // Phone
        JLabel labelphone = new JLabel("Phone:");
        labelphone.setBounds(50, 200, 120, 30);
        labelphone.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labelphone);
        
        lblphone = new JLabel();
        lblphone.setBounds(200, 200, 200, 30);
        lblphone.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblphone.setForeground(new Color(51, 51, 51));
        add(lblphone);
        
        // Email
        JLabel labelemail = new JLabel("Email:");
        labelemail.setBounds(50, 250, 120, 30);
        labelemail.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labelemail);
        
        lblemail = new JLabel();
        lblemail.setBounds(200, 250, 250, 30);
        lblemail.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblemail.setForeground(new Color(51, 51, 51));
        add(lblemail);
        
        // Load initial details
        loadEmployeeDetails();
        
        cEmpId.addItemListener(e -> loadEmployeeDetails());
        
        // Buttons
        delete = new JButton("Delete");
        delete.setBounds(80, 320, 140, 40);
        delete.setBackground(new Color(220, 53, 69)); // Red
        delete.setForeground(Color.WHITE);
        delete.setFont(new Font("SansSerif", Font.BOLD, 15));
        delete.setFocusPainted(false);
        delete.addActionListener(this);
        add(delete);
        
        back = new JButton("Back");
        back.setBounds(240, 320, 140, 40);
        back.setBackground(new Color(0, 102, 204)); // Blue
        back.setForeground(Color.WHITE);
        back.setFont(new Font("SansSerif", Font.BOLD, 15));
        back.setFocusPainted(false);
        back.addActionListener(this);
        add(back);
        
        // Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/delete.png"));
        Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(430, 80, 500, 300);
        add(image);
        
        setSize(1000, 450);
        setLocation(300, 150);
        setVisible(true);
    }
    
    private void loadEmployeeDetails() {
        try {
            Conn c = new Conn();
            String query = "select * from employee where empId = '"+cEmpId.getSelectedItem()+"'";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()) {
                lblname.setText(rs.getString("name"));
                lblphone.setText(rs.getString("phone"));
                lblemail.setText(rs.getString("email"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == delete) {
            int confirm = JOptionPane.showConfirmDialog(
                this, 
                "Are you sure you want to delete this employee?", 
                "Confirm Delete", 
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    Conn c = new Conn();
                    String query = "delete from employee where empId = '"+cEmpId.getSelectedItem()+"'";
                    c.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "Employee Information Deleted Successfully");
                    setVisible(false);
                    new Home();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new RemoveEmployee();
    }
}
