package inventory.ui;

import Business_Logic.LoginService;
import Business_Logic.LoginServiceImpl;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginPanel extends JPanel {

    private MainFrame mainFrame;
    private JTextField usernameField;
    private JPasswordField passwordField;

    private LoginService loginService; // Business logic service

    public LoginPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        this.loginService = new LoginServiceImpl(); // Inject service

        setLayout(new GridBagLayout());
        setBackground(StyleConstants.BACKGROUND_COLOR);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel titleLabel = new JLabel("Login");
        titleLabel.setFont(StyleConstants.HEADER_FONT);
        titleLabel.setForeground(StyleConstants.PRIMARY_COLOR);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        // Username
        gbc.gridy++;
        gbc.gridwidth = 1;
        add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        usernameField = new JTextField(15);
        add(usernameField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        add(passwordField, gbc);

        // Login Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        JButton loginButton = new JButton("Login");
        loginButton.setBackground(StyleConstants.ACCENT_COLOR);
        loginButton.setForeground(Color.BLACK);
        loginButton.setFont(StyleConstants.BUTTON_FONT);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        loginButton.addActionListener(this::handleLogin);

        add(loginButton, gbc);
    }

    // ---------------------------------------------------------------------
    // LOGIN LOGIC (UI → Service → MainFrame)
    // ---------------------------------------------------------------------
    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        // Validate inputs
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password.");
            return;
        }

        // 1. Validate credentials through service
        String role = loginService.validateCredentials(username, password);

        if (role == null) {
            JOptionPane.showMessageDialog(this, "Invalid credentials.",
                    "Login Error", JOptionPane.ERROR_MESSAGE);
            resetFields();
            return;
        }

        // 2. Check if user is active
        boolean active = loginService.isUserActive(username);

        if (!active) {
            JOptionPane.showMessageDialog(this,
                    "Your account is not active. Please contact support.",
                    "Account Inactive", JOptionPane.WARNING_MESSAGE);
            resetFields();
            return;
        }

        // 3. SUCCESS → Go to dashboard
        mainFrame.showDashboard(role);

        // Reset fields
        resetFields();
    }

    // Reset fields after login attempt
    private void resetFields() {
        usernameField.setText("");
        passwordField.setText("");
    }
}
