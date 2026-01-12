package Business_Logic;

import UI.db.DBHandler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReportsServiceImpl implements ReportsService {

    @Override
    public String generateStockReport() {
        String query = "SELECT COUNT(product_id) AS total_items, " +
                "SUM(stock_quantity * price) AS total_value, " +
                "SUM(CASE WHEN stock_quantity < low_stock_threshold THEN 1 ELSE 0 END) AS low_stock " +
                "FROM products";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                int totalItems = rs.getInt("total_items");
                double totalValue = rs.getDouble("total_value");
                int lowStock = rs.getInt("low_stock");

                return "Total Items: " + totalItems + "\n" +
                        "Total Inventory Value: $" + totalValue + "\n" +
                        "Low Stock Items: " + lowStock;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return "Error generating stock report.";
        }

        return "No data available.";
    }

    @Override
    public String generatePurchaseReport(String startDate, String endDate) {
        String query = "SELECT inflow_date, product_name, quantity_received, supplier_name " +
                "FROM stock_inflow " +
                "JOIN products ON stock_inflow.product_id = products.product_id " +
                "JOIN suppliers ON stock_inflow.supplier_id = suppliers.supplier_id " +
                "WHERE inflow_date BETWEEN ? AND ? " +
                "ORDER BY inflow_date ASC";

        StringBuilder report = new StringBuilder();

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, startDate);
            ps.setString(2, endDate);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String date = rs.getString("inflow_date");
                String product = rs.getString("product_name");
                int qty = rs.getInt("quantity_received");
                String supplier = rs.getString("supplier_name");

                report.append("Date: ").append(date)
                        .append(" | Product: ").append(product)
                        .append(" | Quantity: ").append(qty)
                        .append(" | Supplier: ").append(supplier)
                        .append("\n");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return "Error generating purchase report.";
        }

        return report.length() > 0 ? report.toString() : "No purchase records found for this date range.";
    }
}
