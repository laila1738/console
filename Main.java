import java.util.Scanner;

/**
 * MODULE 1: Authentication and Main Menu
 * Java concepts: Scanner, do-while loop, switch-case
 * Flowchart: Diagram 1
 */
public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // ----- Login: repeat until password is correct -----
        boolean loggedIn = false;
        do {
            System.out.print("Enter owner password: ");
            String input = sc.nextLine();
            // TODO: validate password against Data.OWNER_PASSWORD
            // TODO: if correct -> loggedIn = true, else show "Incorrect password"
        } while (!loggedIn);

        // ----- Main menu -----
        int choice;
        do {
            System.out.println("\n===== BOARDING HOUSE SYSTEM =====");
            System.out.println("1. Rooms");
            System.out.println("2. Tenants");
            System.out.println("3. Billing");
            System.out.println("4. Reports");
            System.out.println("5. Exit");
            System.out.print("Enter option: ");
            choice = Integer.parseInt(sc.nextLine()); // TODO: handle invalid input

            switch (choice) {
                case 1:
                    RoomManagement.menu(sc);
                    break;
                case 2:
                    TenantManagement.menu(sc);
                    break;
                case 3:
                    RentPayment.process(sc);
                    break;
                case 4:
                    FinancialReport.show();
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 5);
    }
}
