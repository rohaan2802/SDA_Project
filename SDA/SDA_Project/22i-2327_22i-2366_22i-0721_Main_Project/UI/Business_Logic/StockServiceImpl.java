/*
package Business_Logic;

import UI.db.DBHandler;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StockServiceImpl implements StockService {

    // To store mapped IDs (same behavior UI had)
    private List<Integer> cachedProductIds = new ArrayList<>();
    private List<Integer> cachedSupplierIds = new ArrayList<>();

    // --------------------------------------------------------------
    //                     LOAD PRODUCTS
    // --------------------------------------------------------------
    @Override
    public List<String> loadProducts() {
        List<String> productNames = new ArrayList<>();
        cachedProductIds.clear();

        String sql = "SELECT product_id, product_name FROM products ORDER BY product_name";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                cachedProductIds.add(rs.getInt("product_id"));
                productNames.add(rs.getString("product_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return productNames;
    }

    @Override
    public List<Integer> loadProductIds() {
        return cachedProductIds;
    }

    // --------------------------------------------------------------
    //                     LOAD SUPPLIERS
    // --------------------------------------------------------------
    @Override
    public List<String> loadSuppliers() {
        List<String> supplierNames = new ArrayList<>();
        cachedSupplierIds.clear();

        String sql = "SELECT supplier_id, supplier_name FROM suppliers ORDER BY supplier_name";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                cachedSupplierIds.add(rs.getInt("supplier_id"));
                supplierNames.add(rs.getString("supplier_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return supplierNames;
    }

    @Override
    public List<Integer> loadSupplierIds() {
        return cachedSupplierIds;
    }

    // --------------------------------------------------------------
    //                 RECORD STOCK INFLOW
    // --------------------------------------------------------------
    @Override
    public boolean recordStockInflow(int productId,
                                     int quantityReceived,
                                     int supplierId,
                                     String date) {

        String updateStockSql =
                "UPDATE products SET stock_quantity = stock_quantity + ? WHERE product_id = ?";

        String insertInflowSql =
                "INSERT INTO stock_inflow (product_id, quantity_received, supplier_id) VALUES (?, ?, ?)";

        String insertSupplierProductSql =
                "INSERT INTO supplier_products (supplier_id, product_id, date_added) VALUES (?, ?, ?)";

        try (Connection conn = DBHandler.getInstance().getConnection()) {

            // Update stock
            try (PreparedStatement ps = conn.prepareStatement(updateStockSql)) {
                ps.setInt(1, quantityReceived);
                ps.setInt(2, productId);
                ps.executeUpdate();
            }

            // Insert inflow log
            try (PreparedStatement ps = conn.prepareStatement(insertInflowSql)) {
                ps.setInt(1, productId);
                ps.setInt(2, quantityReceived);
                ps.setInt(3, supplierId);
                ps.executeUpdate();
            }

            // Insert supplier-products map
            try (PreparedStatement ps = conn.prepareStatement(insertSupplierProductSql)) {
                ps.setInt(1, supplierId);
                ps.setInt(2, productId);
                ps.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
                ps.executeUpdate();
            }

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // --------------------------------------------------------------
    //                 RECORD STOCK OUTFLOW
    // --------------------------------------------------------------
    @Override
    public boolean recordStockOutflow(int productId,
                                      int quantity,
                                      String reason) {

        String insertOutflowSql =
                "INSERT INTO stock_outflow (product_id, quantity, reason) VALUES (?, ?, ?)";

        String updateStockSql =
                "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ?";

        try (Connection conn = DBHandler.getInstance().getConnection()) {

            // Insert outflow record
            try (PreparedStatement ps = conn.prepareStatement(insertOutflowSql)) {
                ps.setInt(1, productId);
                ps.setInt(2, quantity);
                ps.setString(3, reason);
                ps.executeUpdate();
            }

            // Decrease stock
            try (PreparedStatement ps = conn.prepareStatement(updateStockSql)) {
                ps.setInt(1, quantity);
                ps.setInt(2, productId);
                ps.executeUpdate();
            }

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // --------------------------------------------------------------
    //                     LOAD LOW STOCK ITEMS
    // --------------------------------------------------------------
    @Override
    public List<LowStockItem> loadLowStockItems() {
        List<LowStockItem> list = new ArrayList<>();

        String sql =
                "SELECT p.product_id, p.product_name, p.stock_quantity, p.low_stock_threshold " +
                        "FROM products p " +
                        "WHERE p.stock_quantity <= p.low_stock_threshold";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int productId = rs.getInt("product_id");
                String productName = rs.getString("product_name");
                int stock = rs.getInt("stock_quantity");
                int threshold = rs.getInt("low_stock_threshold");
                String status = (stock <= threshold) ? "CRITICAL" : "OK";

                list.add(new LowStockItem(productId, productName, stock, threshold, status));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // --------------------------------------------------------------
    //                     CREATE REORDER REQUEST
    // --------------------------------------------------------------
    @Override
    public boolean createReorderRequest(int productId,
                                        int supplierId,
                                        int requestedQty) {

        String sql =
                "INSERT INTO reorder_requests (product_id, supplier_id, requested_quantity, status) " +
                        "VALUES (?, ?, ?, 'PENDING')";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.setInt(2, supplierId);
            ps.setInt(3, requestedQty);
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
*/

package Business_Logic;

