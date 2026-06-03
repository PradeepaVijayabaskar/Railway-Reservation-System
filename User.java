public class User {
    private String username;
    private String passwordHash;
    private String fullName;
    private String role;

    public User(String username, String passwordHash, String fullName, String role) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getFullName() { return fullName; }
    public String getRole() { return role; }

    public String toCSV() {
        return username + "|" + passwordHash + "|" + fullName + "|" + role;
    }

    public static User fromCSV(String line) {
        String[] parts = line.split("\\|");
        return new User(parts[0], parts[1], parts[2], parts[3]);
    }
}
