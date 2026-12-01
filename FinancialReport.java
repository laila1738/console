/**
 * MODULE 5: Financial and Vacancy Report
 * Java concepts: for/while loops, accumulator variables, if-else
 * Flowchart: Diagram 5
 */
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

        // Loop through rooms: list vacant
        for (int j = 0; j < Data.roomCount; j++) {
            // TODO: if Data.roomStatus[j] is "Vacant" -> add Data.roomNumbers[j] to vacantList
        }

        // Display report
        System.out.println("\n===== FINANCIAL & VACANCY REPORT =====");
        System.out.printf("Total Income Collected: PHP %.2f%n", totalIncome);
        System.out.println("\nUnpaid Tenants:");
        System.out.println(unpaidList.isEmpty() ? "None" : unpaidList);
        System.out.println("Vacant Rooms:");
        System.out.println(vacantList.isEmpty() ? "None" : vacantList);
    }
}
