package UI.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBHandler {

    private static final String URL =
            "jdbc:mysql://localhost:3306/INVENTORY_MANAGEMENT?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "root123";

    // ------------------------------
    // 1. SINGLETON INSTANCE
    // ------------------------------
    private static DBHandler instance;

    // Private constructor to prevent instantiation
    private DBHandler() {}

    // Thread-safe Lazy Initialization
    public static synchronized DBHandler getInstance() {
        if (instance == null) {
            instance = new DBHandler();
        }
        return instance;
    }

    // ------------------------------
    // 2. GET NEW CONNECTION
    // ------------------------------
    public Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
