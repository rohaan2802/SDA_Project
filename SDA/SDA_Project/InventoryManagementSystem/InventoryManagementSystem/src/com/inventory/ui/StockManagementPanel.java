package com.inventory.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StockManagementPanel extends JPanel {
    private JTable stockTable;
    private DefaultTableModel tableModel;
    
    public StockManagementPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Stock Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(titleLabel, BorderLayout.NORTH);
        
        String[] columns = {"Product ID", "Product Name", "Current Stock", "Min Level", "Max Level", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        stockTable = new JTable(tableModel);
        stockTable.setRowHeight(30);
        
        // Sample data
        tableModel.addRow(new Object[]{"P001", "Paracetamol 650mg", "500", "100", "1000", "OK"});
        tableModel.addRow(new Object[]{"P003", "Vitamin C", "15", "50", "500", "Low Stock"});
        
        add(new JScrollPane(stockTable), BorderLayout.CENTER);
    }
}