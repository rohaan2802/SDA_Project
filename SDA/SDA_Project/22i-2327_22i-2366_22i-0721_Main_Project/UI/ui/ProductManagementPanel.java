package inventory.ui;

import Business_Logic.ProductService;
import Business_Logic.ProductServiceImpl;

import javax.swing.*;
import java.awt.*;

public class ProductManagementPanel extends JPanel {

    private final ProductService productService;

    public ProductManagementPanel() {
        this.productService = new ProductServiceImpl();

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(StyleConstants.REGULAR_FONT);

        AddProductPanel addPanel = new AddProductPanel(productService);
        ProductSearchPanel searchPanel = new ProductSearchPanel(productService);
        UpdateProductPanel updatePanel = new UpdateProductPanel(productService);
        DeleteProductPanel deletePanel = new DeleteProductPanel(productService);
        CategoryPanel categoryPanel = new CategoryPanel(productService);

        // Link update panel with search panel (for refresh after update)
        updatePanel.setProductSearchPanel(searchPanel);

        tabbedPane.addTab("Add Product", addPanel);
        tabbedPane.addTab("Search Product", searchPanel);
        tabbedPane.addTab("Update Product", updatePanel);
        tabbedPane.addTab("Delete Product", deletePanel);
        tabbedPane.addTab("Categories", categoryPanel);

        add(tabbedPane, BorderLayout.CENTER);
    }
}
