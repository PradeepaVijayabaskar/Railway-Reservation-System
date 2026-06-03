public class AuthService {
    public User login(String username, String password) {
        User u = Database.users.get(username);
        if(u != null && u.getPasswordHash().equals(Utils.sha256(password))) return u;
        return null;
    }

    public boolean register(String username, String password, String fullName) {
        if(Database.users.containsKey(username)) return false;
        User u = new User(username, Utils.sha256(password), fullName, "user");
        Database.users.put(username, u);
        Database.saveUsers();
        return true;
    }
}
