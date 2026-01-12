package inventory.ui;

import javax.swing.*;
import java.awt.*;

public class ReportsPanel extends JPanel {
    public ReportsPanel() {
        setLayout(new GridLayout(1, 2, 20, 20));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // Stock Summary Report
        JPanel stockPanel = new JPanel(new BorderLayout());
        stockPanel.setBorder(BorderFactory.createTitledBorder("Stock Summary"));
        stockPanel.setBackground(Color.WHITE);
        
        JLabel stockDesc = new JLabel("<html>Generate a comprehensive report of current stock levels, value, and status.</html>");
        stockDesc.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        stockPanel.add(stockDesc, BorderLayout.CENTER);
        
        JButton stockBtn = new JButton("Generate Stock Report");
        stockBtn.setBackground(StyleConstants.ACCENT_COLOR);
        stockBtn.setForeground(Color.WHITE);
        stockBtn.addActionListener(e -> showReport("Stock Summary Report", "Total Items: 500\nTotal Value: $50,000\nLow Stock Items: 2"));
        stockPanel.add(stockBtn, BorderLayout.SOUTH);

        add(stockPanel);

        // Purchase History Report
        JPanel purchasePanel = new JPanel(new BorderLayout());
        purchasePanel.setBorder(BorderFactory.createTitledBorder("Purchase History"));
        purchasePanel.setBackground(Color.WHITE);
        
        JPanel datePanel = new JPanel(new GridLayout(2, 2, 5, 5));
        datePanel.setBackground(Color.WHITE);
        datePanel.add(new JLabel("Start Date:"));
        datePanel.add(new JTextField("2025-01-01"));
        datePanel.add(new JLabel("End Date:"));
        datePanel.add(new JTextField("2025-12-31"));
        
        purchasePanel.add(datePanel, BorderLayout.CENTER);
        
        JButton purchaseBtn = new JButton("Generate Purchase Report");
        purchaseBtn.setBackground(StyleConstants.ACCENT_COLOR);
        purchaseBtn.setForeground(Color.WHITE);
        purchaseBtn.addActionListener(e -> showReport("Purchase History Report", "Date Range: 2025-01-01 to 2025-12-31\nTotal Purchases: 15\nTotal Spend: $12,000"));
        purchasePanel.add(purchaseBtn, BorderLayout.SOUTH);

        add(purchasePanel);
    }

    private void showReport(String title, String content) {
        JTextArea textArea = new JTextArea(content);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        
        JOptionPane.showMessageDialog(this, scrollPane, title, JOptionPane.INFORMATION_MESSAGE);
    }
}
