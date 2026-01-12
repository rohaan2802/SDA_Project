package inventory.ui;

import Business_Logic.UserService;
import Business_Logic.UserServiceImpl;
import Business_Logic.Models.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class UserManagementPanel extends JPanel {

    private JTextField usernameField;
    private JTextField passwordField;
    private JComboBox<String> roleComboBox;
    private JTable userTable;
    private DefaultTableModel tableModel;

    private UserService userService;

    public UserManagementPanel() {
        this.userService = new UserServiceImpl(); // Inject service

        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        buildTopPanel();
        buildCenterTable();
        buildBottomPanel();

        loadUsers(); // Initial data load
    }

    // ---------------------- UI BUILDERS ----------------------

    private void buildTopPanel() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(Color.WHITE);

        topPanel.add(new JLabel("Username:"));
        usernameField = new JTextField(10);
        topPanel.add(usernameField);

        topPanel.add(new JLabel("Password:"));
        passwordField = new JTextField(10);
        topPanel.add(passwordField);

        topPanel.add(new JLabel("Role:"));
        roleComboBox = new JComboBox<>(new String[]{"staff"});
        roleComboBox.setEnabled(false);
        topPanel.add(roleComboBox);

        JButton addBtn = new JButton("Add User");
        addBtn.setBackground(StyleConstants.ACCENT_COLOR);
        addBtn.addActionListener(e -> addUser());
        topPanel.add(addBtn);

        add(topPanel, BorderLayout.NORTH);
    }

    private void buildCenterTable() {
        String[] columns = {"User ID", "Username", "Role", "Password", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        userTable = new JTable(tableModel);

        add(new JScrollPane(userTable), BorderLayout.CENTER);
    }

    private void buildBottomPanel() {
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.BLACK);

        JButton deactivateBtn = new JButton("Deactivate Selected");
        deactivateBtn.setBackground(StyleConstants.ACCENT_COLOR);
        deactivateBtn.addActionListener(e -> deactivateUser());
        bottomPanel.add(deactivateBtn);

        JButton deleteBtn = new JButton("Delete Selected");
        deleteBtn.setBackground(StyleConstants.ACCENT_COLOR);
        deleteBtn.addActionListener(e -> deleteUser());
        bottomPanel.add(deleteBtn);

        JButton activateBtn = new JButton("Activate Selected");
        activateBtn.setBackground(StyleConstants.ACCENT_COLOR);
        activateBtn.addActionListener(e -> activateUser());
        bottomPanel.add(activateBtn);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.setBackground(StyleConstants.ACCENT_COLOR);
        refreshBtn.addActionListener(e -> loadUsers());
        bottomPanel.add(refreshBtn);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    // ---------------------- BUSINESS LOGIC CALLS ----------------------

    private void loadUsers() {
        tableModel.setRowCount(0);

        List<Map<String, Object>> users = userService.loadUsers();

        for (Map<String, Object> u : users) {
            tableModel.addRow(new Object[]{
                    u.get("user_id"),
                    u.get("username"),
                    u.get("role"),
                    u.get("password"),
                    u.get("status")
            });
        }
    }

    private void addUser() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and Password cannot be empty");
            return;
        }

        if (userService.isUsernameTaken(username)) {
            JOptionPane.showMessageDialog(this, "Username already exists");
            return;
        }

        boolean success = userService.addUser(username, password);

        if (success) {
            JOptionPane.showMessageDialog(this, "User Added Successfully");
            loadUsers();
        } else {
            JOptionPane.showMessageDialog(this, "Error adding user");
        }
    }

    private void deactivateUser() {
        int row = userTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a user");
            return;
        }

        String role = (String) tableModel.getValueAt(row, 2);
        String status = (String) tableModel.getValueAt(row, 4);
        int userId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());

        if (role.equals("admin")) {
            JOptionPane.showMessageDialog(this, "Admin cannot be deactivated");
            return;
        }

        if (status.equals("inactive")) {
            JOptionPane.showMessageDialog(this, "User already inactive");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Deactivate user?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        boolean success = userService.deactivateUser(userId);

        if (success) {
            JOptionPane.showMessageDialog(this, "User Deactivated");
            loadUsers();
        } else {
            JOptionPane.showMessageDialog(this, "Error deactivating user");
        }
    }

    private void deleteUser() {
        int row = userTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a user");
            return;
        }

        String role = (String) tableModel.getValueAt(row, 2);
        int userId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());

        if (role.equals("admin")) {
            JOptionPane.showMessageDialog(this, "Admin cannot be deleted");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Delete user?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        boolean success = userService.deleteUser(userId);

        if (success) {
            JOptionPane.showMessageDialog(this, "User Deleted");
            loadUsers();
        } else {
            JOptionPane.showMessageDialog(this, "Error deleting user");
        }
    }

    private void activateUser() {
        int row = userTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a user");
            return;
        }

        String status = (String) tableModel.getValueAt(row, 4);
        int userId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());

        if (status.equals("active")) {
            JOptionPane.showMessageDialog(this, "User already active");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Activate user?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        boolean success = userService.activateUser(userId);

        if (success) {
            JOptionPane.showMessageDialog(this, "User Activated");
            loadUsers();
        } else {
            JOptionPane.showMessageDialog(this, "Error activating user");
        }
    }
}
