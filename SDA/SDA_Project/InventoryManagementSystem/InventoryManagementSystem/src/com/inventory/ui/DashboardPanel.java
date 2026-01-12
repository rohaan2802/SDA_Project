package com.inventory.ui;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    
    public DashboardPanel() {
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        add(titleLabel, BorderLayout.NORTH);
        
        // Stats Panel
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        statsPanel.setOpaque(false);
        
        statsPanel.add(createStatCard("Total Products", "1,245", new Color(52, 152, 219)));
        statsPanel.add(createStatCard("Low Stock Items", "23", new Color(231, 76, 60)));
        statsPanel.add(createStatCard("Today's Sales", "$5,420", new Color(46, 204, 113)));
        statsPanel.add(createStatCard("Active Vendors", "48", new Color(155, 89, 182)));
        
        add(statsPanel, BorderLayout.CENTER);
        
        // Bottom Panel - Recent Activity
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        JLabel activityLabel = new JLabel("Recent Activity");
        activityLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        bottomPanel.add(activityLabel, BorderLayout.NORTH);
        
        JPanel activityPanel = createActivityPanel();
        bottomPanel.add(activityPanel, BorderLayout.CENTER);
        
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(30, 20, 30, 20)));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(new Color(127, 140, 141));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valueLabel.setForeground(color);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        card.add(titleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        card.add(valueLabel);
        
        return card;
    }
    
    private JPanel createActivityPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)));
        
        String[] activities = {
            "New product 'Aspirin 500mg' added",
            "Stock updated for 'Paracetamol 650mg'",
            "Sale completed - Invoice #1025",
            "Low stock alert for 'Vitamin C'",
            "New vendor 'MediSupply Co.' registered"
        };
        
        for (String activity : activities) {
            JLabel actLabel = new JLabel("• " + activity);
            actLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            actLabel.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
            panel.add(actLabel);
        }
        
        return panel;
    }
}