
public class FinancialReport {

    public static void show() {
        double totalIncome = 0;
        String unpaidList = "";
        String vacantList = "";

        // Loop through tenants: accumulate Paid, list Unpaid
        for (int i = 0; i < Data.tenantCount; i++) {
            if (Data.tenants[i][Data.STATUS].equals("Paid")) {
                totalIncome += Double.parseDouble(Data.tenants[i][Data.TOTAL_BILL]);
            } else {
                unpaidList += Data.tenants[i][Data.NAME] + " (Room "
                        + Data.tenants[i][Data.ROOM] + ")\n";
            }
        }

        for (int j = 0; j < Data.roomCount; j++) {
        }

        System.out.println("\n===== FINANCIAL & VACANCY REPORT =====");
        System.out.printf("Total Income Collected: PHP %.2f%n", totalIncome);
        System.out.println("\nUnpaid Tenants:");
        System.out.println(unpaidList.isEmpty() ? "None" : unpaidList);
        System.out.println("Vacant Rooms:");
        System.out.println(vacantList.isEmpty() ? "None" : vacantList);
    }
}
