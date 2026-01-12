package inventory.ui;

import Business_Logic.ProductService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class CategoryPanel extends JPanel {

    private final ProductService productService;

    private JTextField catField;
    private JTable table;
    private DefaultTableModel model;

    public CategoryPanel(ProductService productService) {
        this.productService = productService;

        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top: Add Category
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.WHITE);

        topPanel.add(new JLabel("New Category Name:"));
        catField = new JTextField(20);
        topPanel.add(catField);

        JButton addBtn = new JButton("Add Category");
        addBtn.setBackground(StyleConstants.ACCENT_COLOR);
        addBtn.setForeground(Color.BLACK);
        addBtn.addActionListener(e -> addCategory());
        topPanel.add(addBtn);

        add(topPanel, BorderLayout.NORTH);

        // Center: List
        String[] columns = {"Category ID", "Name", "Product Count"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setAutoCreateRowSorter(true); // ENABLE SORTING
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Bottom: Actions
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.WHITE);

        JButton delBtn = new JButton("Delete Selected");
        delBtn.setBackground(StyleConstants.ACCENT_COLOR);
        delBtn.setForeground(Color.BLACK);
        delBtn.addActionListener(e -> deleteSelectedCategory());
        bottomPanel.add(delBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        // Initial load
        loadCategories();
    }

    // --- DB helpers via service ---

    private void loadCategories() {
        model.setRowCount(0); // clear existing data

        List<Map<String, Object>> rows = productService.loadCategorySummary();

        for (Map<String, Object> row : rows) {
            Object[] tableRow = {
                    row.get("category_id"),
                    row.get("category_name"),
                    row.get("product_count")
            };
            model.addRow(tableRow);
        }
    }

    private void addCategory() {
        String name = catField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a category name");
            return;
        }

        boolean success = productService.addCategory(name);

        if (success) {
            JOptionPane.showMessageDialog(this, "Category Added");
            catField.setText("");  // Clear field after success
            loadCategories();      // refresh category list
            productService.resetCategoryAutoIncrement();  // Reset auto-increment after addition
        } else {
            JOptionPane.showMessageDialog(this, "Error adding category (maybe duplicate name)");
        }
    }

    private void deleteSelectedCategory() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a category first");
            return;
        }

        int modelRow = table.convertRowIndexToModel(row);
        int catId = (int) model.getValueAt(modelRow, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete this category? Products with this category will have category set to NULL.",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) return;

        boolean success = productService.deleteCategory(catId);

        if (success) {
            loadCategories(); // refresh categories
            productService.resetCategoryAutoIncrement(); // Reset auto-increment after deletion
        } else {
            JOptionPane.showMessageDialog(this, "Error deleting category");
        }
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) {
            resetFields();   // Reset fields every time the panel is shown
            loadCategories();  // Refresh category list each time the panel is shown
        }
    }

    private void resetFields() {
        catField.setText("");  // Clear the input field
    }
}
