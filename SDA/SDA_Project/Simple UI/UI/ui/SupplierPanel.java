package inventory.ui;

import javax.swing.*;
import java.awt.*;

public class SupplierPanel extends JPanel {
    public SupplierPanel() {
        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel title = new JLabel("Add New Supplier");
        title.setFont(StyleConstants.SUBHEADER_FONT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        gbc.gridy++; gbc.gridwidth = 1;
        add(new JLabel("Supplier Name:"), gbc);
        gbc.gridx = 1;
        add(new JTextField(20), gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Contact Person:"), gbc);
        gbc.gridx = 1;
        add(new JTextField(20), gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        add(new JTextField(15), gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        add(new JTextField(20), gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        add(new JScrollPane(new JTextArea(3, 20)), gbc);

        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        JButton btn = new JButton("Save Supplier");
        btn.setBackground(StyleConstants.ACCENT_COLOR);
        btn.setForeground(Color.WHITE);
        btn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Supplier Added Successfully"));
        add(btn, gbc);
        
        gbc.gridy++; gbc.weighty = 1.0;
        add(Box.createGlue(), gbc);
    }
}
