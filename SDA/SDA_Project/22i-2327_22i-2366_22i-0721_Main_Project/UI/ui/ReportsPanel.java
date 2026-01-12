package inventory.ui;

import Business_Logic.ReportsService;
import Business_Logic.ReportsServiceImpl;

import javax.swing.*;
import java.awt.*;

public class ReportsPanel extends JPanel {

    private ReportsService reportsService;  // Service layer

    public ReportsPanel() {
        this.reportsService = new ReportsServiceImpl(); // Inject implementation

        setLayout(new GridLayout(1, 2, 20, 20));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        buildStockReportPanel();
        buildPurchaseReportPanel();
    }

    // ----------------------------------------
    // STOCK SUMMARY REPORT PANEL
    // ----------------------------------------
    private void buildStockReportPanel() {
        JPanel stockPanel = new JPanel(new BorderLayout());
        stockPanel.setBorder(BorderFactory.createTitledBorder("Stock Summary"));
        stockPanel.setBackground(Color.WHITE);

        JLabel stockDesc = new JLabel("<html>Generate a comprehensive report of current stock levels, value, and status.</html>");
        stockDesc.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        stockPanel.add(stockDesc, BorderLayout.CENTER);

        JButton stockBtn = new JButton("Generate Stock Report");
        stockBtn.setBackground(StyleConstants.ACCENT_COLOR);
        stockBtn.setForeground(Color.BLACK);

        stockBtn.addActionListener(e -> showStockReport());

        stockPanel.add(stockBtn, BorderLayout.SOUTH);

        add(stockPanel);
    }

    // ----------------------------------------
    // PURCHASE REPORT PANEL
    // ----------------------------------------
    private void buildPurchaseReportPanel() {
        JPanel purchasePanel = new JPanel(new BorderLayout());
        purchasePanel.setBorder(BorderFactory.createTitledBorder("Purchase History"));
        purchasePanel.setBackground(Color.WHITE);

        JPanel datePanel = new JPanel(new GridLayout(2, 2, 5, 5));
        datePanel.setBackground(Color.WHITE);

        datePanel.add(new JLabel("Start Date:"));
        JTextField startDateField = new JTextField("2025-01-01");
        datePanel.add(startDateField);

        datePanel.add(new JLabel("End Date:"));
        JTextField endDateField = new JTextField("2025-12-31");
        datePanel.add(endDateField);

        purchasePanel.add(datePanel, BorderLayout.CENTER);

        JButton purchaseBtn = new JButton("Generate Purchase Report");
        purchaseBtn.setBackground(StyleConstants.ACCENT_COLOR);
        purchaseBtn.setForeground(Color.BLACK);

        purchaseBtn.addActionListener(e -> showPurchaseReport(startDateField.getText(), endDateField.getText()));

        purchasePanel.add(purchaseBtn, BorderLayout.SOUTH);

        add(purchasePanel);
    }

    // ----------------------------------------
    // EVENT HANDLERS CALLING SERVICE
    // ----------------------------------------

    private void showStockReport() {
        String report = reportsService.generateStockReport();
        showReportDialog("Stock Summary Report", report);
    }

    private void showPurchaseReport(String startDate, String endDate) {
        String report = reportsService.generatePurchaseReport(startDate, endDate);
        showReportDialog("Purchase History Report", report);
    }

    // ----------------------------------------
    // COMMON DIALOG DISPLAY
    // ----------------------------------------
    private void showReportDialog(String title, String content) {
        JTextArea textArea = new JTextArea(content);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 300));

        JOptionPane.showMessageDialog(this, scrollPane, title, JOptionPane.INFORMATION_MESSAGE);
    }
}
