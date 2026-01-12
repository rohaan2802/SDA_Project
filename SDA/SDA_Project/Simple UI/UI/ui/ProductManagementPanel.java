package inventory.ui;

import javax.swing.*;
import java.awt.*;

public class ProductManagementPanel extends JPanel {
    public ProductManagementPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(StyleConstants.REGULAR_FONT);

        tabbedPane.addTab("Add Product", new AddProductPanel());
        tabbedPane.addTab("Update Product", new UpdateProductPanel());
        tabbedPane.addTab("Search Product", new ProductSearchPanel());
        tabbedPane.addTab("Categories", new CategoryPanel());

        add(tabbedPane, BorderLayout.CENTER);
    }
}
