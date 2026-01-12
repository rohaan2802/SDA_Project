package inventory.ui;

import javax.swing.*;
import java.awt.*;

public class StockManagementPanel extends JPanel {
    public StockManagementPanel(String userRole) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(StyleConstants.REGULAR_FONT);

        tabbedPane.addTab("Stock Inflow", new StockInflowPanel());
        tabbedPane.addTab("Stock Outflow", new StockOutflowPanel());
        tabbedPane.addTab("Low Stock Alerts", new LowStockPanel());

        add(tabbedPane, BorderLayout.CENTER);
    }
}
