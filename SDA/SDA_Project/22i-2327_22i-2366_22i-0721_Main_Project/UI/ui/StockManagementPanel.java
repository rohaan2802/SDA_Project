/*
package inventory.ui;

import javax.swing.*;
import java.awt.*;

public class StockManagementPanel extends JPanel {
    public StockManagementPanel(String userRole) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(StyleConstants.REGULAR_FONT);

        StockInflowPanel stockInflowPanel = new StockInflowPanel();
        tabbedPane.addTab("Stock Inflow", stockInflowPanel);
        tabbedPane.addTab("Stock Outflow", new StockOutflowPanel());
        tabbedPane.addTab("Low Stock Alerts", new LowStockPanel());

        // Add tab change listener
        tabbedPane.addChangeListener(e -> {
            int selectedIndex = tabbedPane.getSelectedIndex();
            // When the "Stock Inflow" tab is selected, update the product list
            if (selectedIndex == -1) { // The index of "Stock Inflow" tab
                stockInflowPanel.loadProducts();  // Reload the products in Stock Inflow panel
            }
        });

        add(tabbedPane, BorderLayout.CENTER);
    }
}
*/


package inventory.ui;

import Business_Logic.StockService;
import Business_Logic.StockServiceImpl;

import javax.swing.*;
import java.awt.*;

public class StockManagementPanel extends JPanel {

    public StockManagementPanel(String userRole) {

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ✔ Create ONE shared StockService instance
        StockService stockService = new StockServiceImpl();

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(StyleConstants.REGULAR_FONT);

        // ✔ Pass stockService to child panels
        StockInflowPanel stockInflowPanel = new StockInflowPanel(stockService);
        StockOutflowPanel stockOutflowPanel = new StockOutflowPanel(stockService);
        LowStockPanel lowStockPanel = new LowStockPanel(stockService);

        tabbedPane.addTab("Stock Inflow", stockInflowPanel);
        tabbedPane.addTab("Stock Outflow", stockOutflowPanel);
        tabbedPane.addTab("Low Stock Alerts", lowStockPanel);

        // Tab change listener (optional)
        tabbedPane.addChangeListener(e -> {
            int selectedIndex = tabbedPane.getSelectedIndex();

            // If user switched to Stock Inflow tab -> reload dropdowns
            if (selectedIndex == 0) {
                stockInflowPanel.loadProducts();
            }
        });

        add(tabbedPane, BorderLayout.CENTER);
    }
}
