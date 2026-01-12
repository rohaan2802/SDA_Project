/*
package inventory.ui;

import Business_Logic.StockService;
import Business_Logic.StockServiceImpl;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class StockInflowPanel extends JPanel {

    private final StockService stockService = new StockServiceImpl();

    private JComboBox<String> productComboBox;
    private JComboBox<String> supplierComboBox;
    private JTextField quantityField;
    private JTextField dateField;

    // These match the old behavior
    private List<Integer> productIds = new ArrayList<>();
    private List<Integer> supplierIds = new ArrayList<>();

    public StockInflowPanel() {

        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Title
        JLabel title = new JLabel("Record Stock Inflow");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        // Product
        gbc.gridy++; gbc.gridwidth = 1;
        add(new JLabel("Product:"), gbc);

        gbc.gridx = 1;
        productComboBox = new JComboBox<>();
        add(productComboBox, gbc);

        // Quantity
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Quantity Received:"), gbc);

        gbc.gridx = 1;
        quantityField = new JTextField(10);
        add(quantityField, gbc);

        // Supplier
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Supplier:"), gbc);

        gbc.gridx = 1;
        supplierComboBox = new JComboBox<>();
        add(supplierComboBox, gbc);

        // Date
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Date:"), gbc);

        gbc.gridx = 1;
        dateField = new JTextField(getCurrentDate());
        add(dateField, gbc);

        // Refresh button
        gbc.gridx = 0; gbc.gridy++;
        JButton refreshBtn = new JButton("Refresh Products and Suppliers");
        refreshBtn.addActionListener(e -> refreshProductsAndSuppliers());
        add(refreshBtn, gbc);

        // Save button
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        JButton recordBtn = new JButton("Record Inflow");
        recordBtn.addActionListener(e -> recordStockInflow());
        add(recordBtn, gbc);

        gbc.gridy++; gbc.weighty = 1;
        add(Box.createGlue(), gbc);
    }

    // Same behavior
    private String getCurrentDate() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(new java.util.Date());
    }

    private void refreshProductsAndSuppliers() {
        loadProducts();
        loadSuppliers();
    }

    public void loadProducts() {
        productComboBox.removeAllItems();
        productIds.clear();

        List<String> names = stockService.loadProducts();
        productIds = stockService.loadProductIds();

        for (String n : names) productComboBox.addItem(n);
    }

    private void loadSuppliers() {
        supplierComboBox.removeAllItems();
        supplierIds.clear();

        List<String> names = stockService.loadSuppliers();
        supplierIds = stockService.loadSupplierIds();

        for (String n : names) supplierComboBox.addItem(n);
    }

    private void recordStockInflow() {

        String quantityText = quantityField.getText().trim();
        if (quantityText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter quantity");
            return;
        }

        int qty;
        try {
            qty = Integer.parseInt(quantityText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Quantity must be a number");
            return;
        }

        int productId = productIds.get(productComboBox.getSelectedIndex());
        int supplierId = supplierIds.get(supplierComboBox.getSelectedIndex());

        boolean ok = stockService.recordStockInflow(productId, qty, supplierId, getCurrentDate());

        if (ok) {
            JOptionPane.showMessageDialog(this, "Stock Inflow Recorded Successfully!");
            resetFields();
        } else {
            JOptionPane.showMessageDialog(this, "Error recording stock inflow");
        }
    }

    private void resetFields() {
        quantityField.setText("");
        productComboBox.setSelectedIndex(0);
        supplierComboBox.setSelectedIndex(0);
        dateField.setText(getCurrentDate());
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) {
            loadProducts();
            loadSuppliers();
            resetFields();
        }
    }
}
*/


package inventory.ui;

import Business_Logic.StockService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class StockInflowPanel extends JPanel {

    private final StockService stockService;

    private JComboBox<String> productComboBox;
    private JComboBox<String> supplierComboBox;
    private JTextField quantityField;
    private JTextField dateField;

    private List<Integer> productIds = new ArrayList<>();
    private List<Integer> supplierIds = new ArrayList<>();

    // ------------------------------ NEW CONSTRUCTOR ------------------------------
    public StockInflowPanel(StockService stockService) {
        this.stockService = stockService;

        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Title
        JLabel title = new JLabel("Record Stock Inflow");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        // Product
        gbc.gridy++; gbc.gridwidth = 1;
        add(new JLabel("Product:"), gbc);

        gbc.gridx = 1;
        productComboBox = new JComboBox<>();
        add(productComboBox, gbc);

        // Quantity
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Quantity Received:"), gbc);

        gbc.gridx = 1;
        quantityField = new JTextField(10);
        add(quantityField, gbc);

        // Supplier
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Supplier:"), gbc);

        gbc.gridx = 1;
        supplierComboBox = new JComboBox<>();
        add(supplierComboBox, gbc);

        // Date
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Date:"), gbc);

        gbc.gridx = 1;
        dateField = new JTextField(getCurrentDate());
        add(dateField, gbc);

        // Refresh Button
        gbc.gridx = 0; gbc.gridy++;
        JButton refreshBtn = new JButton("Refresh Products & Suppliers");
        refreshBtn.addActionListener(e -> refreshProductsAndSuppliers());
        add(refreshBtn, gbc);

        // Save Button
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        JButton recordBtn = new JButton("Record Inflow");
        recordBtn.addActionListener(e -> recordStockInflow());
        add(recordBtn, gbc);

        // Dynamic space filler
        gbc.gridy++; gbc.weighty = 1;
        add(Box.createGlue(), gbc);

        // AUTO REFRESH when stock changes (Observer Pattern)
        stockService.addStockObserver(() -> refreshProductsAndSuppliers());
    }

    private String getCurrentDate() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(new java.util.Date());
    }

    private void refreshProductsAndSuppliers() {
        loadProducts();
        loadSuppliers();
    }

    public void loadProducts() {
        productComboBox.removeAllItems();
        productIds.clear();

        List<String> names = stockService.loadProducts();
        productIds = stockService.loadProductIds();

        for (String n : names) productComboBox.addItem(n);
    }

    private void loadSuppliers() {
        supplierComboBox.removeAllItems();
        supplierIds.clear();

        List<String> names = stockService.loadSuppliers();
        supplierIds = stockService.loadSupplierIds();

        for (String n : names) supplierComboBox.addItem(n);
    }

    private void recordStockInflow() {

        String quantityText = quantityField.getText().trim();
        if (quantityText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter quantity");
            return;
        }

        int qty;
        try {
            qty = Integer.parseInt(quantityText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Quantity must be a number");
            return;
        }

        int productId = productIds.get(productComboBox.getSelectedIndex());
        int supplierId = supplierIds.get(supplierComboBox.getSelectedIndex());

        boolean ok = stockService.recordStockInflow(productId, qty, supplierId, getCurrentDate());

        if (ok) {
            JOptionPane.showMessageDialog(this, "Stock Inflow Recorded Successfully!");
            resetFields();
        } else {
            JOptionPane.showMessageDialog(this, "Error recording stock inflow");
        }
    }

    private void resetFields() {
        quantityField.setText("");
        if (productComboBox.getItemCount() > 0)
            productComboBox.setSelectedIndex(0);
        if (supplierComboBox.getItemCount() > 0)
            supplierComboBox.setSelectedIndex(0);
        dateField.setText(getCurrentDate());
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) {
            loadProducts();
            loadSuppliers();
            resetFields();
        }
    }
}
