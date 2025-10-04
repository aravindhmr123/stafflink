package employee.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateEmployee extends JFrame implements ActionListener{
    
    JTextField tfeducation, tffname, tfaddress, tfphone, tfemail, tfsalary, tfdesignation;
    JLabel lblempId, lblname, lbldob, lblaadhar;
    JButton update, back;
    String empId;
    
    UpdateEmployee(String empId) {
        this.empId = empId;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        // Heading
        JLabel heading = new JLabel("Update Employee Details");
        heading.setBounds(250, 30, 500, 40);
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));
        heading.setForeground(new Color(0, 102, 204));
        add(heading);
        
        // Name
        JLabel labelname = new JLabel("Name:");
        labelname.setBounds(50, 120, 150, 30);
        labelname.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labelname);
        
        lblname = new JLabel();
        lblname.setBounds(200, 120, 200, 30);
        lblname.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(lblname);
        
        // Father's Name
        JLabel labelfname = new JLabel("Father's Name:");
        labelfname.setBounds(400, 120, 150, 30);
        labelfname.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labelfname);
        
        tffname = new JTextField();
        tffname.setBounds(600, 120, 200, 30);
        tffname.setFont(new Font("SansSerif", Font.PLAIN, 16));
        add(tffname);
        
        // DOB
        JLabel labeldob = new JLabel("Date of Birth:");
        labeldob.setBounds(50, 170, 150, 30);
        labeldob.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labeldob);
        
        lbldob = new JLabel();
        lbldob.setBounds(200, 170, 200, 30);
        lbldob.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(lbldob);
        
        // Salary
        JLabel labelsalary = new JLabel("Salary:");
        labelsalary.setBounds(400, 170, 150, 30);
        labelsalary.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labelsalary);
        
        tfsalary = new JTextField();
        tfsalary.setBounds(600, 170, 200, 30);
        tfsalary.setFont(new Font("SansSerif", Font.PLAIN, 16));
        add(tfsalary);
        
        // Address
        JLabel labeladdress = new JLabel("Address:");
        labeladdress.setBounds(50, 220, 150, 30);
        labeladdress.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labeladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(200, 220, 200, 30);
        tfaddress.setFont(new Font("SansSerif", Font.PLAIN, 16));
        add(tfaddress);
        
        // Phone
        JLabel labelphone = new JLabel("Phone:");
        labelphone.setBounds(400, 220, 150, 30);
        labelphone.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labelphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(600, 220, 200, 30);
        tfphone.setFont(new Font("SansSerif", Font.PLAIN, 16));
        add(tfphone);
        
        // Email
        JLabel labelemail = new JLabel("Email:");
        labelemail.setBounds(50, 270, 150, 30);
        labelemail.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labelemail);
        
        tfemail = new JTextField();
        tfemail.setBounds(200, 270, 200, 30);
        tfemail.setFont(new Font("SansSerif", Font.PLAIN, 16));
        add(tfemail);
        
        // Education
        JLabel labeleducation = new JLabel("Highest Education:");
        labeleducation.setBounds(400, 270, 180, 30);
        labeleducation.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labeleducation);
        
        tfeducation = new JTextField();
        tfeducation.setBounds(600, 270, 200, 30);
        tfeducation.setFont(new Font("SansSerif", Font.PLAIN, 16));
        add(tfeducation);
        
        // Designation
        JLabel labeldesignation = new JLabel("Designation:");
        labeldesignation.setBounds(50, 320, 150, 30);
        labeldesignation.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labeldesignation);
        
        tfdesignation = new JTextField();
        tfdesignation.setBounds(200, 320, 200, 30);
        tfdesignation.setFont(new Font("SansSerif", Font.PLAIN, 16));
        add(tfdesignation);
        
        // Aadhar
        JLabel labelaadhar = new JLabel("Aadhar Number:");
        labelaadhar.setBounds(400, 320, 150, 30);
        labelaadhar.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labelaadhar);
        
        lblaadhar = new JLabel();
        lblaadhar.setBounds(600, 320, 200, 30);
        lblaadhar.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(lblaadhar);
        
        // Employee ID
        JLabel labelempId = new JLabel("Employee ID:");
        labelempId.setBounds(50, 370, 150, 30);
        labelempId.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(labelempId);
        
        lblempId = new JLabel();
        lblempId.setBounds(200, 370, 200, 30);
        lblempId.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(lblempId);
        
        // Fetch Data
        try {
            Conn c = new Conn();
            String query = "select * from employee where empId = '"+empId+"'";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()) {
                lblname.setText(rs.getString("name"));
                tffname.setText(rs.getString("fname"));
                lbldob.setText(rs.getString("dob"));
                tfaddress.setText(rs.getString("address"));
                tfsalary.setText(rs.getString("salary"));
                tfphone.setText(rs.getString("phone"));
                tfemail.setText(rs.getString("email"));
                tfeducation.setText(rs.getString("education"));
                lblaadhar.setText(rs.getString("aadhar"));
                lblempId.setText(rs.getString("empId"));
                tfdesignation.setText(rs.getString("designation"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Buttons
        update = new JButton("Update Details");
        update.setBounds(250, 500, 180, 45);
        update.setBackground(new Color(40, 167, 69)); // Green
        update.setForeground(Color.WHITE);
        update.setFont(new Font("SansSerif", Font.BOLD, 15));
        update.setFocusPainted(false);
        update.addActionListener(this);
        add(update);
        
        back = new JButton("Back");
        back.setBounds(470, 500, 150, 45);
        back.setBackground(new Color(0, 102, 204)); // Blue
        back.setForeground(Color.WHITE);
        back.setFont(new Font("SansSerif", Font.BOLD, 15));
        back.setFocusPainted(false);
        back.addActionListener(this);
        add(back);
        
        setSize(900, 650);
        setLocation(300, 80);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == update) {
            String fname = tffname.getText();
            String salary = tfsalary.getText();
            String address = tfaddress.getText();
            String phone = tfphone.getText();
            String email = tfemail.getText();
            String education = tfeducation.getText();
            String designation = tfdesignation.getText();
            
            try {
                Conn conn = new Conn();
                String query = "update employee set fname = '"+fname+"', salary = '"+salary+"', address = '"+address+"', phone = '"+phone+"', email =  '"+email+"', education = '"+education+"', designation = '"+designation+"' where empId = '"+empId+"'";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Details updated successfully");
                setVisible(false);
                new Home();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new UpdateEmployee("");
    }
}
