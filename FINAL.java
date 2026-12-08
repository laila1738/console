package com.mycompany.main;

import java.util.Scanner;

public class Main {
    // main constants and shared data
    public static final String OWNER_PASSWORD = "xxx123xx@"; 
    public static final int MAX_ROOMS = 20;
    public static final int MAX_TENANTS = 20;
    public static final double RATE_PER_KWH = 16.0;
    public static final double LAPTOP_FEE = 100.0;
    public static final double MULTI_COOKER_FEE = 150.0;

    // module 2 
    public static String[] roomNumbers = new String[MAX_ROOMS];
    public static String[] roomStatus  = new String[MAX_ROOMS]; // "Vacant" or "Occupied"
    public static int roomCount = 0;

    // mod 3 ni
    // 1 tenant each row
    public static final int NAME = 0;
    public static final int ROOM = 1;
    public static final int BASE_RENT = 2;
    public static final int WATER_FEE = 3;
    public static final int WIFI_FEE = 4;
    public static final int PREV_READING = 5;
    public static final int APPLIANCE_FEE = 6;
    public static final int TOTAL_BILL = 7;
    public static final int STATUS = 8;      // "Paid" or "Unpaid"
    public static final int COLUMNS = 9;

    public static String[][] tenants = new String[MAX_TENANTS][COLUMNS];
    public static int tenantCount = 0;

    // helper methods
    
    /** balik sa index sa room sa roomNumbers*/
    public static int findRoom(String roomNo) {
        for (int i = 0; i < roomCount; i++) {
            if (roomNumbers[i].equalsIgnoreCase(roomNo)) {
                return i;
            }
        }
        return -1;
    }

    /** index of tenant return */
    public static int findTenant(String key) {
        for (int i = 0; i < tenantCount; i++) {
            if (tenants[i][NAME].equalsIgnoreCase(key) || tenants[i][ROOM].equalsIgnoreCase(key)) {
                return i;
            }
        }
        return -1;
    }

    // PARA ROOMS NI
    static String readNonEmptyString(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Input cannot be blank. Try again.");
                continue;
            }
            
