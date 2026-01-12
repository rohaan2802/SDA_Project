package inventory.ui;

import Business_Logic.SupplierService;
import Business_Logic.SupplierServiceImpl;
import Business_Logic.Supplier;

import javax.swing.*;
import java.awt.*;

public class SupplierPanel extends JPanel {

    private JTextField supplierNameField, phoneField, emailField;
    private JTextArea addressArea;

    // NEW: Service object
    private final SupplierService supplierService = new SupplierServiceImpl();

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

        // Supplier Name
        gbc.gridy++; gbc.gridwidth = 1;
        add(new JLabel("Supplier Name:"), gbc);

        gbc.gridx = 1;
        supplierNameField = new JTextField(20);
        add(supplierNameField, gbc);

        // Phone
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Phone:"), gbc);

        gbc.gridx = 1;
        phoneField = new JTextField(15);
        add(phoneField, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        emailField = new JTextField(20);
        add(emailField, gbc);

        // Address
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Address:"), gbc);

        gbc.gridx = 1;
        addressArea = new JTextArea(3, 20);
        add(new JScrollPane(addressArea), gbc);

        // Save Button
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        JButton btn = new JButton("Save Supplier");
        btn.setBackground(StyleConstants.ACCENT_COLOR);
        btn.setForeground(Color.BLACK);
        btn.addActionListener(e -> saveSupplier());
        add(btn, gbc);

        // Spacer
        gbc.gridy++; gbc.weighty = 1.0;
        add(Box.createGlue(), gbc);
    }

    // UPDATED: Now uses SupplierService
    private void saveSupplier() {

        String name = supplierNameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressArea.getText().trim();

        // Basic validation
        if (name.isEmpty() || phone.isEmpty() || email.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        // Create the POJO
        Supplier supplier = new Supplier();
        supplier.setSupplierName(name);
        supplier.setPhone(phone);
        supplier.setEmail(email);
        supplier.setAddress(address);

        // Call business logic
        boolean success = supplierService.saveSupplier(supplier);

        if (success) {
            JOptionPane.showMessageDialog(this, "Supplier Added Successfully");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Error adding supplier",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // UI-only logic — stays here
    private void clearFields() {
        supplierNameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressArea.setText("");
    }
}
