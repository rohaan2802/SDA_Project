/*
package inventory.ui;

import Business_Logic.StockService;
import Business_Logic.StockServiceImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LowStockPanel extends JPanel {

    private final StockService stockService = new StockServiceImpl();

    private JTable table;
    private DefaultTableModel model;
    private int selectedProductId = -1;

    public LowStockPanel() {

        setLayout(new BorderLayout(10,10));
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Low Stock Alerts");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"Product ID","Name","Current Stock","Threshold","Status"}, 0
        );

        table = new JTable(model);
        table.setRowHeight(25);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                selectedProductId = (int) table.getValueAt(row,0);
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton reorderBtn = new JButton("Create Reorder Request");
        reorderBtn.addActionListener(e -> createReorderRequest());
        add(reorderBtn, BorderLayout.SOUTH);

        loadLowStockItems();
    }

    private void loadLowStockItems() {

        model.setRowCount(0);

        for (StockService.LowStockItem item : stockService.loadLowStockItems()) {
            model.addRow(new Object[]{
                    item.productId,
                    item.productName,
                    item.stockQuantity,
                    item.threshold,
                    item.status
            });
        }
    }

    private void createReorderRequest() {

        if (selectedProductId == -1) {
            JOptionPane.showMessageDialog(this, "Select a product");
            return;
        }

        // You can replace these with real UI-driven values later
        int supplierId = 1;
        int requestedQty = 10;

        boolean ok = stockService.createReorderRequest(selectedProductId, supplierId, requestedQty);

        if (ok) {
            JOptionPane.showMessageDialog(this,
                    "Reorder request for Product ID "+selectedProductId+" created.");
        } else {
            JOptionPane.showMessageDialog(this, "Error creating reorder request");
        }
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) loadLowStockItems(); // runtime refresh
    }
}
*/


package inventory.ui;

import Business_Logic.StockService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LowStockPanel extends JPanel {

    private final StockService stockService;  // final is OK now

    private JTable table;
    private DefaultTableModel model;
    private int selectedProductId = -1;

    // ✔ Constructor receives the service from outside
    public LowStockPanel(StockService stockService) {
        this.stockService = stockService;  // final assigned properly

        setLayout(new BorderLayout(10,10));
        setBackground(Color.WHITE);

        JLabel title = new JLabel("Low Stock Alerts");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"Product ID","Name","Current Stock","Threshold","Status"}, 0
        );

        table = new JTable(model);
        table.setRowHeight(25);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                selectedProductId = (int) table.getValueAt(row,0);
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton reorderBtn = new JButton("Create Reorder Request");
        reorderBtn.addActionListener(e -> createReorderRequest());
        add(reorderBtn, BorderLayout.SOUTH);

        // ✔ Register as an observer
        stockService.addStockObserver(this::refreshLowStockData);

        // Initial load
        loadLowStockItems();
    }

    private void loadLowStockItems() {
        model.setRowCount(0);

        for (StockService.LowStockItem item : stockService.loadLowStockItems()) {
            model.addRow(new Object[]{
                    item.productId,
                    item.productName,
                    item.stockQuantity,
                    item.threshold,
                    item.status
            });
        }
    }

    // Called by observer
    private void refreshLowStockData() {
        loadLowStockItems();
    }

    private void createReorderRequest() {

        if (selectedProductId == -1) {
            JOptionPane.showMessageDialog(this, "Select a product");
            return;
        }

        int supplierId = 1;  // placeholder
        int requestedQty = 10;

        boolean ok = stockService.createReorderRequest(selectedProductId, supplierId, requestedQty);

        if (ok) {
            JOptionPane.showMessageDialog(this,
                    "Reorder request for Product ID "+selectedProductId+" created.");
        } else {
            JOptionPane.showMessageDialog(this, "Error creating reorder request");
        }
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) loadLowStockItems(); // runtime refresh
    }
}