import UI.db.DBHandler;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StockServiceImpl implements StockService {

    // To store mapped IDs (same behavior UI had)
    private List<Integer> cachedProductIds = new ArrayList<>();
    private List<Integer> cachedSupplierIds = new ArrayList<>();

    // ---------- OBSERVER LIST ----------
    private List<Runnable> stockObservers = new ArrayList<>();

    @Override
    public void addStockObserver(Runnable observer) {
        stockObservers.add(observer);
    }

    @Override
    public void notifyStockObservers() {
        for (Runnable r : stockObservers) {
            try { r.run(); }
            catch (Exception ex) { ex.printStackTrace(); }
        }
    }

    // --------------------------------------------------------------
    //                     LOAD PRODUCTS
    // --------------------------------------------------------------
    @Override
    public List<String> loadProducts() {
        List<String> productNames = new ArrayList<>();
        cachedProductIds.clear();

        String sql = "SELECT product_id, product_name FROM products ORDER BY product_name";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                cachedProductIds.add(rs.getInt("product_id"));
                productNames.add(rs.getString("product_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return productNames;
    }

    @Override
    public List<Integer> loadProductIds() {
        return cachedProductIds;
    }

    // --------------------------------------------------------------
    //                     LOAD SUPPLIERS
    // --------------------------------------------------------------
    @Override
    public List<String> loadSuppliers() {
        List<String> supplierNames = new ArrayList<>();
        cachedSupplierIds.clear();

        String sql = "SELECT supplier_id, supplier_name FROM suppliers ORDER BY supplier_name";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                cachedSupplierIds.add(rs.getInt("supplier_id"));
                supplierNames.add(rs.getString("supplier_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return supplierNames;
    }

    @Override
    public List<Integer> loadSupplierIds() {
        return cachedSupplierIds;
    }

    // --------------------------------------------------------------
    //                 RECORD STOCK INFLOW
    // --------------------------------------------------------------
    @Override
    public boolean recordStockInflow(int productId,
                                     int quantityReceived,
                                     int supplierId,
                                     String date) {

        String updateStockSql =
                "UPDATE products SET stock_quantity = stock_quantity + ? WHERE product_id = ?";

        String insertInflowSql =
                "INSERT INTO stock_inflow (product_id, quantity_received, supplier_id) VALUES (?, ?, ?)";

        String insertSupplierProductSql =
                "INSERT INTO supplier_products (supplier_id, product_id, date_added) VALUES (?, ?, ?)";

        try (Connection conn = DBHandler.getInstance().getConnection()) {

            // Update stock
            try (PreparedStatement ps = conn.prepareStatement(updateStockSql)) {
                ps.setInt(1, quantityReceived);
                ps.setInt(2, productId);
                ps.executeUpdate();
            }

            // Insert inflow log
            try (PreparedStatement ps = conn.prepareStatement(insertInflowSql)) {
                ps.setInt(1, productId);
                ps.setInt(2, quantityReceived);
                ps.setInt(3, supplierId);
                ps.executeUpdate();
            }

            // Insert supplier-products map
            try (PreparedStatement ps = conn.prepareStatement(insertSupplierProductSql)) {
                ps.setInt(1, supplierId);
                ps.setInt(2, productId);
                ps.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
                ps.executeUpdate();
            }

            notifyStockObservers();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // --------------------------------------------------------------
    //                 RECORD STOCK OUTFLOW
    // --------------------------------------------------------------
    @Override
    public boolean recordStockOutflow(int productId,
                                      int quantity,
                                      String reason) {

        String insertOutflowSql =
                "INSERT INTO stock_outflow (product_id, quantity, reason) VALUES (?, ?, ?)";

        String updateStockSql =
                "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ?";

        try (Connection conn = DBHandler.getInstance().getConnection()) {

            // Insert outflow record
            try (PreparedStatement ps = conn.prepareStatement(insertOutflowSql)) {
                ps.setInt(1, productId);
                ps.setInt(2, quantity);
                ps.setString(3, reason);
                ps.executeUpdate();
            }

            // Decrease stock
            try (PreparedStatement ps = conn.prepareStatement(updateStockSql)) {
                ps.setInt(1, quantity);
                ps.setInt(2, productId);
                ps.executeUpdate();
            }

            notifyStockObservers();  // 🔥 NOTIFY CHANGE
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // --------------------------------------------------------------
    //                     LOAD LOW STOCK ITEMS
    // --------------------------------------------------------------
    @Override
    public List<LowStockItem> loadLowStockItems() {
        List<LowStockItem> list = new ArrayList<>();

        String sql =
                "SELECT p.product_id, p.product_name, p.stock_quantity, p.low_stock_threshold " +
                        "FROM products p " +
                        "WHERE p.stock_quantity <= p.low_stock_threshold";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int productId = rs.getInt("product_id");
                String productName = rs.getString("product_name");
                int stock = rs.getInt("stock_quantity");
                int threshold = rs.getInt("low_stock_threshold");
                String status = (stock <= threshold) ? "CRITICAL" : "OK";

                list.add(new LowStockItem(productId, productName, stock, threshold, status));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // --------------------------------------------------------------
    //                     CREATE REORDER REQUEST
    // --------------------------------------------------------------
    @Override
    public boolean createReorderRequest(int productId,
                                        int supplierId,
                                        int requestedQty) {

        String sql =
                "INSERT INTO reorder_requests (product_id, supplier_id, requested_quantity, status) " +
                        "VALUES (?, ?, ?, 'PENDING')";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.setInt(2, supplierId);
            ps.setInt(3, requestedQty);
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
