package inventory.ui;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import Business_Logic.ProductService;
import Business_Logic.ProductServiceImpl;

public class DashboardPanel extends JPanel {
    private MainFrame mainFrame;
    private String userRole;
    private JPanel contentPanel;
    private CardLayout contentLayout;

    private HomePanel homePanel;   // ✅ keep reference

    private final ProductService productService = new ProductServiceImpl();

    public DashboardPanel(MainFrame mainFrame, String userRole) {
        this.mainFrame = mainFrame;
        this.userRole = userRole.toLowerCase();

        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = createSidebar();
        add(sidebar, BorderLayout.WEST);

        // Content Area
        contentLayout = new CardLayout();
        contentPanel = new JPanel(contentLayout);
        contentPanel.setBackground(Color.WHITE);

        // ✅ Create HomePanel once and reuse
        homePanel = new HomePanel(userRole);
        contentPanel.add(homePanel, "HOME");

        if (userRole.equalsIgnoreCase("admin")) {
            contentPanel.add(new ProductManagementPanel(), "PRODUCTS");
            contentPanel.add(new SupplierPanel(), "SUPPLIERS");
            contentPanel.add(new ReportsPanel(), "REPORTS");
            contentPanel.add(new UserManagementPanel(), "USERS");
        }

        contentPanel.add(new StockManagementPanel(userRole), "STOCK");

        if (userRole.equalsIgnoreCase("staff")) {
            contentPanel.add(new ProductSearchPanel(productService), "SEARCH");
        }

        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(StyleConstants.SIDEBAR_COLOR);
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel userLabel = new JLabel("User: " + userRole);
        userLabel.setForeground(StyleConstants.SIDEBAR_TEXT_COLOR);
        userLabel.setFont(StyleConstants.BUTTON_FONT);
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebar.add(userLabel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 30)));

        // ✅ Dashboard/Home button refreshes before show
        addNavButton(sidebar, "Dashboard", "HOME");

        if (userRole.equals("admin")) {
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

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutBtn.setMaximumSize(new Dimension(200, 40));
        logoutBtn.setBackground(StyleConstants.ACCENT_COLOR);
        logoutBtn.setForeground(Color.BLACK);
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

        btn.addActionListener(e -> {
            // ✅ refresh HomePanel every time Dashboard clicked
            if ("HOME".equals(cardName)) {
                homePanel.refreshStats();
            }
            contentLayout.show(contentPanel, cardName);
        });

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
