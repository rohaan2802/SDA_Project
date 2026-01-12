package Business_Logic;

import UI.db.DBHandler;

import java.sql.*;
import java.util.*;

public class UserServiceImpl implements UserService {

    @Override
    public List<Map<String, Object>> loadUsers() {
        List<Map<String, Object>> users = new ArrayList<>();

        String sql = "SELECT user_id, username, role, password, status FROM users";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> user = new HashMap<>();
                user.put("user_id", rs.getInt("user_id"));
                user.put("username", rs.getString("username"));
                user.put("role", rs.getString("role"));
                user.put("password", rs.getString("password"));
                user.put("status", rs.getString("status"));
                users.add(user);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return users;
    }

    @Override
    public boolean addUser(String username, String password) {
        // First check if username already exists
        String checkSql = "SELECT COUNT(*) FROM users WHERE username = ?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(checkSql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                return false; // Username exists
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }

        // Insert new user with default role = staff, status = active
        String insertSql = "INSERT INTO users (username, role, status, password) VALUES (?, 'staff', 'active', ?)";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(insertSql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ps.executeUpdate();

            return true;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deactivateUser(int userId) {
        String sql = "UPDATE users SET status = 'inactive' WHERE user_id = ?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteUser(int userId) {
        String sql = "DELETE FROM users WHERE user_id = ?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean activateUser(int userId) {
        String sql = "UPDATE users SET status = 'active' WHERE user_id = ?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean isUsernameTaken(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            return rs.next() && rs.getInt(1) > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return true; // Assume taken if error occurs
        }
    }
}
