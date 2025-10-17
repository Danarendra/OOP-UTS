public class LoginMain {
        public static void main(String[] args) {
        UserProfile up = new UserProfile(1, "12345", "Narendra", 19, "narendra@email.com", "KTP.jpg");
        Customer cust = new Customer(up);
        Admin admin = new Admin(up);

        cust.log_in(1, 12345);
        cust.apply_verification("KTP.jpg");
        admin.verify_user();
    }
}
