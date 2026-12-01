import java.util.Scanner;

/**
 * MODULE 2: Room Management (CRUD)
 * Java concepts: 1D arrays, for loops, if-else, Strings
 * Flowchart: Diagram 2
 */
public class RoomManagement {

    public static void menu(Scanner sc) {
        int choice;
        do {
            System.out.println("\n--- Room Records ---");
            System.out.println("1. Add/Delete Room");
            System.out.println("2. View Room Status");
            System.out.println("3. Update Room Status");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                addOrDeleteRoom(sc);
            } else if (choice == 2) {
                viewRooms();
            } else if (choice == 3) {
                updateRoomStatus(sc);
            } else if (choice != 4) {
                System.out.println("Invalid option.");
            }
        } while (choice != 4);
    }

    // 1 = Add Room, 2 = Delete Room
    static void addOrDeleteRoom(Scanner sc) {
        System.out.print("Input room number: ");
        String roomNo = sc.nextLine();

        System.out.println("1. Add Room  2. Delete Room");
        int choice = Integer.parseInt(sc.nextLine());

        if (choice == 1) {
            // TODO: if room already exists -> "Room already exist"
            // TODO: if array is full (Data.roomCount == Data.MAX_ROOMS) -> show message
            // TODO: confirm add -> save to Data.roomNumbers, set status "Vacant", roomCount++
        } else if (choice == 2) {
            // TODO: if room doesn't exist -> "Room doesn't exist"
            // TODO: confirm delete -> shift remaining elements left, roomCount--
        } else {
            System.out.println("Invalid option.");
        }
    }

    static void viewRooms() {
        System.out.println("\n--- Room Status ---");
        // TODO: for loop through Data.roomNumbers[0..roomCount-1]
        //       print room number + status
    }

    static void updateRoomStatus(Scanner sc) {
        System.out.print("Input room number: ");
        String roomNo = sc.nextLine();
        // TODO: if room doesn't exist -> "Room doesn't exist"
        System.out.println("1. Vacant  2. Occupied");
        // TODO: read choice, confirm change, update Data.roomStatus[index]
        //       show "Status updated to Vacant/Occupied"
    }
}
