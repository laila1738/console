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
            if (currentReading >= prevReading){
                System.out.println("Error! Current reading cannot be lower than previous reading.");
        } while (currentReading < prevReading);
        // DONE
        // 4. Compute electric bill
        double kWh = currentReading - prevReading;
        double electricBill = kWh * Data.RATE_PER_KWH;

        // 5. Appliance add-ons (1 = Yes, 0 = No)
            
            System.out.print{"Has a Laptop? (1 = YES, 0 = NO): ");
            if (Integer.parseInt(sc.nextLine()) == 1){
                addOn += Date.LAPTOP_FEE;
            }
            System.out.print("Has a Multi-Cooker? (1 = YES, 0 = NO): ");
            if (Integer.parseInt(sc.nextLine()) ==1){
                addOn += Data.MULTI_COOKER_FEE
            }
            System.out.print("More appliance? (1 = YES, 0 = NO): ");
            int more = Integer.parseInt(sc.nextLine());

            while(more == 1){
                addOn += 100; // nag lagay lang ako ng addOn fee sa more appliances
                System.out.print("More appliance? (1 = YES, 0 = NO): ");
                more = Integer.parseInt(sc.nextLine());
            }
        // DONE: ask "Laptop? (1=Yes, 0=No)"       -> if 1, addOn += Data.LAPTOP_FEE
        // DONE: ask "Multi-cooker? (1=Yes, 0=No)" -> if 1, addOn += Data.MULTI_COOKER_FEE
        // DONE: loop while "More appliance?"

        // 6. Total bill
        double totalBill = baseRent + waterFee + wifiFee + electricBill + addOn;

        // 7. Update the record
        Data.tenants[index][Data.PREV_READING] = String.valueOf(currentReading);
        Data.tenants[index][Data.APPLIANCE_FEE] = String.valueOf(addOn);
        Data.tenants[index][Data.TOTAL_BILL] = String.valueOf(totalBill);

        // 8. Display bill breakdown
         System.out.println();
        System.out.println("===== TOTAL BILL BREAKDOWN =====");
        System.out.printf("Base Rent   : %.2f%n", baseRent);
        System.out.printf("Water Fee   : %.2f%n", waterFee);
        System.out.printf("Wi-Fi Fee   : %.2f%n", wifiFee);
        System.out.printf("Electricity : %.2f (%.2f kWh x %.0f)%n", electricBill, kWh, (double) Data.RATE_PER_KWH);
        System.out.printf("Add-ons     : %.2f%n", addOn);
        System.out.println("--------------------------------");
        System.out.printf("TOTAL BILL  : %.2f%n", totalBill);
        System.out.println();
        // two decimal 
        // Done: print Base Rent, Water, Wi-Fi, Electricity (kWh x 16), Add-ons, TOTAL

        // 9. Payment
        System.out.print("Enter payment amount: ");
        double payment = Double.parseDouble(sc.nextLine());

        if (payment >= totalBill) {
            Data.tenants[index][Data.STATUS] = "Paid";
            double change = payment - totalBill;
            System.out.printf("CHANGE: %.2f%n", change);
            // DONE: print change
        } else {
            Data.tenants[index][Data.STATUS] = "Unpaid";
            System.out.println("Insufficient Payment.");
        }

        // 10. Print total billing for boarding house rent
        System.out.println();
        System.out.println("===== BOARDING HOUSE RENT BILLING =====");
        System.out.println("Room Number   : " + roomNo);
        System.out.printf("TOTAL BILL   : %.2f%n", totalBill);
        System.out.printf("PAYMENT   : %.2f%n", payment);
        if (payment >= totalBill) {
            System.out.printf("CHANGE   : %.2f%n", change);
        }
        System.out.println("STATUS   : " + Data.tenants[index][Data.STATUS]);
        // DONE: print final receipt/summary
    }
}
