package inventory.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LowStockPanel extends JPanel {
    public LowStockPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Low Stock Alerts");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        title.setForeground(StyleConstants.ACCENT_COLOR);
        add(title, BorderLayout.NORTH);

        String[] columns = {"Product ID", "Name", "Current Stock", "Threshold", "Status"};
        Object[][] data = {
            {"P005", "Printer Paper", "5", "10", "CRITICAL"},
            {"P008", "Staples", "2", "20", "CRITICAL"}
        };
        
        DefaultTableModel model = new DefaultTableModel(data, columns);
        JTable table = new JTable(model);
        table.setRowHeight(25);
        add(new JScrollPane(table), BorderLayout.CENTER);
        
        JButton reorderBtn = new JButton("Create Reorder Request");
        reorderBtn.setBackground(StyleConstants.ACCENT_COLOR);
        reorderBtn.setForeground(Color.WHITE);
        add(reorderBtn, BorderLayout.SOUTH);
    }
}
