/**
 * Shared data used by all modules.
 * Keeps the arrays in one place so every module reads/writes the same records.
 */
public class Data {

    // ---------- Constants ----------
    public static final String OWNER_PASSWORD = "admin123"; // TODO: change to your own password
    public static final int MAX_ROOMS = 20;
    public static final int MAX_TENANTS = 20;
    public static final double RATE_PER_KWH = 16.0;
    public static final double LAPTOP_FEE = 100.0;
    public static final double MULTI_COOKER_FEE = 150.0;

    // ---------- Module 2: Room records (1D arrays) ----------
    public static String[] roomNumbers = new String[MAX_ROOMS];
    public static String[] roomStatus  = new String[MAX_ROOMS]; // "Vacant" / "Occupied"
    public static int roomCount = 0;

    // ---------- Module 3: Tenant records (2D array) ----------
    // Each row = one tenant. Column indexes:
    public static final int NAME = 0;
    public static final int ROOM = 1;
    public static final int BASE_RENT = 2;
    public static final int WATER_FEE = 3;
    public static final int WIFI_FEE = 4;
    public static final int PREV_READING = 5;
    public static final int APPLIANCE_FEE = 6;
    public static final int TOTAL_BILL = 7;
    public static final int STATUS = 8;      // "Paid" / "Unpaid"
    public static final int COLUMNS = 9;

    public static String[][] tenants = new String[MAX_TENANTS][COLUMNS];
    public static int tenantCount = 0;

    // ---------- Helper methods ----------
    /** Returns index of room in roomNumbers, or -1 if not found. */
    public static int findRoom(String roomNo) {
        // TODO: loop through roomNumbers[0..roomCount-1] and compare
        return -1;
    }

    /** Returns index of tenant row by name or room number, or -1 if not found. */
    public static int findTenant(String key) {
        // TODO: loop through tenants[0..tenantCount-1], compare NAME or ROOM
        return -1;
    }
}
