package com.inventory.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class ProductManagementPanel extends JPanel {
    private JTable productTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    
    public ProductManagementPanel() {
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
        
        JLabel titleLabel = new JLabel("Product Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        topPanel.add(titleLabel, BorderLayout.WEST);
        
        // Search and Buttons Panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        controlPanel.setOpaque(false);
        
        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        
        JButton searchBtn = createButton("🔍 Search", new Color(52, 152, 219));
        searchBtn.addActionListener(e -> searchProducts());
        
        JButton addBtn = createButton("➕ Add Product", new Color(46, 204, 113));
        addBtn.addActionListener(e -> showAddProductDialog());
        
        JButton editBtn = createButton("✏️ Edit", new Color(241, 196, 15));
        editBtn.addActionListener(e -> editProduct());
        
        JButton deleteBtn = createButton("🗑️ Delete", new Color(231, 76, 60));
        deleteBtn.addActionListener(e -> deleteProduct());
        
        controlPanel.add(searchField);
        controlPanel.add(searchBtn);
        controlPanel.add(addBtn);
        controlPanel.add(editBtn);
        controlPanel.add(deleteBtn);
        
        topPanel.add(controlPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Product Name", "Category", "Price", "Stock", "Vendor", "Expiry Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        productTable = new JTable(tableModel);
        productTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        productTable.setRowHeight(30);
        productTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        productTable.getTableHeader().setBackground(new Color(52, 73, 94));
        productTable.getTableHeader().setForeground(Color.WHITE);
        productTable.setSelectionBackground(new Color(52, 152, 219));
        productTable.setSelectionForeground(Color.WHITE);
        productTable.setGridColor(new Color(220, 220, 220));
        
        JScrollPane scrollPane = new JScrollPane(productTable);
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
            {"P001", "Paracetamol 650mg", "Tablets", "$5.00", "500", "PharmaCorp", "2025-12-31"},
            {"P002", "Aspirin 500mg", "Tablets", "$8.00", "350", "MediSupply", "2025-10-15"},
            {"P003", "Vitamin C", "Supplements", "$12.00", "15", "HealthPlus", "2025-08-20"},
            {"P004", "Ibuprofen 400mg", "Tablets", "$6.50", "420", "PharmaCorp", "2026-01-10"},
            {"P005", "Cough Syrup", "Liquid", "$10.00", "200", "MediCare", "2025-06-30"}
        };
        
        for (Object[] row : data) {
            tableModel.addRow(row);
        }
    }
    
    private void searchProducts() {
        String searchText = searchField.getText().trim();
        if (searchText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter search term");
            return;
        }
        JOptionPane.showMessageDialog(this, "Searching for: " + searchText);
    }
    
    private void showAddProductDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New Product", true);
        dialog.setSize(500, 600);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panel.setBackground(Color.WHITE);
        
        // Form fields
        JTextField productIdField = createFormField(panel, "Product ID:");
        JTextField productNameField = createFormField(panel, "Product Name:");
        JComboBox<String> categoryCombo = createComboField(panel, "Category:", 
            new String[]{"Tablets", "Capsules", "Liquid", "Injection", "Supplements", "Other"});
        JTextField priceField = createFormField(panel, "Price:");
        JTextField stockField = createFormField(panel, "Initial Stock:");
        JComboBox<String> vendorCombo = createComboField(panel, "Vendor:", 
            new String[]{"PharmaCorp", "MediSupply", "HealthPlus", "MediCare"});
        JTextField expiryField = createFormField(panel, "Expiry Date (YYYY-MM-DD):");
        JTextArea descArea = new JTextArea(4, 20);
        descArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        
        JLabel descLabel = new JLabel("Description:");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(descLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        JScrollPane descScroll = new JScrollPane(descArea);
        descScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(descScroll);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton saveBtn = createButton("Save", new Color(46, 204, 113));
        JButton cancelBtn = createButton("Cancel", new Color(149, 165, 166));
        
        saveBtn.addActionListener(e -> {
            // Validate and add product
            if (productNameField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please enter product name");
                return;
            }
            
            Object[] row = {
                productIdField.getText(),
                productNameField.getText(),
                categoryCombo.getSelectedItem(),
                priceField.getText(),
                stockField.getText(),
                vendorCombo.getSelectedItem(),
                expiryField.getText()
            };
            tableModel.addRow(row);
            
            JOptionPane.showMessageDialog(dialog, "Product added successfully!");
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
    
    private void editProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to edit");
            return;
        }
        JOptionPane.showMessageDialog(this, "Edit functionality will be implemented");
    }
    
    private void deleteProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to delete");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this product?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.removeRow(selectedRow);
            JOptionPane.showMessageDialog(this, "Product deleted successfully");
        }
    }
}