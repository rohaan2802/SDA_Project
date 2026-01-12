package com.inventory.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainFrame extends JFrame {
    private JPanel sidePanel;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    private JLabel userLabel;
    private String currentUser = "Admin";
    
    // Panels for different modules
    private DashboardPanel dashboardPanel;
    private ProductManagementPanel productPanel;
    private VendorManagementPanel vendorPanel;
    private BranchManagementPanel branchPanel;
    private StockManagementPanel stockPanel;
    private SalesPanel salesPanel;
    private ReportsPanel reportsPanel;
    private UserManagementPanel userPanel;
    
    public MainFrame() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Inventory Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 800);
        setLocationRelativeTo(null);
        
        // Main container
        Container container = getContentPane();
        container.setLayout(new BorderLayout(0, 0));
        
        // Top Panel (Header)
        JPanel topPanel = createTopPanel();
        container.add(topPanel, BorderLayout.NORTH);
        
        // Side Panel (Navigation)
        sidePanel = createSidePanel();
        container.add(sidePanel, BorderLayout.WEST);
        
        // Content Panel (Main Content Area)
        contentPanel = new JPanel();
        cardLayout = new CardLayout();
        contentPanel.setLayout(cardLayout);
        
        // Initialize all panels
        dashboardPanel = new DashboardPanel();
        productPanel = new ProductManagementPanel();
        vendorPanel = new VendorManagementPanel();
        branchPanel = new BranchManagementPanel();
        stockPanel = new StockManagementPanel();
        salesPanel = new SalesPanel();
        reportsPanel = new ReportsPanel();
        userPanel = new UserManagementPanel();
        
        // Add panels to card layout
        contentPanel.add(dashboardPanel, "Dashboard");
        contentPanel.add(productPanel, "Products");
        contentPanel.add(vendorPanel, "Vendors");
        contentPanel.add(branchPanel, "Branches");
        contentPanel.add(stockPanel, "Stock");
        contentPanel.add(salesPanel, "Sales");
        contentPanel.add(reportsPanel, "Reports");
        contentPanel.add(userPanel, "Users");
        
        container.add(contentPanel, BorderLayout.CENTER);
        
        // Show dashboard by default
        cardLayout.show(contentPanel, "Dashboard");
    }
    
    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(41, 128, 185));
        panel.setPreferredSize(new Dimension(0, 60));
        
        // Title
        JLabel titleLabel = new JLabel("  Inventory Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        panel.add(titleLabel, BorderLayout.WEST);
        
        // User info panel
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.setOpaque(false);
        
        userLabel = new JLabel("👤 " + currentUser + "  ");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(Color.WHITE);
        userPanel.add(userLabel);
        
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBackground(new Color(231, 76, 60));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> logout());
        userPanel.add(logoutBtn);
        
        panel.add(userPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createSidePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(52, 73, 94));
        panel.setPreferredSize(new Dimension(220, 0));
        
        // Add menu items
        addMenuItem(panel, "📊 Dashboard", "Dashboard");
        addMenuItem(panel, "📦 Products", "Products");
        addMenuItem(panel, "🏢 Vendors", "Vendors");
        addMenuItem(panel, "🏪 Branches", "Branches");
        addMenuItem(panel, "📋 Stock Management", "Stock");
        addMenuItem(panel, "💰 Sales / POS", "Sales");
        addMenuItem(panel, "📈 Reports", "Reports");
        addMenuItem(panel, "👥 User Management", "Users");
        
        // Add glue to push items to top
        panel.add(Box.createVerticalGlue());
        
        return panel;
    }
    
    private void addMenuItem(JPanel panel, String text, String panelName) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(220, 50));
        button.setBackground(new Color(52, 73, 94));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        button.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(44, 62, 80));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(52, 73, 94));
            }
        });
        
        button.addActionListener(e -> {
            cardLayout.show(contentPanel, panelName);
        });
        
        panel.add(button);
    }
    
    private void logout() {
        int choice = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to logout?", 
            "Confirm Logout", 
            JOptionPane.YES_NO_OPTION);
        
        if (choice == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginFrame().setVisible(true);
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}