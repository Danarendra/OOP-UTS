public class Admin extends User {
        public Admin(UserProfile profile) {
        super(profile);
    }

    public void update_vehicle_details(int vehicle_id) {
        System.out.println("Vehicle ID " + vehicle_id + " updated.");
    }

    public void add_vehicle() {
        System.out.println("New vehicle added.");
    }

    public void retrieve_complain() {
        System.out.println("Complaints retrieved.");
    }

    public void verify_user() {
        System.out.println("User verified successfully.");
    }
}
