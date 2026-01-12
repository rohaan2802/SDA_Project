package inventory.ui;

import Business_Logic.ProductService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class UpdateProductPanel extends JPanel {

    private final ProductService productService;

    private ProductSearchPanel productSearchPanel;

    private JTextField searchField;
    private JTextField nameField;
    private JComboBox<String> categoryBox;
    private JTextField priceField;

    private List<Integer> categoryIds = new ArrayList<>();
    private Integer currentProductId = null;

    public UpdateProductPanel(ProductService productService) {
        this.productService = productService;

        setLayout(new BorderLayout(20, 20));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Search Section
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.add(new JLabel("Enter Product ID to Update:"));
        searchField = new JTextField(15);
        searchPanel.add(searchField);
        JButton searchBtn = new JButton("Find");
        searchBtn.addActionListener(e -> loadProduct());
        searchPanel.add(searchBtn);

        add(searchPanel, BorderLayout.NORTH);

        // Form Section
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Product Details"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Product Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        formPanel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        categoryBox = new JComboBox<>();
        formPanel.add(categoryBox, gbc);
        loadCategories();

        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(new JLabel("Price:"), gbc);
        gbc.gridx = 1;
        priceField = new JTextField(10);
        formPanel.add(priceField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton updateBtn = new JButton("Update Product");
        updateBtn.setBackground(StyleConstants.ACCENT_COLOR);
        updateBtn.setForeground(Color.BLACK);
        updateBtn.addActionListener(e -> updateProduct());
        formPanel.add(updateBtn, gbc);

        add(formPanel, BorderLayout.CENTER);
    }

    // --- Helpers via service ---

    private void loadCategories() {
        categoryBox.removeAllItems();
        categoryIds.clear();

        Map<String, Integer> categoryMap = productService.loadCategoryNameIdMap();
        for (Map.Entry<String, Integer> entry : categoryMap.entrySet()) {
            categoryBox.addItem(entry.getKey());
            categoryIds.add(entry.getValue());
        }
    }

    private void loadProduct() {
        currentProductId = null;

        String idText = searchField.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a Product ID");
            return;
        }

        int pid;
        try {
            pid = Integer.parseInt(idText);
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Product ID must be numeric");
            return;
        }

        Map<String, Object> data = productService.loadProductById(pid);

        if (data == null) {
            JOptionPane.showMessageDialog(this, "Product not found");
            return;
        }

        currentProductId = (Integer) data.get("id");
        nameField.setText((String) data.get("name"));
        priceField.setText(String.valueOf(data.get("price")));

        int catId = (Integer) data.get("categoryId");

        for (int i = 0; i < categoryIds.size(); i++) {
            if (categoryIds.get(i) == catId) {
                categoryBox.setSelectedIndex(i);
                break;
            }
        }

        JOptionPane.showMessageDialog(this, "Product Loaded");
    }

    private void updateProduct() {
        if (currentProductId == null) {
            JOptionPane.showMessageDialog(this, "Load a product first");
            return;
        }

        String name = nameField.getText().trim();
        String priceStr = priceField.getText().trim();

        if (name.isEmpty() || priceStr.isEmpty() || categoryBox.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Fill all fields");
            return;
        }

        try {
            double price = Double.parseDouble(priceStr);
            int categoryId = categoryIds.get(categoryBox.getSelectedIndex());

            boolean success = productService.updateProduct(currentProductId, name, categoryId, price);

            if (!success) {
                JOptionPane.showMessageDialog(this, "Error updating product");
                return;
            }

            JOptionPane.showMessageDialog(this, "Product Updated!");
            clearFields();

            if (productSearchPanel != null) {
                productSearchPanel.refreshSearch();
            }

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Price must be numeric");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating product");
        }
    }

    public void setProductSearchPanel(ProductSearchPanel panel) {
        this.productSearchPanel = panel;
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) {
            clearFields();
            loadCategories();
        }
    }

    private void clearFields() {
        searchField.setText("");
        nameField.setText("");
        priceField.setText("");
        if (categoryBox.getItemCount() > 0) {
            categoryBox.setSelectedIndex(-1);
        }
        currentProductId = null;
    }
}
