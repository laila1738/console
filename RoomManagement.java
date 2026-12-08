
import java.util.Scanner;

// By Jillian Telmo

public class RoomManagement {
        static int roomCount = 0;
        static final int MAX_ROOMS = 10;
            
        static int[] roomNumbers = new int [MAX_ROOMS];
        static String[] roomStatus = new String [MAX_ROOMS];

// ■■■ Main menu ■■■
    public static void menu(Scanner sc) {
        
        int choice;
        do {
            System.out.println("\n--- Room Records ---");
            System.out.println("1 = Add/Delete Room");
            System.out.println("2 =  View Room Status");
            System.out.println("3 = Update Room Status");
            System.out.println("4 = Exit");
            System.out.print("Choose option: ");
            choice = Integer.parseInt(sc.nextLine().trim());

            if (choice == 1) {
                addOrDeleteRoom(sc);
            } else if (choice == 2) {
                viewRooms();
            } else if (choice == 3) {
                updateRoomStatus(sc);
            } else if (choice == 4){
                System.out.println("Exiting Room Management...");
            } else {
                System.out.println("Invalid option.");
            }
        } while (choice != 4);
    }

    // ■■■ Add / Delete Room ■■■
    static void addOrDeleteRoom(Scanner sc) {
        
    while (true){
        System.out.println("---Add/Delete Room---");
        System.out.print("Input room number: ");
        int roomNo = Integer.parseInt(sc.nextLine().trim());

        System.out.println("1 = Add Room");
        System.out.println("2 = Delete Room");
        System.out.print("Input number: ");
        int choice = Integer.parseInt(sc.nextLine().trim());
            
// ■■■ Add Room ■■■
        if (choice == 1) {
            
// Room exists?
            boolean roomExisting = false;
            for (int i = 0; i < roomCount; i++) {
                if (roomNumbers[i]==roomNo){
                    roomExisting = true;
                    break;
                }
            }
            if (roomExisting) {
                System.out.println ("Room already exist");
                System.out.println("Return to main menu?");
                System.out.println("1 = Yes\n2 = No");
                int returnBack = Integer.parseInt(sc.nextLine().trim());
                if (returnBack == 1){
                    return;
                } 
                continue;
            }
               
 // Confirm to add?
               System.out.println("Add room confirm?");
               System.out.println("1 = Yes\n2 = No");
               int confirm = Integer.parseInt(sc.nextLine().trim());
               
                   if (confirm == 1){ // Add room
                       
 // Array full?
               if (roomCount == MAX_ROOMS){
                   System.out.println("Array is already full");
                   System.out.println("Return to main menu?");
                   System.out.println("1 = Yes\n2 = No");
                   int returnBack = Integer.parseInt(sc.nextLine().trim());
                   if (returnBack == 1){
                       return;
                   }
                   continue;
               }
 // Room added
                       roomNumbers[roomCount] = roomNo;
                       roomStatus[roomCount] = "Vacant";
                       roomCount++;
                       System.out.println("Room added");
                       return;
                   }
                   
                   if (confirm == 2) { // Room not add
                       System.out.println("Return to main menu?");
                       System.out.println("1 = Yes\n2 = No");
                       int returnBack = Integer.parseInt(sc.nextLine().trim());
                       if (returnBack == 1){
                           return;
                       }
                       continue;
                   }
        
// ■■■ Delete Room ■■■
        } else if (choice == 2){
            
 //Room exist?
            boolean roomExisting = false;
            int findRoom = -1; 
            
            for (int i = 0; i < roomCount; i++){
                if (roomNumbers[i] == roomNo) {
                    roomExisting = true;
                    findRoom = i;
                    break;
                }
                /* findRoom is there to find the existing room, and its -1 serves as a placeholder until something overwrites it*/
            }
            if (!roomExisting) {
                System.out.println("Room doesn't exist");
                System.out.println("Return to main menu?");
                System.out.println("1 = Yes\n2 = No");
                int returnBack = Integer.parseInt(sc.nextLine().trim());
                if (returnBack == 1){
                    return;
                }
                continue;
            }
            
// Room occupied?
            if (roomStatus[findRoom].equals("Occupied")) {
                System.out.println("Room is occupied, cannot delete");
                System.out.println("Return to main menu?");
                System.out.println("1 = Yes\n2 = No");
                int returnBack = Integer.parseInt(sc.nextLine().trim());
                if (returnBack == 1){
                    return;
                }
                continue;
            }
            
// Confirm delete?
            System.out.println("Delete room confirm?");
            System.out.println("1 = Yes\n2 = No");
            int confirm = Integer.parseInt(sc.nextLine().trim());
            
            if (confirm == 1){ //Yes Delete
                for (int i = findRoom; i <(roomCount -1); i++) {
                    roomNumbers [i] = roomNumbers [i + 1];
                    roomStatus [i] = roomStatus [i + 1];
                }
                roomCount--;
                System.out.println("Room deleted");
                return;
            
            }
            if (confirm == 2){ //No Delete
                System.out.println("Return to main menu?");
                   System.out.println("1 = Yes\n2 = No");
                   int returnBack = Integer.parseInt(sc.nextLine().trim());
                   if (returnBack == 1){
                       return;
                   }
                   continue;
            }
            
 // ■ Invalid Input ■
        } else { 
            System.out.println("Invalid option.");
            System.out.println("Return to main menu?");
            System.out.println("1 = Yes\n2 = No");
            int returnBack = Integer.parseInt(sc.nextLine().trim());
            if (returnBack == 1){
                return;
            }
            continue;
        }
    }
   
    
        
     //   ■■■ View Room Status ■■■

    static void viewRooms() {
        System.out.println("\n--- Room Status ---");
  // No room recorded
        if (roomCount == 0){
            System.out.println ("No room available");
            return;
        }
  
  //Show room number and status
        for (int i = 0; i < roomCount; i++) {
            System.out.println ("Room "+ roomNumbers[i] + " - " + roomStatus[i]);
        }
    }

    //    ■■■ Update Room Status ■■■

    static void updateRoomStatus(Scanner sc) {
        while (true) { 
        System.out.println("\n--- Update Room Status ---");
        System.out.print("Input room number: ");
        int roomNo = Integer.parseInt(sc.nextLine().trim());
        
        
 // Room exist?
        boolean roomExisting = false;
        int findRoom = -1;
        for (int i = 0; i < roomCount; i++) {
            if (roomNumbers[i] == roomNo) {
                roomExisting = true;
                findRoom = i;
                break;
            }
        }
        if (!roomExisting) {
            System.out.println("Room doesn't exist.");
            continue;
        }
 
 
 // Update Status to?
        System.out.println("Update room status to?");
        System.out.println("1 = Vacant\n2 = Occupied");
        int choice = Integer.parseInt(sc.nextLine().trim());
        
// Vacant Status confirm
        if (choice == 1) {
            System.out.println("Confirm status update to 'Vacant' ?");
            System.out.println("1 = Yes\n2 = No");
            int confirm = Integer.parseInt(sc.nextLine().trim());
       
       // To vacant
            if (confirm == 1){
                roomStatus[findRoom] = "Vacant";
                System.out.println("Room status updated to Vacant");
                return;
            }
            
        // Not to vacant, return
            if (confirm == 2){
                System.out.println("Return to main menu?");
                System.out.println("1 = Yes\n2 = No");
                int returnBack = Integer.parseInt(sc.nextLine().trim());
                if (returnBack ==1 ){
                    return;
                }
                continue;
            }
            
            
 //Occupied Status confim?       
        } else if (choice == 2){
            System.out.println("Confirm status update to 'Occupied' ?");
            System.out.println("1 = Yes\n2 = No");
            int confirm = Integer.parseInt(sc.nextLine().trim());
            
       // To occupied
            if (confirm == 1){
                roomStatus[findRoom] = "Occupied";
                System.out.println("Room status updated to Occupied");
                return;
            }
            
       // To not occupied, return
            if (confirm == 2){
                System.out.println("Return to main menu?");
                System.out.println("1 = Yes\n2 = No");
                int returnBack = Integer.parseInt(sc.nextLine().trim());
                if (returnBack == 1){
                    return;
                }
                continue;
            }
            
 // Invalid Option
        } else {
            System.out.println("Invalid Option.");
            System.out.println("Return to main menu?");
                   System.out.println("1 = Yes\n2 = No");
                   int returnBack = Integer.parseInt(sc.nextLine().trim());
                   if (returnBack == 1){
                       return;
                   }
                   continue;
        }
    }
}
}
