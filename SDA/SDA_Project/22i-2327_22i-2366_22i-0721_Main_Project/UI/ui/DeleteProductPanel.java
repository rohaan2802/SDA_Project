package inventory.ui;

import Business_Logic.Product;
import Business_Logic.ProductService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DeleteProductPanel extends JPanel {

    private final ProductService productService;

    private JComboBox<String> productComboBox;
    private List<Integer> productIds = new ArrayList<>();

    public DeleteProductPanel(ProductService productService) {
        this.productService = productService;

        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Title
        JLabel title = new JLabel("Delete Product");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        // Product Selection
        gbc.gridy++; gbc.gridwidth = 1;
        add(new JLabel("Select Product to Delete:"), gbc);
        gbc.gridx = 1;
        productComboBox = new JComboBox<>();
        productComboBox.setEditable(false);  // Disable typing in the combo box
        add(productComboBox, gbc);

        // Load products in dropdown
        loadProducts();

        // Delete Button
        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        JButton deleteBtn = new JButton("Delete Product");
        deleteBtn.setBackground(StyleConstants.ACCENT_COLOR);
        deleteBtn.setForeground(Color.BLACK);
        deleteBtn.addActionListener(e -> deleteProduct());
        add(deleteBtn, gbc);

        gbc.gridy++; gbc.weighty = 1.0;
        add(Box.createGlue(), gbc);

        // Add key listener for dropdown navigation
        addKeyListenerToComboBox();
    }

    // Load products from the service into the dropdown
    private void loadProducts() {
        productComboBox.removeAllItems();
        productIds.clear();

        List<Product> products = productService.getAllProductsSortedByName();
        for (Product p : products) {
            productComboBox.addItem(p.getProductName());
            productIds.add(p.getProductId());
        }
    }

    private void deleteProduct() {
        int selectedIndex = productComboBox.getSelectedIndex();
        if (selectedIndex < 0) {
            JOptionPane.showMessageDialog(this, "Please select a product to delete");
            return;
        }

        int productId = productIds.get(selectedIndex);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this product?",
                "Delete Product", JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = productService.deleteProduct(productId);

            if (success) {
                productService.shiftProductIdsAfterDelete(productId);
                JOptionPane.showMessageDialog(this, "Product deleted successfully!");
                loadProducts();
                productComboBox.setSelectedIndex(-1);
            } else {
                JOptionPane.showMessageDialog(this, "Error deleting product");
            }
        }
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) {
            resetFields();
            loadProducts();
        }
    }

    private void resetFields() {
        productComboBox.setSelectedIndex(-1);
    }

    private void addKeyListenerToComboBox() {
        productComboBox.getEditor().getEditorComponent().addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                String text = productComboBox.getEditor().getItem().toString();
                if (!text.isEmpty()) {
                    filterAndSelectProduct(text);
                }
            }
        });
    }

    private void filterAndSelectProduct(String text) {
        for (int i = 0; i < productComboBox.getItemCount(); i++) {
            if (productComboBox.getItemAt(i).toLowerCase().startsWith(text.toLowerCase())) {
                productComboBox.setSelectedIndex(i);
                break;
            }
        }
    }
}
