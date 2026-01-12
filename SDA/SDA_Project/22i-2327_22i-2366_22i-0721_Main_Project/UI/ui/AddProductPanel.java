package inventory.ui;

import Business_Logic.ProductService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AddProductPanel extends JPanel {

    private final ProductService productService;

    private JTextField nameField, priceField, stockField;
    private JComboBox<String> categoryDropdown;
    // Parallel list to hold category IDs for each name in dropdown
    private List<Integer> categoryIds = new ArrayList<>();

    public AddProductPanel(ProductService productService) {
        this.productService = productService;

        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Title
        JLabel title = new JLabel("Add New Product");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        title.setForeground(StyleConstants.PRIMARY_COLOR);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        // Product Name
        gbc.gridy++;
        gbc.gridwidth = 1;
        add(new JLabel("Product Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        add(nameField, gbc);

        // Category
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        categoryDropdown = new JComboBox<>();
        add(categoryDropdown, gbc);

        // Price
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Price:"), gbc);
        gbc.gridx = 1;
        priceField = new JTextField(10);
        add(priceField, gbc);

        // Initial Stock
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Initial Stock:"), gbc);
        gbc.gridx = 1;
        stockField = new JTextField(10);
        add(stockField, gbc);

        // Save Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton saveBtn = new JButton("Save Product");
        saveBtn.setBackground(StyleConstants.ACCENT_COLOR);
        saveBtn.setForeground(Color.BLACK);
        saveBtn.addActionListener(e -> saveProduct());
        add(saveBtn, gbc);
    }

    // --- Helpers using service ---

    private void loadCategories() {
        categoryDropdown.removeAllItems();
        categoryIds.clear();

        Map<String, Integer> categoryMap = productService.loadCategoryNameIdMap();
        for (Map.Entry<String, Integer> entry : categoryMap.entrySet()) {
            categoryDropdown.addItem(entry.getKey());
            categoryIds.add(entry.getValue());
        }
    }

    private boolean isProductNameDuplicateLocal(String productName) {
        return productService.isProductNameDuplicate(productName);
    }

    // Method to save the product to the database (via service)
    private void saveProduct() {
        String name = nameField.getText().trim();
        String priceStr = priceField.getText().trim();
        String stockStr = stockField.getText().trim();

        if (name.isEmpty() || priceStr.isEmpty() || stockStr.isEmpty() || categoryDropdown.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        // Check for duplicate product name
        if (isProductNameDuplicateLocal(name)) {
            JOptionPane.showMessageDialog(this, "A product with this name already exists");
            return;
        }

        try {
            double price = Double.parseDouble(priceStr);
            int stock = Integer.parseInt(stockStr);
            int categoryId = categoryIds.get(categoryDropdown.getSelectedIndex());

            boolean success = productService.saveProduct(name, price, stock, categoryId);

            if (!success) {
                JOptionPane.showMessageDialog(this, "Error saving product to database");
                return;
            }

            // Show success message
            JOptionPane.showMessageDialog(this, "Product Added Successfully!");

            // Clear the fields after the product is added
            resetFields();

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Price and stock must be numeric");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving product to database");
        }
    }

    // Override the setVisible method to reload categories when the panel becomes visible
    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) {
            loadCategories();   // Reload categories every time the panel becomes visible
            resetFields();      // Reset fields to default/empty values
        }
    }

    // Method to reset the input fields
    private void resetFields() {
        nameField.setText("");
        priceField.setText("");
        stockField.setText("");
        if (categoryDropdown.getItemCount() > 0) {
            categoryDropdown.setSelectedIndex(-1);  // Reset the category dropdown
        }
    }
}
