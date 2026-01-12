package com.inventory.ui;

import javax.swing.*;
import java.awt.*;

public class ReportsPanel extends JPanel {
    
    public ReportsPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Reports");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        add(titleLabel, BorderLayout.NORTH);
        
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 100));
        
        buttonPanel.add(createReportButton("📊 Sales Report"));
        buttonPanel.add(createReportButton("📦 Stock Report"));
        buttonPanel.add(createReportButton("📉 Low Stock Report"));
        buttonPanel.add(createReportButton("⚠️ Expiry Alert Report"));
        buttonPanel.add(createReportButton("💰 Revenue Report"));
        buttonPanel.add(createReportButton("📈 Analytics"));
        
        add(buttonPanel, BorderLayout.CENTER);
    }
    
    private JButton createReportButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(new Color(52, 152, 219));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> JOptionPane.showMessageDialog(this, "Generating " + text + "..."));
        return button;
    }
}