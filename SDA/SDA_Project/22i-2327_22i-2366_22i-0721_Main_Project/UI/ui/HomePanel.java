package inventory.ui;

import UI.db.DBHandler;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class HomePanel extends JPanel {

    private final String userRole;

    // Value labels must be fields so we can update them later
    private JLabel totalProductsValue;
    private JLabel lowStockValue;
    private JLabel todaySalesValue;
    private JLabel suppliersValue;

    public HomePanel(String userRole) {
        this.userRole = userRole;
        initComponents();
        refreshStats(); // initial load
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // =========================
        // TOP: Welcome Message
        // =========================
        JLabel welcome = new JLabel("Welcome, " + userRole.toUpperCase() + "!");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcome.setForeground(StyleConstants.PRIMARY_COLOR);
        welcome.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        add(welcome, BorderLayout.NORTH);

        // =========================
        // CENTER: Stats Panel
        // =========================
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        statsPanel.setOpaque(false);

        // Create cards with EMPTY values first (will refresh from DB)
        totalProductsValue = new JLabel("-");
        lowStockValue      = new JLabel("-");
        todaySalesValue    = new JLabel("-");
        suppliersValue     = new JLabel("-");

        statsPanel.add(createStatCard("Total Products", totalProductsValue, new Color(52, 152, 219)));
        statsPanel.add(createStatCard("Low Stock Items", lowStockValue, new Color(231, 76, 60)));
        statsPanel.add(createStatCard("Today's Sales (Units)", todaySalesValue, new Color(46, 204, 113)));
        statsPanel.add(createStatCard("Total Suppliers", suppliersValue, new Color(155, 89, 182)));

        add(statsPanel, BorderLayout.CENTER);
    }

    /**
     * CALL THIS whenever Dashboard/Home is opened.
     * It reloads values from DB and updates labels.
     */
    public void refreshStats() {
        // Use SwingWorker so UI doesn’t freeze during DB call
        SwingWorker<Void, Void> worker = new SwingWorker<>() {
            String totalProducts;
            String lowStockItems;
            String todaySales;
            String totalSuppliers;

            @Override
            protected Void doInBackground() {
                totalProducts = fetchSingleValue(
                        "SELECT COUNT(*) FROM products", "0"
                );

                lowStockItems = fetchSingleValue(
                        "SELECT COUNT(*) FROM products " +
                                "WHERE stock_quantity <= low_stock_threshold", "0"
                );

                todaySales = fetchSingleValue(
                        "SELECT IFNULL(SUM(quantity), 0) FROM stock_outflow " +
                                "WHERE reason='Sale' AND DATE(outflow_date)=CURDATE()", "0"
                );

                totalSuppliers = fetchSingleValue(
                        "SELECT COUNT(*) FROM suppliers", "0"
                );

                return null;
            }

            @Override
            protected void done() {
                totalProductsValue.setText(totalProducts);
                lowStockValue.setText(lowStockItems);
                todaySalesValue.setText(todaySales);
                suppliersValue.setText(totalSuppliers);

                revalidate();
                repaint();
            }
        };

        worker.execute();
    }

    // =====================================================
    // Stat Card UI (takes a JLabel for live updating)
    // =====================================================
    private JPanel createStatCard(String title, JLabel valueLabel, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(30, 20, 30, 20)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(new Color(127, 140, 141));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        valueLabel.setForeground(color);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(titleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        card.add(valueLabel);

        return card;
    }

    // =====================================================
    // Fetch one DB value safely
    // =====================================================
    private String fetchSingleValue(String sql, String fallback) {
        try (Connection con = DBHandler.getInstance().getConnection();
             Statement st = con != null ? con.createStatement() : null) {

            if (con == null || st == null) return fallback;

            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) return rs.getString(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return fallback;
    }
}
