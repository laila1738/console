import java.util.Scanner;

public class RentPayment {

    public static void process(Scanner sc) {
        // room number sa tenant
        System.out.print("Select room no.: ");
        String roomNo = sc.nextLine();
        int index = Data.findTenant(roomNo);

        if (index == -1) {
            System.out.println("No tenant found for that room.");
            return;
        }

        // data gikan sa array
        double baseRent = Double.parseDouble(Data.tenants[index][Data.BASE_RENT]);
        double waterFee = Double.parseDouble(Data.tenants[index][Data.WATER_FEE]);
        double wifiFee = Double.parseDouble(Data.tenants[index][Data.WIFI_FEE]);
        double prevReading = Double.parseDouble(Data.tenants[index][Data.PREV_READING]);
        double addOn = 0;

        // bag-ong metro sa kuryente, balik-balikon kung mas gamay sa daan
        double currentReading;
        do {
            System.out.print("Enter current meter reading: ");
            currentReading = Double.parseDouble(sc.nextLine());

            // gi-fix nako kay >= to imoha ganinaaaa
            if (currentReading < prevReading) {
                System.out.println("Error! Current reading cannot be lower than previous reading.");
            }
        } while (currentReading < prevReading);

        // konsumo sa kuryente
        double kWh = currentReading - prevReading;
        double electricBill = kWh * Data.RATE_PER_KWH;

        // naay extra nga appliances para sa add-ons?
        System.out.print("Has a Laptop? (1 = YES, 0 = NO): ");
        if (Integer.parseInt(sc.nextLine()) == 1) {
            addOn += Data.LAPTOP_FEE;
        }

        System.out.print("Has a Multi-Cooker? (1 = YES, 0 = NO): ");
        if (Integer.parseInt(sc.nextLine()) == 1) {
            addOn += Data.MULTI_COOKER_FEE;
        }

        // if naa pay lain nga appliances ang tenant
        System.out.print("More appliance? (1 = YES, 0 = NO): ");
        int more = Integer.parseInt(sc.nextLine());
        while (more == 1) {
            addOn += 100; // Nagbutang lang ko og 100 nga fee kada extra appliance
            System.out.print("More appliance? (1 = YES, 0 = NO): ");
            more = Integer.parseInt(sc.nextLine());
        }

        // total sa tanan
        double totalBill = baseRent + waterFee + wifiFee + electricBill + addOn;

        // I-update ang record sa tenant didto sa Data class
        Data.tenants[index][Data.PREV_READING] = String.valueOf(currentReading);
        Data.tenants[index][Data.APPLIANCE_FEE] = String.valueOf(addOn);
        Data.tenants[index][Data.TOTAL_BILL] = String.valueOf(totalBill);

        // breakdown sa bill para makita sa tenant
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

        // change 
        System.out.print("Enter payment amount: ");
        double payment = Double.parseDouble(sc.nextLine());
        double change = 0; // para magamit pa sa ubos

        if (payment >= totalBill) {
            Data.tenants[index][Data.STATUS] = "Paid";
            change = payment - totalBill;
            System.out.printf("CHANGE: %.2f%n", change);
        } else {
            Data.tenants[index][Data.STATUS] = "Unpaid";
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
        System.out.println("STATUS      : " + Data.tenants[index][Data.STATUS]);
    }
}
