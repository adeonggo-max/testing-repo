public class User {

    private String username;
    private String email;

    public User(String username, String email) {
        if (!UserValidator.isValidEmail(email)) {
            throw new IllegalArgumentException("Email tidak valid");
        }
        this.username = username;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getDisplayName() {
        return username + " <" + email + ">";
    }
}
