public class UserAccount {
    private final int userId;
    private final String fullName;
    private final String username;
    private final String password;
    private final String role;

    public UserAccount(int userId, String fullName, String username, String password, String role) {
        this.userId = userId;
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public int getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getUsername() { return username; }
    public String getRole() { return role; }

    public boolean login(String enteredUsername, String enteredPassword) {
        return username.equals(enteredUsername) && password.equals(enteredPassword);
    }

    public void logout() { }

    public String displayMenu() {
        return role + " Menu";
    }
}