            return input;
        }
    }

    // PARA TENANTS NI
    static String readName(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Name cannot be blank. Try again.");
                continue;
            }
            
            boolean hasDigit = false;
            for (int i = 0; i < input.length(); i++) {
                if (Character.isDigit(input.charAt(i))) {
                    hasDigit = true;
                    break;
                }
            }
            
            if (hasDigit) {
                System.out.println("Name cannot contain numbers. Try again.");
                continue;
            }
            
            return input;
        }
    }

    static int readInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }

    static double readDouble(Scanner sc) {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }

    static int readYesNo(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v == 0 || v == 1) return v;
                System.out.println("Enter 1 (YES) or 0 (NO).");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter 1 or 0.");
            }
        }
    }

    static double readNonNegativeDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = Double.parseDouble(sc.nextLine().trim());
                if (v >= 0) return v;
                System.out.println("Value must be non-negative.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }
    
    /* MODULE 1 - katong naa github */

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // login
        boolean loggedIn = false;
        do {
            System.out.print("Enter owner password: ");
            String input = sc.nextLine();
            if (input.equals(OWNER_PASSWORD)) {
                loggedIn = true;
                System.out.println("Login successful.");
            } else {
                System.out.println("Incorrect password. Try again.");
            }
        } while (!loggedIn);

        // main menu
        int choice;
        do {
            System.out.println("\n===== BOARDING HOUSE SYSTEM =====");
            System.out.println("1. Rooms");
            System.out.println("2. Tenants");
            System.out.println("3. Billing");
            System.out.println("4. Reports");
            System.out.println("5. Exit");
            System.out.print("Enter option: ");
            try {
                choice = readInt(sc);
            } catch (NumberFormatException e) {
                choice = -1; // padulong ni invalid option
            }

            switch (choice) {
                case 1:
                    roomMenu(sc);
                    break;
                case 2:
                    tenantMenu(sc);
                    break;
                case 3:
                    processPayment(sc);
                    break;
                case 4:
                    showFinancialReport();
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 5);
    }


    /* MODULE 2 - katong naa github */

// main menu
    public static void roomMenu(Scanner sc) {
        
        int choice;
        do {
            System.out.println("\n--- Room Records ---");
            System.out.println("1 = Add/Delete Room");
            System.out.println("2 =  View Room Status");
            System.out.println("3 = Update Room Status");
            System.out.println("4 = Exit");
            System.out.print("Choose option: ");
            choice = readInt(sc);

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

    // add/delete room
    static void addOrDeleteRoom(Scanner sc) {
        
    while (true){
        String roomNo = readNonEmptyString(sc, "---Add/Delete Room---\nInput room number: ");

        System.out.println("1 = Add Room");
        System.out.println("2 = Delete Room");
        System.out.print("Input number: ");
        int choice = readInt(sc);
            
// add room ra
        if (choice == 1) {
            
// exists?
            boolean roomExisting = false;
            for (int i = 0; i < roomCount; i++) {
                if (roomNumbers[i].equalsIgnoreCase(roomNo)){
                    roomExisting = true;
                    break;
                }
            }
            if (roomExisting) {
                System.out.println ("Room already exist");
                System.out.println("Return to main menu?");
                System.out.println("1 = Yes\n2 = No");
                int returnBack = readInt(sc);
                if (returnBack == 1){
                    return;
                } 
                continue;
            }
               
 // confirmation
               System.out.println("Add room confirm?");
               System.out.println("1 = Yes\n2 = No");
               int confirm = readInt(sc);
               
                   if (confirm == 1){ // dungag room
                       
 // array full?
               if (roomCount == MAX_ROOMS){
                   System.out.println("Array is already full");
                   System.out.println("Return to main menu?");
                   System.out.println("1 = Yes\n2 = No");
                   int returnBack = readInt(sc);
                   if (returnBack == 1){
                       return;
                   }
                   continue;
               }
 // room added
                       roomNumbers[roomCount] = roomNo;
                       roomStatus[roomCount] = "Vacant";
                       roomCount++;
                       System.out.println("Room added");
                       return;
                   }
                   
                   if (confirm == 2) { // dili mag-add
                       System.out.println("Return to main menu?");
                       System.out.println("1 = Yes\n2 = No");
                       int returnBack = readInt(sc);
                       if (returnBack == 1){
                           return;
                       }
                       continue;
                   }
        
// delete
        } else if (choice == 2){
            
 //room exist?
            boolean roomExisting = false;
            int roomIndex = -1; 
            
            for (int i = 0; i < roomCount; i++){
                if (roomNumbers[i].equalsIgnoreCase(roomNo)) {
                    roomExisting = true;
                    roomIndex = i;
                    break;
                }
                /* findRoom kay para mangita ug room, -1 placeholder hangtod sa ma overwrite*/
            }
            if (!roomExisting) {
                System.out.println("Room doesn't exist");
                System.out.println("Return to main menu?");
                System.out.println("1 = Yes\n2 = No");
                int returnBack = readInt(sc);
                if (returnBack == 1){
                    return;
                }
                continue;
            }
            
// occupied?
            if (roomStatus[roomIndex].equals("Occupied")) {
                System.out.println("Room is occupied, cannot delete");
                System.out.println("Return to main menu?");
                System.out.println("1 = Yes\n2 = No");
                int returnBack = readInt(sc);
                if (returnBack == 1){
                    return;
                }
                continue;
            }
            
// confirmation?
            System.out.println("Delete room confirm?");
            System.out.println("1 = Yes\n2 = No");
            int confirm = readInt(sc);
            
            if (confirm == 1){ //yes
                for (int i = roomIndex; i <(roomCount -1); i++) {
                    roomNumbers [i] = roomNumbers [i + 1];
                    roomStatus [i] = roomStatus [i + 1];
                }
                roomCount--;
                System.out.println("Room deleted");
                return;
            
            }
            if (confirm == 2){ //no 
                System.out.println("Return to main menu?");
                   System.out.println("1 = Yes\n2 = No");
                   int returnBack = readInt(sc);
                   if (returnBack == 1){
                       return;
                   }
                   continue;
            }
            
 // kung invalid ang output
        } else { 
            System.out.println("Invalid option.");
            System.out.println("Return to main menu?");
            System.out.println("1 = Yes\n2 = No");
            int returnBack = readInt(sc);
            if (returnBack == 1){
                return;
            }
            continue;
        }
    }
}

     // status

    static void viewRooms() {
        System.out.println("\n--- Room Status ---");
  // no room recorded
        if (roomCount == 0){
            System.out.println ("No room available");
            return;
        }
  
  // room number and status
        for (int i = 0; i < roomCount; i++) {
            System.out.println ("Room "+ roomNumbers[i] + " - " + roomStatus[i]);
        }
    }

    // update room status


    static void updateRoomStatus(Scanner sc) {
        while (true) { 
            String roomNo = readNonEmptyString(sc, "\n--- Update Room Status ---\nInput room number: ");
            
            
            // exist?
            boolean roomExisting = false;
            int roomIndex = -1;
            for (int i = 0; i < roomCount; i++) {
                if (roomNumbers[i].equalsIgnoreCase(roomNo)) {
                    roomExisting = true;
                    roomIndex = i;
                    break;
                }
            }
            if (!roomExisting) {
                System.out.println("Room doesn't exist.");
                continue;
            }
     
     
            // update to?
            System.out.println("Update room status to?");
            System.out.println("1 = Vacant\n2 = Occupied");
            int choice = readInt(sc);
            
            if (choice == 1) {
                // if naa gihapon tao sa sulod kay iblock       
                boolean hasTenant = false;
                for (int i = 0; i < tenantCount; i++) {
                    if (tenants[i][ROOM].equalsIgnoreCase(roomNo)) {
                        hasTenant = true;
                        break;
                    }
                }
                if (hasTenant) {
                    System.out.println("Cannot mark Vacant: room still has an assigned tenant.");
                    System.out.println("Remove/reassign the tenant first.");
                    return;
                }

                // confirmation if vacant o occupied
                System.out.println("Confirm status update to 'Vacant' ?");
                System.out.println("1 = Yes\n2 = No");
                int confirm = readInt(sc); // <-- Gi-dungag nako ni diri
           
                // vacant
                if (confirm == 1){
                    roomStatus[roomIndex] = "Vacant";
                    System.out.println("Room status updated to Vacant");
                    return;
                }
                
                // return og di
                if (confirm == 2){
                    System.out.println("Return to main menu?");
                    System.out.println("1 = Yes\n2 = No");
                    int returnBack = readInt(sc);
                    if (returnBack ==1 ){
                        return;
                    }
                    continue;
                }
                
                
            //occupied status confim?       
            } else if (choice == 2){
                System.out.println("Confirm status update to 'Occupied' ?");
                System.out.println("1 = Yes\n2 = No");
                int confirm = readInt(sc);
                
                // occupied
                if (confirm == 1){
                    roomStatus[roomIndex] = "Occupied";
                    System.out.println("Room status updated to Occupied");
                    return;
                }
                
                // og di, return
                if (confirm == 2){
                    System.out.println("Return to main menu?");
                    System.out.println("1 = Yes\n2 = No");
                    int returnBack = readInt(sc);
                    if (returnBack == 1){
                        return;
                    }
                    continue;
                }
                
            // invalid opt
            
            } else {
                System.out.println("Invalid Option.");
                System.out.println("Return to main menu?");
                System.out.println("1 = Yes\n2 = No");
                int returnBack = readInt(sc);
                if (returnBack == 1){
                    return;
                }
                continue;
            }
        }
    }

    /* MODULE 3 - katong naa github */

    public static void tenantMenu(Scanner sc) {
        int choice = 0;

        // main menu runs until the user selects option 4
        for (; choice != 4; ) {
            System.out.println("\n--- Tenant Management ---");
            System.out.println("1. Add Tenant");
            System.out.println("2. View Tenant");
            System.out.println("3. Update / Delete Tenant");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = readInt(sc);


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
        String name = readName(sc, "Enter tenant name: ");
        String roomNo = readNonEmptyString(sc, "Enter room number: ");

        // checks if nag exist ang room sa data
        int roomIndex = findRoom(roomNo);
        if (roomIndex == -1) {
            System.out.println("Room doesn't exist.");
            return;
        }

        // para dili ma assign ang tenant sa room na occupied na
        if ("Occupied".equalsIgnoreCase(roomStatus[roomIndex])) {
            System.out.println("Room Occupied");
            return;
        }

        // para dili mo exceed sa max room number
        if (tenantCount >= MAX_TENANTS) {
            System.out.println("No available slot.");
            return;
        }

        // base charges/ monthly fees
        String baseRent = String.valueOf(readNonNegativeDouble(sc, "Enter Base Rent: "));
        String waterFee = String.valueOf(readNonNegativeDouble(sc, "Enter Water Fee: "));
        String wifiFee = String.valueOf(readNonNegativeDouble(sc, "Enter WiFi Fee: "));

        int row = tenantCount;
        if (tenants[row] == null) {
            tenants[row] = new String[COLUMNS];
        }

        tenants[row][NAME] = name;
        tenants[row][ROOM] = roomNo;
        tenants[row][BASE_RENT] = baseRent;
        tenants[row][WATER_FEE] = waterFee;
        tenants[row][WIFI_FEE] = wifiFee;
        tenants[row][PREV_READING] = "0";
        tenants[row][APPLIANCE_FEE] = "0";
        tenants[row][TOTAL_BILL] = "0";
        tenants[row][STATUS] = "Unpaid";

        roomStatus[roomIndex] = "Occupied";
        tenantCount++;

        System.out.println("Tenant Added Successfully");
    }

    // display tenants record
    static void viewTenants() {
        System.out.println("\n--- Tenant Records ---");
        if (tenantCount == 0) {
            // empty record
            System.out.println("No tenant records found.");
            return;
        }

        for (int i = 0; i < tenantCount; i++) {
            for (int j = 0; j < tenants[i].length; j++) {
                System.out.print(tenants[i][j]);
                if (j < tenants[i].length - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
        }
    }

    // searches tenant by name or no, then e update or delete ang record sa tenant
    static void updateOrDeleteTenant(Scanner sc) {
        String key = readNonEmptyString(sc, "Enter tenant name or room number: ");

        int index = findTenant(key);
        if (index == -1) {
            System.out.println("Tenant Not Found.");
            return;
        }

        // namili if e update or delete ang tenant
        System.out.println("1. Update  2. Delete");
        int choice = readInt(sc);

        if (choice == 1) {
          // Keep track of previous room in case na momove ang tenant sa other room
            String oldRoomNo = tenants[index][ROOM];

            String newName = readName(sc, "Enter new tenant name: ");
            String newRoomNo = readNonEmptyString(sc, "Enter new room number: ");

            // if nag change to a different room, validate and e chnage ang room statuses
            if (!oldRoomNo.equalsIgnoreCase(newRoomNo)) {
                int newRoomIdx = findRoom(newRoomNo);
                if (newRoomIdx == -1) {
                    System.out.println("New room doesn't exist.");
                    return;
                }
                if ("Occupied".equalsIgnoreCase(roomStatus[newRoomIdx])) {
                    System.out.println("Room Occupied");
                    return;
                }

                // e vacant ang old room then occupied ang new
                int oldRoomIdx = findRoom(oldRoomNo);
                if (oldRoomIdx != -1) {
                    roomStatus[oldRoomIdx] = "Vacant";
                }
                roomStatus[newRoomIdx] = "Occupied";
            }

            // updated fees
            String newBaseRent = String.valueOf(readNonNegativeDouble(sc, "Enter new Base Rent: "));
            String newWaterFee = String.valueOf(readNonNegativeDouble(sc, "Enter new Water Fee: "));
            String newWifiFee = String.valueOf(readNonNegativeDouble(sc, "Enter new WiFi Fee: "));

            // save ang kadtong gi update na info sa tenant
            tenants[index][NAME] = newName;
            tenants[index][ROOM] = newRoomNo;
            tenants[index][BASE_RENT] = newBaseRent;
            tenants[index][WATER_FEE] = newWaterFee;
            tenants[index][WIFI_FEE] = newWifiFee;

            System.out.println("Tenant Updated.");
        } else if (choice == 2) {
          // PARA LIBRE NASAD ANG ROOM
            String roomNo = tenants[index][ROOM];
            int roomIdx = findRoom(roomNo);
            if (roomIdx != -1) {
                roomStatus[roomIdx] = "Vacant";
            }

            for (int i = index; i < tenantCount - 1; i++) {
                tenants[i] = tenants[i + 1];
            }
            tenants[tenantCount - 1] = new String[COLUMNS];
            tenantCount--;

            System.out.println("Tenant Deleted.");
        } else {
            System.out.println("Invalid action.");
        }
    }

    /* MODULE 4 - katong naa github */

    public static void processPayment(Scanner sc) {
        // room number sa tenant
        String roomNo = readNonEmptyString(sc, "Select room no.: ");
        int index = findTenant(roomNo);

        if (index == -1) {
            System.out.println("No tenant found for that room.");
            return;
        }

        // data gikan sa array
        double baseRent = Double.parseDouble(tenants[index][BASE_RENT]);
        double waterFee = Double.parseDouble(tenants[index][WATER_FEE]);
        double wifiFee = Double.parseDouble(tenants[index][WIFI_FEE]);
        double prevReading = Double.parseDouble(tenants[index][PREV_READING]);
        double addOn = 0;

        // bag-ong metro sa kuryente, balik-balikon kung mas gamay sa daan
        double currentReading;
        do {
            System.out.print("Enter current meter reading: ");
            currentReading = readDouble(sc);


            // gi-fix nako kay >= to imoha ganinaaaa
            if (currentReading < prevReading) {
                System.out.println("Error! Current reading cannot be lower than previous reading.");
            }
        } while (currentReading < prevReading);

        // konsumo sa kuryente
        double kWh = currentReading - prevReading;
        double electricBill = kWh * RATE_PER_KWH;

        // naay extra nga appliances para sa add-ons?
        if (readYesNo(sc, "Has a Laptop? (1 = YES, 0 = NO): ") == 1) {
            addOn += LAPTOP_FEE;
        }


        if (readYesNo(sc, "Has a Multi-Cooker? (1 = YES, 0 = NO): ") == 1) {
            addOn += MULTI_COOKER_FEE;
        }

        // if naa pay lain nga appliances ang tenant
        int more = readYesNo(sc, "More appliance? (1 = YES, 0 = NO): ");
        while (more == 1) {
            addOn += 100; // Nagbutang lang ko og 100 nga fee kada extra appliance
            more = readYesNo(sc, "More appliance? (1 = YES, 0 = NO): ");
        }

        // total sa tanan
        double totalBill = baseRent + waterFee + wifiFee + electricBill + addOn;

        // I-update ang record sa tenant didto sa Data class
        tenants[index][APPLIANCE_FEE] = String.valueOf(addOn);
        tenants[index][TOTAL_BILL] = String.valueOf(totalBill);

        // breakdown sa bill para makita sa tenant
        System.out.println();
        System.out.println("===== TOTAL BILL BREAKDOWN =====");
        System.out.printf("Base Rent   : %.2f%n", baseRent);
        System.out.printf("Water Fee   : %.2f%n", waterFee);
        System.out.printf("Wi-Fi Fee   : %.2f%n", wifiFee);
        System.out.printf("Electricity : %.2f (%.2f kWh x %.0f)%n", electricBill, kWh, (double) RATE_PER_KWH);
        System.out.printf("Add-ons     : %.2f%n", addOn);
        System.out.println("--");
        System.out.printf("TOTAL BILL  : %.2f%n", totalBill);
        System.out.println();

        // change 
        double payment = readNonNegativeDouble(sc, "Enter payment amount: ");
        double change = 0; // para magamit pa sa ubos

        if (payment >= totalBill) {
            tenants[index][STATUS] = "Paid";
            tenants[index][PREV_READING] = String.valueOf(currentReading);
            change = payment - totalBill;
            System.out.printf("CHANGE: %.2f%n", change);
        } else {
            tenants[index][STATUS] = "Unpaid";
            System.out.println("Insufficient Payment.");
        }

        // final receipt para sa boarding house
        System.out.println();
        System.out.println("===== BOARDING HOUSE RENT BILLING =====");
        System.out.println("Room Number : " + roomNo);
        System.out.printf("TOTAL BILL  : %.2f%n", totalBill);
        System.out.printf("PAYMENT     : %.2f%n", payment);
        if (payment >= totalBill) {
            System.out.printf("CHANGE      : %.2f%n", change);
        }
        System.out.println("STATUS      : " + tenants[index][STATUS]);
    }


    /* MODULE 5 - katong naa github */


    public static void showFinancialReport() {
        double totalIncome = 0;
        String unpaidList = "";
        String vacantList = "";

        for (int i = 0; i < tenantCount; i++) {
            if (tenants[i][STATUS].equals("Paid")) {
                totalIncome += Double.parseDouble(tenants[i][TOTAL_BILL]);
            } else {
                unpaidList += tenants[i][NAME] + " (Room "
                        + tenants[i][ROOM] + ")\n";
            }
        }

        for (int j = 0; j < roomCount; j++) {
            if (roomStatus[j].equals("Vacant")) {
                vacantList += "Room " + roomNumbers[j] + "\n";
            }
        }

        System.out.println("\n===== FINANCIAL & VACANCY REPORT =====");
        System.out.printf("Total Income Collected: PHP %.2f%n", totalIncome);
        System.out.println("\nUnpaid Tenants:");
        System.out.println(unpaidList.isEmpty() ? "None" : unpaidList);
        System.out.println("Vacant Rooms:");
        System.out.println(vacantList.isEmpty() ? "None" : vacantList);
    }
}
