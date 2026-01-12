package com.inventory.ui;

import javax.swing.*;
import java.awt.*;

public class SalesPanel extends JPanel {
    
    public SalesPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Point of Sale (POS)");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(titleLabel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        centerPanel.setOpaque(false);
        
        // Left: Product selection
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBorder(BorderFactory.createTitledBorder("Select Products"));
        JTextArea productArea = new JTextArea("Product selection area...");
        leftPanel.add(new JScrollPane(productArea), BorderLayout.CENTER);
        
        // Right: Bill
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createTitledBorder("Bill"));
        JTextArea billArea = new JTextArea("Bill display area...");
        rightPanel.add(new JScrollPane(billArea), BorderLayout.CENTER);
        
        centerPanel.add(leftPanel);
        centerPanel.add(rightPanel);
        
        add(centerPanel, BorderLayout.CENTER);
    }
}