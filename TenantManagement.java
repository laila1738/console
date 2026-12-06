import java.util.Scanner;

/**
 * MODULE 3: Tenant Management
 * Java concepts: 2D arrays (CRUD), for loops, if-else
 * Flowchart: Diagram 3
 */
public class TenantManagement {

    public static void menu(Scanner sc) {
        int choice = 0;

        // main menu runs until the user selects option 4
        for (; choice != 4; ) {
            System.out.println("\n--- Tenant Management ---");
            System.out.println("1. Add Tenant");
            System.out.println("2. View Tenant");
            System.out.println("3. Update / Delete Tenant");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = Integer.parseInt(sc.nextLine().trim());


            if (choice == 1) {
                addTenant(sc);
            } else if (choice == 2) {
                viewTenants();
            } else if (choice == 3) {
                updateOrDeleteTenant(sc);
            } else if (choice == 4) {
                System.out.println("Exiting Tenant Management...");
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    // adds new tenants
    static void addTenant(Scanner sc) {
        System.out.print("Enter tenant name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter room number: ");
        String roomNo = sc.nextLine().trim();

        // checks if nag exist ang room sa data
        int roomIndex = Data.findRoom(roomNo);
        if (roomIndex == -1) {
            System.out.println("Room doesn't exist.");
            return;
        }

        // para dili ma assign ang tenant sa room na occupied na
        if ("Occupied".equalsIgnoreCase(Data.roomStatus[roomIndex])) {
            System.out.println("Room Occupied");
            return;
        }

        // para dili mo exceed sa max room number
        if (Data.tenantCount >= Data.MAX_ROOMS) {
            System.out.println("No available slot.");
            return;
        }

        // base charges/ monthly fees
        System.out.print("Enter Base Rent: ");
        String baseRent = sc.nextLine().trim();
        System.out.print("Enter Water Fee: ");
        String waterFee = sc.nextLine().trim();
        System.out.print("Enter WiFi Fee: ");
        String wifiFee = sc.nextLine().trim();

        int row = Data.tenantCount;
        if (Data.tenant[row] == null) {
            Data.tenant[row] = new String[9];
        }

        Data.tenant[row][Data.NAME] = name;
        Data.tenant[row][Data.ROOM] = roomNo;
        Data.tenant[row][Data.BASE_RENT] = baseRent;
        Data.tenant[row][Data.WATER_FEE] = waterFee;
        Data.tenant[row][Data.WIFI_FEE] = wifiFee;
        Data.tenant[row][Data.PREV_READING] = "0";
        Data.tenant[row][Data.APPLIANCE_FEE] = "0";
        Data.tenant[row][Data.TOTAL_BILL] = "0";
        Data.tenant[row][Data.STATUS] = "Unpaid";

        Data.roomStatus[roomIndex] = "Occupied";
        Data.tenantCount++;

        System.out.println("Tenant Added Successfully");
    }

    // display tenants record
    static void viewTenants() {
        System.out.println("\n--- Tenant Records ---");
        if (Data.tenantCount == 0) {
            // empty record
            System.out.println("No tenant records found.");
            return;
        }

        for (int i = 0; i < Data.tenantCount; i++) {
            for (int j = 0; j < Data.tenant[i].length; j++) {
                System.out.print(Data.tenant[i][j]);
                if (j < Data.tenant[i].length - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
        }
    }

    // searches tenant by name or no, then e update or delete ang record sa tenant
    static void updateOrDeleteTenant(Scanner sc) {
        System.out.print("Enter tenant name or room number: ");
        String key = sc.nextLine().trim(); //search key

        int index = Data.findTenant(key);
        if (index == -1) {
            System.out.println("Tenant Not Found.");
            return;
        }

        // namili if e update or delete ang tenant
        System.out.println("1. Update  2. Delete");
        int choice = Integer.parseInt(sc.nextLine().trim());

        if (choice == 1) {
          // Keep track of previous room in case na momove ang tenant sa other room
            String oldRoomNo = Data.tenant[index][Data.ROOM];

            System.out.print("Enter new tenant name: ");
            String newName = sc.nextLine().trim();
            System.out.print("Enter new room number: ");
            String newRoomNo = sc.nextLine().trim();

            // If nag change to a different room, validate and e chnage ang room statuses
            if (!oldRoomNo.equals(newRoomNo)) {
                int newRoomIdx = Data.findRoom(newRoomNo);
                if (newRoomIdx == -1) {
                    System.out.println("New room doesn't exist.");
                    return;
                }
                if ("Occupied".equalsIgnoreCase(Data.roomStatus[newRoomIdx])) {
                    System.out.println("Room Occupied");
                    return;
                }

                // e vacant ang old room then occupied ang new
                int oldRoomIdx = Data.findRoom(oldRoomNo);
                if (oldRoomIdx != -1) {
                    Data.roomStatus[oldRoomIdx] = "Vacant";
                }
                Data.roomStatus[newRoomIdx] = "Occupied";
            }

            // updated fees
            System.out.print("Enter new Base Rent: ");
            String newBaseRent = sc.nextLine().trim();
            System.out.print("Enter new Water Fee: ");
            String newWaterFee = sc.nextLine().trim();
            System.out.print("Enter new WiFi Fee: ");
            String newWifiFee = sc.nextLine().trim();

            // save ang kadtong gi update na info sa tenant
            Data.tenant[index][Data.NAME] = newName;
            Data.tenant[index][Data.ROOM] = newRoomNo;
            Data.tenant[index][Data.BASE_RENT] = newBaseRent;
            Data.tenant[index][Data.WATER_FEE] = newWaterFee;
            Data.tenant[index][Data.WIFI_FEE] = newWifiFee;

            System.out.println("Tenant Updated.");
        } else if (choice == 2) {
          // Free the tenant's old room so it becomes available again
            String roomNo = Data.tenant[index][Data.ROOM];
            int roomIdx = Data.findRoom(roomNo);
            if (roomIdx != -1) {
                Data.roomStatus[roomIdx] = "Vacant";
            }

            for (int i = index; i < Data.tenantCount - 1; i++) {
                Data.tenant[i] = Data.tenant[i + 1];
            }
            Data.tenant[Data.tenantCount - 1] = new String[9];
            Data.tenantCount--;

            System.out.println("Tenant Deleted.");
        } else {
            System.out.println("Invalid action.");
        }
    }
}
