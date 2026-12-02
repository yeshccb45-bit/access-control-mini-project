class Admin extends User {

    public Admin(int userId, String name) {
        super(userId, name, "ADMIN");
    }

    @Override
    public void displayDetails() {
        System.out.println("User ID : " + getUserId());
        System.out.println("Name    : " + getName());
        System.out.println("Role    : " + getRole());
        System.out.println("Access  : Full Management Access");
    }

    public void manageSecret() {
        System.out.println("Admin can manage secret metadata.");
    }
}
