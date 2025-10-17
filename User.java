public class User {
    private UserProfile profile;

    public User(UserProfile profile) {
        this.profile = profile;
    }

    public void log_in(int user_id, int password) {
        System.out.println("User " + user_id + " logged in successfully.");
    }

    public void recover_password() {
        System.out.println("Password recovery link sent to " + profile.get_email());
    }

    public void log_out() {
        System.out.println("User logged out.");
    }
}
