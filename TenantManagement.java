import java.util.Scanner;

/**
 * MODULE 3: Tenant Management
 * Java concepts: 2D arrays (CRUD), for loops, if-else
 * Flowchart: Diagram 3
 */
public class TenantManagement {

    public static void menu(Scanner sc) {
        int choice;
        do {
            System.out.println("\n--- Tenant Management ---");
            System.out.println("1. Add");
            System.out.println("2. View");
            System.out.println("3. Update / Delete");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addTenant(sc); break;
                case 2: viewTenants(); break;
                case 3: updateOrDeleteTenant(sc); break;
                case 4: break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    static void addTenant(Scanner sc) {
        System.out.print("Enter tenant name: ");
        String name = sc.nextLine();
        System.out.print("Enter room number: ");
        String roomNo = sc.nextLine();

        // TODO: check room occupancy (Data.findRoom + Data.roomStatus)
        //       if room not available -> "Room Occupied" and return
        // TODO: ask Base Rent, Water Fee, WiFi Fee
        // TODO: save a new row in Data.tenants[Data.tenantCount]
        //       (NAME, ROOM, BASE_RENT, WATER_FEE, WIFI_FEE, PREV_READING="0",
        //        APPLIANCE_FEE="0", TOTAL_BILL="0", STATUS="Unpaid")
        // TODO: set room status to "Occupied", tenantCount++
        // TODO: display "Tenant Added Successfully"
    }

    static void viewTenants() {
        System.out.println("\n--- Tenant Records ---");
        // TODO: for loop through Data.tenants[0..tenantCount-1]
        //       print every column of each row
    }

    static void updateOrDeleteTenant(Scanner sc) {
        System.out.print("Enter tenant name or room number: ");
        String key = sc.nextLine();

        int index = Data.findTenant(key);
        if (index == -1) {
            System.out.println("Tenant Not Found.");
            return;
        }

        System.out.println("1. Update  2. Delete");
        int choice = Integer.parseInt(sc.nextLine());

        if (choice == 1) {
            // TODO: enter new tenant details, update row in Data.tenants[index]
            System.out.println("Tenant Updated.");
        } else if (choice == 2) {
            // TODO: set the tenant's room to "Vacant"
            // TODO: clear row (shift rows up), tenantCount--
            System.out.println("Tenant Deleted.");
        }
    }
}
