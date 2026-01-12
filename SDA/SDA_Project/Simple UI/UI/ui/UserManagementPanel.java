package inventory.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UserManagementPanel extends JPanel {
    public UserManagementPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top: Add User
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.WHITE);
        topPanel.add(new JLabel("Username:"));
        topPanel.add(new JTextField(10));
        topPanel.add(new JLabel("Role:"));
        topPanel.add(new JComboBox<>(new String[]{"Admin", "Staff"}));
        JButton addBtn = new JButton("Add User");
        addBtn.setBackground(StyleConstants.ACCENT_COLOR);
        addBtn.setForeground(Color.WHITE);
        addBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "User Added"));
        topPanel.add(addBtn);
        
        add(topPanel, BorderLayout.NORTH);

        // Center: User List
        String[] columns = {"User ID", "Username", "Role", "Status"};
        Object[][] data = {
            {"U001", "admin", "Admin", "Active"},
            {"U002", "staff", "Staff", "Active"}
        };
        DefaultTableModel model = new DefaultTableModel(data, columns);
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        
        // Bottom: Actions
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.WHITE);
        JButton deactivateBtn = new JButton("Deactivate Selected");
        deactivateBtn.setBackground(StyleConstants.ACCENT_COLOR);
        deactivateBtn.setForeground(Color.WHITE);
        deactivateBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "User Deactivated"));
        bottomPanel.add(deactivateBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
