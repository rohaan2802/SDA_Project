/*
package inventory.ui;

import Business_Logic.StockService;
import Business_Logic.StockServiceImpl;

import javax.swing.*;
import java.awt.*;

public class StockOutflowPanel extends JPanel {

    private final StockService stockService = new StockServiceImpl();

    private JTextField productField;
    private JTextField quantityField;
    private JComboBox<String> reasonComboBox;

    public StockOutflowPanel() {

        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Process Stock Outflow");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        gbc.gridx=0; gbc.gridy=0; gbc.gridwidth=2;
        add(title, gbc);

        // Product
        gbc.gridy++; gbc.gridwidth=1;
        add(new JLabel("Product ID:"), gbc);

        gbc.gridx=1;
        productField = new JTextField(20);
        add(productField, gbc);

        // Quantity
        gbc.gridx=0; gbc.gridy++;
        add(new JLabel("Quantity:"), gbc);

        gbc.gridx=1;
        quantityField = new JTextField(10);
        add(quantityField, gbc);

        // Reason
        gbc.gridx=0; gbc.gridy++;
        add(new JLabel("Reason:"), gbc);

        gbc.gridx=1;
        reasonComboBox = new JComboBox<>(new String[]{"Sale", "Damage", "Expired"});
        add(reasonComboBox, gbc);

        // Action button
        gbc.gridx=0; gbc.gridy++; gbc.gridwidth=2;
        JButton btn = new JButton("Process Outflow");
        btn.addActionListener(e -> processOutflow());
        add(btn, gbc);

        gbc.gridy++; gbc.weighty=1;
        add(Box.createGlue(), gbc);
    }

    private void processOutflow() {

        String productText = productField.getText().trim();
        String qtyText = quantityField.getText().trim();

        if (productText.isEmpty() || qtyText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        int productId, qty;
        try {
            productId = Integer.parseInt(productText);
            qty = Integer.parseInt(qtyText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Numbers only");
            return;
        }

        String reason = (String) reasonComboBox.getSelectedItem();

        boolean ok = stockService.recordStockOutflow(productId, qty, reason);

        if (ok) {
            JOptionPane.showMessageDialog(this, "Stock Outflow Processed Successfully!");
            resetFields();
        } else {
            JOptionPane.showMessageDialog(this, "Error processing outflow");
        }
    }

    private void resetFields() {
        productField.setText("");
        quantityField.setText("");
        reasonComboBox.setSelectedIndex(0);
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) resetFields();
    }
}
*/


package inventory.ui;

import Business_Logic.StockService;

import javax.swing.*;
import java.awt.*;

public class StockOutflowPanel extends JPanel {

    private final StockService stockService;

    private JTextField productField;
    private JTextField quantityField;
    private JComboBox<String> reasonComboBox;

    // -------------------- NEW CONSTRUCTOR --------------------
    public StockOutflowPanel(StockService stockService) {
        this.stockService = stockService;

        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Process Stock Outflow");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        // Product ID
        gbc.gridy++;
        gbc.gridwidth = 1;
        add(new JLabel("Product ID:"), gbc);

        gbc.gridx = 1;
        productField = new JTextField(20);
        add(productField, gbc);

        // Quantity
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Quantity:"), gbc);

        gbc.gridx = 1;
        quantityField = new JTextField(10);
        add(quantityField, gbc);

        // Reason
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Reason:"), gbc);

        gbc.gridx = 1;
        reasonComboBox = new JComboBox<>(new String[]{"Sale", "Damage", "Expired"});
        add(reasonComboBox, gbc);

        // Action Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JButton btn = new JButton("Process Outflow");
        btn.addActionListener(e -> processOutflow());
        add(btn, gbc);

        gbc.gridy++;
        gbc.weighty = 1;
        add(Box.createGlue(), gbc);

        // If using Observer pattern, update UI when stock changes (optional)
        stockService.addStockObserver(() -> resetFields());
    }

    private void processOutflow() {

        String productText = productField.getText().trim();
        String qtyText = quantityField.getText().trim();

        if (productText.isEmpty() || qtyText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        int productId, qty;
        try {
            productId = Integer.parseInt(productText);
            qty = Integer.parseInt(qtyText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Numbers only");
            return;
        }

        String reason = (String) reasonComboBox.getSelectedItem();

        boolean ok = stockService.recordStockOutflow(productId, qty, reason);

        if (ok) {
            JOptionPane.showMessageDialog(this, "Stock Outflow Processed Successfully!");
            resetFields();
        } else {
            JOptionPane.showMessageDialog(this, "Error processing outflow");
        }
    }

    private void resetFields() {
        productField.setText("");
        quantityField.setText("");
        reasonComboBox.setSelectedIndex(0);
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) resetFields();
    }
}
