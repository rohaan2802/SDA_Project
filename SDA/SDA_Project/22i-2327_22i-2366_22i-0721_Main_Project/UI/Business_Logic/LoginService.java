package Business_Logic;

public interface LoginService {

    // Validate username + password and return role if correct, otherwise null
    String validateCredentials(String username, String password);

    // Check if a user is active
    boolean isUserActive(String username);

}
