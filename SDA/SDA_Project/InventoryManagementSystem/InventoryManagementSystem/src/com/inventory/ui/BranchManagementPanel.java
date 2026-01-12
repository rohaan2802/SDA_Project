package com.inventory.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class BranchManagementPanel extends JPanel {
    private JTable branchTable;
    private DefaultTableModel tableModel;
    
    public BranchManagementPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Branch Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(titleLabel, BorderLayout.NORTH);
        
        String[] columns = {"Branch ID", "Branch Name", "Location", "Manager", "Phone", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        branchTable = new JTable(tableModel);
        branchTable.setRowHeight(30);
        
        // Sample data
        tableModel.addRow(new Object[]{"B001", "Main Branch", "New York", "Alice Cooper", "555-1001", "Active"});
        tableModel.addRow(new Object[]{"B002", "West Branch", "Los Angeles", "Bob Martin", "555-1002", "Active"});
        
        add(new JScrollPane(branchTable), BorderLayout.CENTER);
    }
}