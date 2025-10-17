public class Customer extends User {
    private boolean verification_status = false;

    public Customer(UserProfile profile) {
        super(profile);
    }

    public boolean get_verification_status() {
        return verification_status;
    }

    public void apply_verification(String doc) {
        System.out.println("Verification applied with document: " + doc);
        verification_status = true;
    }
}
