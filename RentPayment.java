import java.util.Scanner;

/**
 * MODULE 4: Rent and Payment Tracking
 * Java concepts: arithmetic operators (+, *), if-else, double variables
 * Flowchart: Diagram 4
 *
 * TotalBill = BaseRent + WaterFee + WifiFee + (kWh * 16) + ApplianceAddOn
 */
public class RentPayment {

    public static void process(Scanner sc) {
        // 1. Select room
        System.out.print("Select room no.: ");
        String roomNo = sc.nextLine();

        int index = Data.findTenant(roomNo);
        if (index == -1) {
            System.out.println("No tenant found for that room.");
            return;
        }

        // 2. Get BaseRent, WaterFee, WifiFee, PrevReading from the 2D array
        double baseRent = Double.parseDouble(Data.tenants[index][Data.BASE_RENT]);
        double waterFee = Double.parseDouble(Data.tenants[index][Data.WATER_FEE]);
        double wifiFee  = Double.parseDouble(Data.tenants[index][Data.WIFI_FEE]);
        double prevReading = Double.parseDouble(Data.tenants[index][Data.PREV_READING]);
        double addOn = 0;

        // 3. Enter current meter reading (repeat if less than previous)
        double currentReading;
        do {
            System.out.print("Enter current meter reading: ");
            currentReading = Double.parseDouble(sc.nextLine());
            // TODO: if currentReading < prevReading -> show error
        } while (currentReading < prevReading);

        // 4. Compute electric bill
        double kWh = currentReading - prevReading;
        double electricBill = kWh * Data.RATE_PER_KWH;

        // 5. Appliance add-ons (1 = Yes, 0 = No)
        // TODO: ask "Laptop? (1=Yes, 0=No)"       -> if 1, addOn += Data.LAPTOP_FEE
        // TODO: ask "Multi-cooker? (1=Yes, 0=No)" -> if 1, addOn += Data.MULTI_COOKER_FEE
        // TODO: loop while "More appliance?"

        // 6. Total bill
        double totalBill = baseRent + waterFee + wifiFee + electricBill + addOn;

        // 7. Update the record
        Data.tenants[index][Data.PREV_READING] = String.valueOf(currentReading);
        Data.tenants[index][Data.APPLIANCE_FEE] = String.valueOf(addOn);
        Data.tenants[index][Data.TOTAL_BILL] = String.valueOf(totalBill);

        // 8. Display bill breakdown
        // TODO: print Base Rent, Water, Wi-Fi, Electricity (kWh x 16), Add-ons, TOTAL

        // 9. Payment
        System.out.print("Enter payment amount: ");
        double payment = Double.parseDouble(sc.nextLine());

        if (payment >= totalBill) {
            Data.tenants[index][Data.STATUS] = "Paid";
            double change = payment - totalBill;
            // TODO: print change
        } else {
            Data.tenants[index][Data.STATUS] = "Unpaid";
            System.out.println("Insufficient Payment.");
        }

        // 10. Print total billing for boarding house rent
        // TODO: print final receipt/summary
    }
}
