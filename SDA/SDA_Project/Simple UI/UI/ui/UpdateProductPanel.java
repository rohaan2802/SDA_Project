package inventory.ui;

import javax.swing.*;
import java.awt.*;

public class UpdateProductPanel extends JPanel {
    private JTextField searchField;
    private JTextField nameField;
    private JComboBox<String> categoryBox;
    private JTextField priceField;

    public UpdateProductPanel() {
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
        categoryBox = new JComboBox<>(new String[]{"Electronics", "Furniture", "Stationery"});
        formPanel.add(categoryBox, gbc);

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
        updateBtn.setForeground(Color.WHITE);
        updateBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Product Updated!"));
        formPanel.add(updateBtn, gbc);

        add(formPanel, BorderLayout.CENTER);
    }

    private void loadProduct() {
        // Dummy load
        nameField.setText("Sample Product");
        priceField.setText("99.99");
        JOptionPane.showMessageDialog(this, "Product Loaded");
    }
}
