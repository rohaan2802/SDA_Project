package Business_Logic;

import java.util.List;
import java.util.Map;

public interface UserService {

    // Load all users (for the table)
    List<Map<String, Object>> loadUsers();

    // Add new staff user
    boolean addUser(String username, String password);

    // Deactivate user
    boolean deactivateUser(int userId);

    // Delete user
    boolean deleteUser(int userId);

    // Activate user
    boolean activateUser(int userId);

    // Check if username already exists
    boolean isUsernameTaken(String username);
}
