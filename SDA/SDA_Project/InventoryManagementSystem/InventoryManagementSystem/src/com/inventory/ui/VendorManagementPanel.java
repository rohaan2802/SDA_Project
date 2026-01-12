package com.inventory.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VendorManagementPanel extends JPanel {
    private JTable vendorTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    
    public VendorManagementPanel() {
        initComponents();
        loadSampleData();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("Vendor Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        topPanel.add(titleLabel, BorderLayout.WEST);
        
        // Control Panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        controlPanel.setOpaque(false);
        
        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        
        JButton searchBtn = createButton("🔍 Search", new Color(52, 152, 219));
        JButton addBtn = createButton("➕ Add Vendor", new Color(46, 204, 113));
        addBtn.addActionListener(e -> showAddVendorDialog());
        JButton editBtn = createButton("✏️ Edit", new Color(241, 196, 15));
        JButton deleteBtn = createButton("🗑️ Delete", new Color(231, 76, 60));
        
        controlPanel.add(searchField);
        controlPanel.add(searchBtn);
        controlPanel.add(addBtn);
        controlPanel.add(editBtn);
        controlPanel.add(deleteBtn);
        
        topPanel.add(controlPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"Vendor ID", "Company Name", "Contact Person", "Phone", "Email", "Address", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        vendorTable = new JTable(tableModel);
        vendorTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        vendorTable.setRowHeight(30);
        vendorTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        vendorTable.getTableHeader().setBackground(new Color(52, 73, 94));
        vendorTable.getTableHeader().setForeground(Color.WHITE);
        vendorTable.setSelectionBackground(new Color(52, 152, 219));
        vendorTable.setSelectionForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(vendorTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    private void loadSampleData() {
        Object[][] data = {
            {"V001", "PharmaCorp Ltd.", "John Smith", "555-0101", "john@pharmacorp.com", "123 Main St, NY", "Active"},
            {"V002", "MediSupply Co.", "Sarah Johnson", "555-0102", "sarah@medisupply.com", "456 Oak Ave, CA", "Active"},
            {"V003", "HealthPlus Inc.", "Mike Davis", "555-0103", "mike@healthplus.com", "789 Pine Rd, TX", "Active"},
            {"V004", "MediCare Solutions", "Emily Brown", "555-0104", "emily@medicare.com", "321 Elm St, FL", "Inactive"}
        };
        
        for (Object[] row : data) {
            tableModel.addRow(row);
        }
    }
    
    private void showAddVendorDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New Vendor", true);
        dialog.setSize(500, 550);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panel.setBackground(Color.WHITE);
        
        JTextField vendorIdField = createFormField(panel, "Vendor ID:");
        JTextField companyField = createFormField(panel, "Company Name:");
        JTextField contactField = createFormField(panel, "Contact Person:");
        JTextField phoneField = createFormField(panel, "Phone:");
        JTextField emailField = createFormField(panel, "Email:");
        JTextField addressField = createFormField(panel, "Address:");
        JComboBox<String> statusCombo = createComboField(panel, "Status:", new String[]{"Active", "Inactive"});
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton saveBtn = createButton("Save", new Color(46, 204, 113));
        JButton cancelBtn = createButton("Cancel", new Color(149, 165, 166));
        
        saveBtn.addActionListener(e -> {
            if (companyField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please enter company name");
                return;
            }
            
            Object[] row = {
                vendorIdField.getText(),
                companyField.getText(),
                contactField.getText(),
                phoneField.getText(),
                emailField.getText(),
                addressField.getText(),
                statusCombo.getSelectedItem()
            };
            tableModel.addRow(row);
            JOptionPane.showMessageDialog(dialog, "Vendor added successfully!");
            dialog.dispose();
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        panel.add(buttonPanel);
        
        dialog.add(new JScrollPane(panel));
        dialog.setVisible(true);
    }
    
    private JTextField createFormField(JPanel panel, String labelText) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(label);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(field);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        return field;
    }
    
    private JComboBox<String> createComboField(JPanel panel, String labelText, String[] items) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        combo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(label);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(combo);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        return combo;
    }
}