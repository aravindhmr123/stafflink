package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener {

    JButton viewBtn, addBtn, updateBtn, removeBtn;

    Home() {
        setTitle("StaffLink - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // -------------------- Top Header --------------------
        JPanel topHeader = new JPanel(new BorderLayout());
        topHeader.setBackground(new Color(52, 152, 219));
        topHeader.setPreferredSize(new Dimension(0, 60));

        JLabel title = new JLabel("StaffLink - Employee Management");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        topHeader.add(title, BorderLayout.WEST);
        add(topHeader, BorderLayout.NORTH);

        // -------------------- Sidebar --------------------
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(44, 62, 80));
        sidebar.setLayout(new GridLayout(5, 1, 0, 20));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        Color btnColor = new Color(52, 152, 219);

        addBtn = createSidebarButton("Add Employee", btnColor);
        viewBtn = createSidebarButton("View Employees", btnColor);
        updateBtn = createSidebarButton("Update Employee", btnColor);
        removeBtn = createSidebarButton("Remove Employee", btnColor);

        sidebar.add(addBtn);
        sidebar.add(viewBtn);
        sidebar.add(updateBtn);
        sidebar.add(removeBtn);

        add(sidebar, BorderLayout.WEST);

        // -------------------- Main Content with Background --------------------
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1080, 640, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel bgLabel = new JLabel(i3);
        bgLabel.setLayout(new GridBagLayout()); // center overlay panel
        add(bgLabel, BorderLayout.CENTER);

        // Overlay panel for welcome message
        JPanel overlay = new JPanel();
        overlay.setBackground(new Color(0, 0, 0, 120)); // semi-transparent black
        overlay.setPreferredSize(new Dimension(800, 100));

        JLabel welcomeLabel = new JLabel("Welcome to StaffLink Dashboard", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        welcomeLabel.setForeground(Color.WHITE);
        overlay.add(welcomeLabel);

        bgLabel.add(overlay);

        setVisible(true);
    }

    // -------------------- Sidebar button creation --------------------
    private JButton createSidebarButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.addActionListener(this);

        // Hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor);
            }
        });

        return btn;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == addBtn) {
            setVisible(false);
            new AddEmployee();
        } else if (ae.getSource() == viewBtn) {
            setVisible(false);
            new ViewEmployee();
        } else if (ae.getSource() == updateBtn) {
            setVisible(false);
            new ViewEmployee();
        } else if (ae.getSource() == removeBtn) {
            setVisible(false);
            new RemoveEmployee();
        }
    }

    public static void main(String[] args) {
        new Home();
    }
}


