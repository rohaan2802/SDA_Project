package inventory.ui;

import javax.swing.*;
import java.awt.*;

public class StockInflowPanel extends JPanel {
    public StockInflowPanel() {
        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel title = new JLabel("Record Stock Inflow");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        gbc.gridy++; gbc.gridwidth = 1;
        add(new JLabel("Product ID/Name:"), gbc);
        gbc.gridx = 1;
        add(new JTextField(20), gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Quantity Received:"), gbc);
        gbc.gridx = 1;
        add(new JTextField(10), gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Supplier:"), gbc);
        gbc.gridx = 1;
        add(new JComboBox<>(new String[]{"Supplier A", "Supplier B"}), gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Date:"), gbc);
        gbc.gridx = 1;
        add(new JTextField("2025-11-22"), gbc);

        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        JButton btn = new JButton("Record Inflow");
        btn.setBackground(StyleConstants.ACCENT_COLOR);
        btn.setForeground(Color.WHITE);
        btn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Stock Inflow Recorded"));
        add(btn, gbc);
        
        gbc.gridy++; gbc.weighty = 1.0;
        add(Box.createGlue(), gbc);
    }
}
