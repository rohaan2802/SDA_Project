package inventory.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProductSearchPanel extends JPanel {
    private JTextField searchField;
    private JTable resultsTable;

    public ProductSearchPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        // Search Bar
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(Color.WHITE);
        
        JLabel searchLabel = new JLabel("Search Product:");
        searchLabel.setFont(StyleConstants.REGULAR_FONT);
        searchPanel.add(searchLabel);

        searchField = new JTextField(20);
        searchPanel.add(searchField);

        JButton searchBtn = new JButton("Search");
        searchBtn.setBackground(StyleConstants.ACCENT_COLOR);
        searchBtn.setForeground(Color.WHITE);
        searchBtn.addActionListener(e -> performSearch());
        searchPanel.add(searchBtn);

        add(searchPanel, BorderLayout.NORTH);

        // Results Table
        String[] columns = {"ID", "Name", "Category", "Price", "Stock Quantity"};
        Object[][] data = {
            {"P001", "Laptop", "Electronics", "$1200", "50"},
            {"P002", "Mouse", "Electronics", "$20", "200"},
            {"P003", "Chair", "Furniture", "$150", "30"}
        };
        DefaultTableModel model = new DefaultTableModel(data, columns);
        resultsTable = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(resultsTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void performSearch() {
        String query = searchField.getText();
        JOptionPane.showMessageDialog(this, "Searching for: " + query + "\n(This is a dummy search)", "Search", JOptionPane.INFORMATION_MESSAGE);
    }
}
