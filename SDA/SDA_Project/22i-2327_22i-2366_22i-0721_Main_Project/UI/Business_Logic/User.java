package Business_Logic.Models;

public class User {

    private int userId;
    private String username;
    private String role;
    private String password;
    private String status;

    public User() {
    }

    public User(int userId, String username, String role, String password, String status) {
        this.userId = userId;
        this.username = username;
        this.role = role;
        this.password = password;
        this.status = status;
    }

    // Getters & Setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
