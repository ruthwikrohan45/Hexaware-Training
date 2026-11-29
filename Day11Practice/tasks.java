
import java.util.Scanner;

public class Main {

    // Electricity slab rates
    static final double RATE1 = 1.5;
    static final double RATE2 = 2.5;
    static final double RATE3 = 4.0;
    static final double RATE4 = 6.0;

    // TASK 1: Calculate electricity bill using four slabs
    public static double calculateSlabBill(int units) {

        if (units < 0) {
            throw new IllegalArgumentException("Units cannot be negative");
        }

        double bill = 0;

        if (units <= 100) {
            bill = units * RATE1;
        }
        else if (units <= 200) {
            bill = (100 * RATE1)
                    + (units - 100) * RATE2;
        }
        else if (units <= 400) {
            bill = (100 * RATE1)
                    + (100 * RATE2)
                    + (units - 200) * RATE3;
        }
        else {
            bill = (100 * RATE1)
                    + (100 * RATE2)
                    + (200 * RATE3)
                    + (units - 400) * RATE4;
        }

        return bill;
    }


    // TASK 2: Switch expression for consumer category
    public static double getFixedCharge(String category) {

        return switch (category.toLowerCase()) {
            case "domestic" -> 50;
            case "commercial" -> 100;
            case "industrial" -> 200;
            default -> throw new IllegalArgumentException(
                    "Invalid consumer category");
        };
    }


    // TASK 3: Apply surcharge and online rebate
    public static double calculateBill(
            int units,
            String category,
            boolean latePayment,
            boolean onlinePayment) {

        double energyCharge = calculateSlabBill(units);
        double fixedCharge = getFixedCharge(category);

        // Multiplication has higher precedence than addition.
        double total = energyCharge + fixedCharge;

        if (latePayment) {
            total = total + (total * 5 / 100);
        }

        if (onlinePayment) {
            total = total - (total * 2 / 100);
        }

        return total;
    }


    // TASK 4: Generate 12-month statement using for loop
    public static void generateStatement(
            int units,
            String category,
            boolean latePayment,
            boolean onlinePayment) {

        System.out.println("\n12 MONTH ELECTRICITY STATEMENT");

        for (int month = 1; month <= 12; month++) {

            double bill = calculateBill(
                    units, category, latePayment, onlinePayment);

            System.out.println(
                    "Month " + month + " : Rs. "
                            + String.format("%.2f", bill));
        }
    }


    // TASK 4: Read meter readings using do-while loop
    public static void readMeterReadings(
            Scanner sc, String category) {

        int units;

        do {
            System.out.print("\nEnter meter units (0 to stop): ");
            units = sc.nextInt();

            if (units > 0) {
                double bill = calculateBill(
                        units, category, false, false);

                System.out.println(
                        "Bill Amount: Rs. "
                                + String.format("%.2f", bill));
            }
            else if (units < 0) {
                System.out.println("Invalid meter reading");
            }

        } while (units != 0);
    }


    // TASK 5: Primitive casting examples
    public static void primitiveCasting() {

        System.out.println("\nPRIMITIVE CASTING");

        // 1. Integer division
        int a = 5;
        int b = 2;

        double wrongDivision = a / b;
        double correctDivision = (double) a / b;

        System.out.println("Integer division: " + wrongDivision);
        System.out.println("Correct division: " + correctDivision);


        // 2. Integer overflow
        int number = Integer.MAX_VALUE;

        System.out.println("Before overflow: " + number);

        int overflow = number + 1;

        System.out.println("After overflow: " + overflow);

        // Correct handling using long
        long correctValue = (long) number + 1;

        System.out.println("Correct value: " + correctValue);

        // Detect overflow
        try {
            int result = Math.addExact(number, 1);
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Integer overflow detected");
        }


        // 3. Double to int conversion
        double price = 99.75;

        int convertedPrice = (int) price;

        System.out.println("After casting: " + convertedPrice);

        // Correct handling using rounding
        int roundedPrice = (int) Math.round(price);

        System.out.println("After rounding: " + roundedPrice);
    }


    // UNIT TESTING: Test all required slab boundaries
    public static void runUnitTests() {

        int[] units = {100, 101, 200, 201, 400, 401};

        double[] expected = {
                150, 152.5, 400, 404, 1200, 1206
        };

        for (int i = 0; i < units.length; i++) {

            double actual = calculateSlabBill(units[i]);

            if (Math.abs(actual - expected[i]) > 0.001) {
                throw new AssertionError(
                        "Test failed for units: " + units[i]);
            }
        }

        // Test fixed charges
        if (getFixedCharge("domestic") != 50 ||
                getFixedCharge("commercial") != 100 ||
                getFixedCharge("industrial") != 200) {
            throw new AssertionError("Category test failed");
        }

        // Test surcharge and rebate
        double actualBill = calculateBill(
                100, "domestic", true, true);

        if (Math.abs(actualBill - 205.8) > 0.001) {
            throw new AssertionError("Surcharge/rebate test failed");
        }

        System.out.println("All unit tests passed!");
    }


    // MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Run unit tests
        runUnitTests();

        System.out.println("\nUTILITY BILLING CALCULATOR");

        System.out.print(
                "Enter category (Domestic/Commercial/Industrial): ");
        String category = sc.next();

        System.out.print("Late payment? (true/false): ");
        boolean latePayment = sc.nextBoolean();

        System.out.print("Online payment? (true/false): ");
        boolean onlinePayment = sc.nextBoolean();

        System.out.print("Enter monthly units: ");
        int monthlyUnits = sc.nextInt();

        double bill = calculateBill(
                monthlyUnits, category,
                latePayment, onlinePayment);

        System.out.println("\nElectricity Bill: Rs. "
                + String.format("%.2f", bill));

        // Generate 12-month statement
        generateStatement(
                monthlyUnits, category,
                latePayment, onlinePayment);

        // Read meter readings until zero
        readMeterReadings(sc, category);

        // Primitive casting examples
        primitiveCasting();

        sc.close();
    }
}
