package Business_Logic;

import UI.db.DBHandler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginServiceImpl implements LoginService {

    @Override
    public String validateCredentials(String username, String password) {
        String sql = "SELECT role FROM users WHERE username=? AND password=?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Return the user's role
                return rs.getString("role").toLowerCase();
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return null; // Invalid credentials
    }

    @Override
    public boolean isUserActive(String username) {
        String sql = "SELECT status FROM users WHERE username=?";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String status = rs.getString("status");
                return "active".equalsIgnoreCase(status);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return false; // User not found or error occurred
    }
}
