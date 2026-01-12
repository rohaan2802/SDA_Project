package inventory.ui;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class DashboardPanel extends JPanel {
    private MainFrame mainFrame;
    private String userRole;
    private JPanel contentPanel;
    private CardLayout contentLayout;
    private Map<String, JButton> navButtons;

    public DashboardPanel(MainFrame mainFrame, String userRole) {
        this.mainFrame = mainFrame;
        this.userRole = userRole;
        this.navButtons = new HashMap<>();

        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = createSidebar();
        add(sidebar, BorderLayout.WEST);

        // Content Area
        contentLayout = new CardLayout();
        contentPanel = new JPanel(contentLayout);
        contentPanel.setBackground(Color.WHITE);
        
        // Add Panels
        contentPanel.add(new HomePanel(userRole), "HOME");
        
        if (userRole.equals("Admin")) {
            contentPanel.add(new ProductManagementPanel(), "PRODUCTS");
            contentPanel.add(new SupplierPanel(), "SUPPLIERS");
            contentPanel.add(new ReportsPanel(), "REPORTS");
            contentPanel.add(new UserManagementPanel(), "USERS");
        }
        
        // Stock panel is for both but might have different permissions (though use cases say Staff does inflow/outflow, Admin does alerts/monitoring. Actually Use Case 4,5 are Staff. Use Case 6 is Admin/Staff. Admin also needs to see stock. So both can access Stock panel).
        contentPanel.add(new StockManagementPanel(userRole), "STOCK");

        // Search is also for both (Use Case 10). I'll put it in Products for Admin, but for Staff maybe a separate Search or inside Stock?
        // Use Case 10 says Admin/Staff.
        // If Staff, they might not have "Product Management" full suite.
        // I'll add a specific SearchPanel for Staff if needed, or just reuse ProductManagementPanel but disable edit features.
        // For simplicity, let's give Staff a "Search Product" button that goes to a search-only panel.
        if (userRole.equals("Staff")) {
             contentPanel.add(new ProductSearchPanel(), "SEARCH");
        }

        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(StyleConstants.SIDEBAR_COLOR);
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // User Info
        JLabel userLabel = new JLabel("User: " + userRole);
        userLabel.setForeground(StyleConstants.SIDEBAR_TEXT_COLOR);
        userLabel.setFont(StyleConstants.BUTTON_FONT);
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(userLabel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 30)));

        // Navigation Buttons
        addNavButton(sidebar, "Dashboard", "HOME");
        
        if (userRole.equals("Admin")) {
            addNavButton(sidebar, "Product Management", "PRODUCTS");
            addNavButton(sidebar, "Stock Management", "STOCK");
            addNavButton(sidebar, "Supplier Management", "SUPPLIERS");
            addNavButton(sidebar, "Reports", "REPORTS");
            addNavButton(sidebar, "User Management", "USERS");
        } else {
            addNavButton(sidebar, "Stock Operations", "STOCK");
            addNavButton(sidebar, "Search Products", "SEARCH");
        }

        sidebar.add(Box.createVerticalGlue());

        // Logout
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutBtn.setMaximumSize(new Dimension(200, 40));
        logoutBtn.setBackground(StyleConstants.ACCENT_COLOR);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.addActionListener(e -> mainFrame.logout());
        sidebar.add(logoutBtn);

        return sidebar;
    }

    private void addNavButton(JPanel sidebar, String text, String cardName) {
        JButton btn = new JButton(text);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(200, 40));
        btn.setBackground(StyleConstants.SIDEBAR_COLOR);
        btn.setForeground(StyleConstants.SIDEBAR_TEXT_COLOR);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        btn.setFont(StyleConstants.REGULAR_FONT);
        
        btn.addActionListener(e -> contentLayout.show(contentPanel, cardName));
        
        // Hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(StyleConstants.SECONDARY_COLOR);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(StyleConstants.SIDEBAR_COLOR);
            }
        });

        sidebar.add(btn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
    }
}
