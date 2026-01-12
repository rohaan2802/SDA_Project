package inventory.ui;

import javax.swing.*;
import java.awt.*;

public class AddProductPanel extends JPanel {
    public AddProductPanel() {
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

        // Name
        gbc.gridy++;
        gbc.gridwidth = 1;
        add(new JLabel("Product Name:"), gbc);
        gbc.gridx = 1;
        add(new JTextField(20), gbc);

        // Category
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Category:"), gbc);
        gbc.gridx = 1;
        String[] categories = {"Electronics", "Furniture", "Stationery"};
        add(new JComboBox<>(categories), gbc);

        // Price
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Price:"), gbc);
        gbc.gridx = 1;
        add(new JTextField(10), gbc);

        // Initial Stock
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Initial Stock:"), gbc);
        gbc.gridx = 1;
        add(new JTextField(10), gbc);

        // Save Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton saveBtn = new JButton("Save Product");
        saveBtn.setBackground(StyleConstants.ACCENT_COLOR);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Product Saved Successfully!"));
        add(saveBtn, gbc);
        
        // Spacer
        gbc.gridy++;
        gbc.weighty = 1.0;
        add(Box.createGlue(), gbc);
    }
}
