package Week11;

import java.util.Scanner; // Import Scanner for user input

public class WaterBillCalculator {
    public static void main(String[] args) {
        // Create a Scanner object to read input
        Scanner input = new Scanner(System.in);

        // Declare variables for consumption and bill calculations
        double consumption;
        double waterCharge;
        double serviceCharge = 200;
        double sewerageCharge;
        double totalBill;

        // Variables for the final billing summary
        int customerCount = 0;
        double totalRevenue = 0;

        // Display the program heading and instructions
        System.out.println("======================================");
        System.out.println("     NAIROBI WATER BILL CALCULATOR");
        System.out.println("======================================");
        System.out.println("Enter -1 to stop processing customers.");

        // Continue processing customers until -1 is entered
        while (true) {
            System.out.print("\nEnter water consumption in m3: ");

            // Check whether the input is a valid number
            if (!input.hasNextDouble()) {
                System.out.println("Invalid input. Enter a number.");
                input.next(); // Discard invalid input
                continue;    // Ask for consumption again
            }

            // Read the customer's water consumption
            consumption = input.nextDouble();

            // Stop the program when the user enters -1
            if (consumption == -1) {
                break;
            }

            // Reject negative consumption values
            if (consumption < 0) {
                System.out.println(
                    "Invalid consumption. Enter a non-negative value."
                );
                continue; // Return to the beginning of the loop
            }

            // Calculate the water charge using the tiered rates
            if (consumption <= 6) {
                // First 6 cubic metres cost KSh 50 per m3
                waterCharge = consumption * 50;

            } else if (consumption <= 16) {
                // First 6 m3 cost 50; remaining units cost 80
                waterCharge = (6 * 50)
                        + ((consumption - 6) * 80);

            } else if (consumption <= 36) {
                // First 6 cost 50, next 10 cost 80,
                // and remaining units cost 120
                waterCharge = (6 * 50)
                        + (10 * 80)
                        + ((consumption - 16) * 120);

            } else {
                // Calculate charges for all four consumption tiers
                waterCharge = (6 * 50)
                        + (10 * 80)
                        + (20 * 120)
                        + ((consumption - 36) * 150);
            }

            // Calculate sewerage charge as 75% of water charge
            sewerageCharge = waterCharge * 0.75;

            // Add water, service and sewerage charges
            totalBill = waterCharge
                    + serviceCharge
                    + sewerageCharge;

            // Display the detailed bill
            System.out.println("\n======================================");
            System.out.println("             WATER BILL");
            System.out.println("======================================");
            System.out.printf("Consumption:       %.2f m3%n", consumption);
            System.out.printf("Water charge:      KSh %.2f%n", waterCharge);
            System.out.printf("Service charge:    KSh %.2f%n", serviceCharge);
            System.out.printf("Sewerage charge:   KSh %.2f%n", sewerageCharge);
            System.out.println("--------------------------------------");
            System.out.printf("TOTAL BILL:        KSh %.2f%n", totalBill);
            System.out.println("======================================");

            // Update the number of customers and total revenue
            customerCount++;
            totalRevenue += totalBill;
        }

        // Display the final summary after the loop ends
        System.out.println("\n======================================");
        System.out.println("        BILLING SUMMARY");
        System.out.println("======================================");
        System.out.println("Customers processed: " + customerCount);
        System.out.printf("Total bills: KSh %.2f%n", totalRevenue);
        System.out.println("Program terminated.");

        // Close the Scanner to release the input resource
        input.close();
    }
}
