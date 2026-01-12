package inventory.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CategoryPanel extends JPanel {
    public CategoryPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top: Add Category
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.WHITE);
        topPanel.add(new JLabel("New Category Name:"));
        JTextField catField = new JTextField(20);
        topPanel.add(catField);
        JButton addBtn = new JButton("Add Category");
        addBtn.setBackground(StyleConstants.ACCENT_COLOR);
        addBtn.setForeground(Color.WHITE);
        addBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Category Added"));
        topPanel.add(addBtn);
        
        add(topPanel, BorderLayout.NORTH);

        // Center: List
        String[] columns = {"Category ID", "Name", "Product Count"};
        Object[][] data = {
            {"C001", "Electronics", "150"},
            {"C002", "Furniture", "45"}
        };
        DefaultTableModel model = new DefaultTableModel(data, columns);
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        
        // Bottom: Actions
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.WHITE);
        JButton delBtn = new JButton("Delete Selected");
        delBtn.setBackground(StyleConstants.ACCENT_COLOR);
        delBtn.setForeground(Color.WHITE);
        bottomPanel.add(delBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
