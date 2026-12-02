import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Admin admin = new Admin(101, "System Admin");
        Secret secret = new Secret(
                1,
                "Database Configuration",
                "Admin",
                "30-12-2026"
        );

        int choice = 0;

        do {
            System.out.println("\n================================");
            System.out.println(" ACCESS CONTROL & SECRETS SYSTEM");
            System.out.println("================================");
            System.out.println("1. Display User Details");
            System.out.println("2. Manage Secret Metadata");
            System.out.println("3. Display Secret Details");
            System.out.println("4. Check User Access");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine();

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a number from 1 to 5.");
                continue;
            }

            switch (choice) {
                case 1:
                    admin.displayDetails();
                    break;

                case 2:
                    admin.manageSecret();
                    break;

                case 3:
                    secret.displaySecret();
                    break;

                case 4:
                    System.out.print("Enter role (ADMIN/EMPLOYEE): ");
                    String role = scanner.nextLine();

                    if (role.equalsIgnoreCase("ADMIN")) {
                        System.out.println("Access Granted!");
                    } else {
                        System.out.println("Access Denied!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        scanner.close();
    }
}
