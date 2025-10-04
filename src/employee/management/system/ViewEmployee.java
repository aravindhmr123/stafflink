package employee.management.system;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.JTableHeader;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class ViewEmployee extends JFrame implements ActionListener {

    JTable table;
    Choice cemployeeId;
    JButton search, print, update, back;

    ViewEmployee() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("View Employee Details");
        heading.setBounds(280, 10, 400, 40);
        heading.setFont(new Font("SansSerif", Font.BOLD, 26));
        heading.setForeground(new Color(0, 70, 160)); // Dark Blue
        add(heading);

        JLabel searchlbl = new JLabel("Search by Employee ID:");
        searchlbl.setBounds(20, 70, 180, 25);
        searchlbl.setFont(new Font("SansSerif", Font.PLAIN, 16));
        add(searchlbl);

        cemployeeId = new Choice();
        cemployeeId.setBounds(200, 70, 180, 25);
        cemployeeId.setFont(new Font("SansSerif", Font.PLAIN, 14));
        add(cemployeeId);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from employee");
            while (rs.next()) {
                cemployeeId.add(rs.getString("empId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable();
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setRowHeight(25);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from employee");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Table header styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("SansSerif", Font.BOLD, 15));
        header.setBackground(new Color(0, 70, 160));
        header.setForeground(Color.WHITE);

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 150, 900, 500);
        add(jsp);

        // Buttons with theme
        search = new JButton("Search");
        search.setBounds(420, 70, 100, 25);
        styleButton(search);
        search.addActionListener(this);
        add(search);

        print = new JButton("Print");
        print.setBounds(540, 70, 100, 25);
        styleButton(print);
        print.addActionListener(this);
        add(print);

        update = new JButton("Update");
        update.setBounds(660, 70, 100, 25);
        styleButton(update);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(780, 70, 100, 25);
        styleButton(back);
        back.addActionListener(this);
        add(back);

        setSize(900, 700);
        setLocation(300, 100);
        setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(0, 70, 160)); // Blue
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            String query = "select * from employee where empId = '" + cemployeeId.getSelectedItem() + "'";
            try {
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == print) {
            try {
                table.print();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == update) {
            setVisible(false);
            new UpdateEmployee(cemployeeId.getSelectedItem());
        } else {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new ViewEmployee();
    }
}

