package inventory.ui;

import javax.swing.*;
import java.awt.*;

public class StockOutflowPanel extends JPanel {
    public StockOutflowPanel() {
        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel title = new JLabel("Process Stock Outflow");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        gbc.gridy++; gbc.gridwidth = 1;
        add(new JLabel("Product ID/Name:"), gbc);
        gbc.gridx = 1;
        add(new JTextField(20), gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Quantity:"), gbc);
        gbc.gridx = 1;
        add(new JTextField(10), gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Reason:"), gbc);
        gbc.gridx = 1;
        add(new JComboBox<>(new String[]{"Sale", "Damage", "Expired"}), gbc);

        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        JButton btn = new JButton("Process Outflow");
        btn.setBackground(StyleConstants.ACCENT_COLOR);
        btn.setForeground(Color.WHITE);
        btn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Stock Outflow Processed"));
        add(btn, gbc);
        
        gbc.gridy++; gbc.weighty = 1.0;
        add(Box.createGlue(), gbc);
    }
}
