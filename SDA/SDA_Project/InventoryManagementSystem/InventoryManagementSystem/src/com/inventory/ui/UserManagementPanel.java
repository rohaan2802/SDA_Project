package com.inventory.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UserManagementPanel extends JPanel {
    private JTable userTable;
    private DefaultTableModel tableModel;
    
    public UserManagementPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("User Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(titleLabel, BorderLayout.NORTH);
        
        String[] columns = {"User ID", "Username", "Full Name", "Role", "Email", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        userTable = new JTable(tableModel);
        userTable.setRowHeight(30);
        
        // Sample data
        tableModel.addRow(new Object[]{"U001", "admin", "Administrator", "Owner", "admin@company.com", "Active"});
        tableModel.addRow(new Object[]{"U002", "manager1", "John Doe", "Manager", "john@company.com", "Active"});
        
        add(new JScrollPane(userTable), BorderLayout.CENTER);
    }
}