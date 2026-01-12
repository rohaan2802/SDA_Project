package Business_Logic;

import UI.db.DBHandler;
import java.sql.*;
import java.util.*;

public class ProductServiceImpl implements ProductService {

    // ------------------------------------------
    // CATEGORY FUNCTIONS
    // ------------------------------------------

    @Override
    public List<String> loadAllCategoryNames() {
        List<String> categories = new ArrayList<>();
        String sql = "SELECT category_name FROM categories ORDER BY category_id ASC";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                categories.add(rs.getString("category_name"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return categories;
    }

    @Override
    public Map<String, Integer> loadCategoryNameIdMap() {
        Map<String, Integer> map = new LinkedHashMap<>();
        String sql = "SELECT category_id, category_name FROM categories ORDER BY category_id ASC";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                map.put(rs.getString("category_name"), rs.getInt("category_id"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return map;
    }

    @Override
    public boolean addCategory(String categoryName) {
        String sql = "INSERT INTO categories (category_name) VALUES (?)";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categoryName);
            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            return false;
        }
    }

    @Override
    public boolean deleteCategory(int categoryId) {
        String sql = "DELETE FROM categories WHERE category_id = ?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, categoryId);
            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            return false;
        }
    }

    // ------------------------------------------
    // ADD PRODUCT
    // ------------------------------------------

    @Override
    public boolean saveProduct(String name, double price, int stock, int categoryId) {
        int newId = findAvailableProductId();
        if (newId == -1) return false;

        String sql = "INSERT INTO products (product_id, product_name, category_id, price, stock_quantity) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, newId);
            ps.setString(2, name);
            ps.setInt(3, categoryId);
            ps.setDouble(4, price);
            ps.setInt(5, stock);

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            return false;
        }
    }

    @Override
    public boolean isProductNameDuplicate(String productName) {
        String sql = "SELECT COUNT(*) FROM products WHERE product_name = ?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, productName);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    @Override
    public int findAvailableProductId() {
        String sql = "SELECT product_id FROM products ORDER BY product_id ASC";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int expected = 1;
            while (rs.next()) {
                int id = rs.getInt("product_id");
                if (id != expected) return expected;
                expected++;
            }
            return expected;

        } catch (Exception ex) {
            return -1;
        }
    }

    // ------------------------------------------
    // DELETE PRODUCT
    // ------------------------------------------

    @Override
    public boolean deleteProduct(int productId) {
        String sql = "DELETE FROM products WHERE product_id = ?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, productId);
            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            return false;
        }
    }

    @Override
    public void shiftProductIdsAfterDelete(int deletedId) {
        String sql = "UPDATE products SET product_id = product_id - 1 WHERE product_id > ?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, deletedId);
            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // ------------------------------------------
    // PRODUCT SEARCH
    // ------------------------------------------

    @Override
    public List<Map<String, Object>> searchProducts(String keyword) {
        List<Map<String, Object>> result = new ArrayList<>();

        String baseQuery = """
            SELECT p.product_id, p.product_name, c.category_name, p.price, p.stock_quantity
            FROM products p
            LEFT JOIN categories c ON p.category_id = c.category_id
        """;

        String sql = keyword == null || keyword.trim().isEmpty()
                ? baseQuery + " ORDER BY p.product_id ASC"
                : baseQuery + " WHERE p.product_name LIKE ? OR c.category_name LIKE ? ORDER BY p.product_id ASC";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (keyword != null && !keyword.trim().isEmpty()) {
                String like = "%" + keyword + "%";
                ps.setString(1, like);
                ps.setString(2, like);
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("id", rs.getInt("product_id"));
                row.put("name", rs.getString("product_name"));
                row.put("category", rs.getString("category_name"));
                row.put("price", rs.getDouble("price"));
                row.put("stock", rs.getInt("stock_quantity"));
                result.add(row);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return result;
    }

    @Override
    public List<String> getSearchSuggestions(String prefix) {
        List<String> list = new ArrayList<>();

        String sql = "SELECT product_name FROM products WHERE product_name LIKE ? ORDER BY product_id ASC LIMIT 50";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, prefix + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("product_name"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }

    // ------------------------------------------
    // UPDATE PRODUCT
    // ------------------------------------------

    @Override
    public Map<String, Object> loadProductById(int productId) {
        String sql = """
            SELECT product_id, product_name, category_id, price
            FROM products WHERE product_id = ?
            """;

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", rs.getInt("product_id"));
                map.put("name", rs.getString("product_name"));
                map.put("categoryId", rs.getInt("category_id"));
                map.put("price", rs.getDouble("price"));
                return map;
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean updateProduct(int productId, String newName, int newCategoryId, double newPrice) {
        String sql = "UPDATE products SET product_name=?, category_id=?, price=? WHERE product_id=?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newName);
            ps.setInt(2, newCategoryId);
            ps.setDouble(3, newPrice);
            ps.setInt(4, productId);

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            return false;
        }
    }

    @Override
    public List<Product> getAllProductsSortedByName() {
        List<Product> list = new ArrayList<>();

        String sql = "SELECT product_id, product_name, category_id, price, stock_quantity " +
                "FROM products ORDER BY product_name ASC";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product p = new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getInt("category_id"),
                        rs.getDouble("price"),
                        rs.getInt("stock_quantity")
                );
                list.add(p);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }

    @Override
    public void resetCategoryAutoIncrement() {
        String sql = "SELECT MAX(category_id) FROM categories";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                int maxId = rs.getInt(1);
                String resetSql = "ALTER TABLE categories AUTO_INCREMENT = ?";
                try (PreparedStatement resetPs = conn.prepareStatement(resetSql)) {
                    resetPs.setInt(1, maxId + 1);
                    resetPs.executeUpdate();
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public List<Map<String, Object>> loadCategorySummary() {
        List<Map<String, Object>> list = new ArrayList<>();

        String sql = "SELECT c.category_id, c.category_name, " +
                "       COUNT(p.product_id) AS product_count " +
                "FROM categories c " +
                "LEFT JOIN products p ON c.category_id = p.category_id " +
                "GROUP BY c.category_id, c.category_name " +
                "ORDER BY c.category_id ASC";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("category_id", rs.getInt("category_id"));
                row.put("category_name", rs.getString("category_name"));
                row.put("product_count", rs.getInt("product_count"));
                list.add(row);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }

}
