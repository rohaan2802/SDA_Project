package inventory.ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public MainFrame() {
        setTitle("Inventory & Stock Management System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add Login Panel
        LoginPanel loginPanel = new LoginPanel(this);
        mainPanel.add(loginPanel, "LOGIN");

        add(mainPanel);
        
        // Start with Login
        cardLayout.show(mainPanel, "LOGIN");
    }

    public void showDashboard(String userRole) {
        // Create Dashboard Panel dynamically to set role
        DashboardPanel dashboardPanel = new DashboardPanel(this, userRole);
        mainPanel.add(dashboardPanel, "DASHBOARD");
        cardLayout.show(mainPanel, "DASHBOARD");
    }

    public void logout() {
        cardLayout.show(mainPanel, "LOGIN");
        // Optionally remove dashboard to reset state
    }
}
