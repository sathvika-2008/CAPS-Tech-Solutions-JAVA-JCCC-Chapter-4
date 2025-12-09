import java.util.Scanner;
import java.text.NumberFormat;
import java.math.BigInteger;
import java.math.BigDecimal;

/**
 * PC4 - Calculates total pay for a worker who earns 1 penny the first day
 * and doubles each subsequent day. Uses BigInteger/BigDecimal to avoid overflow.
 */
public class PC4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int days = 0;

        // --- Input validation: reprompt until we get an integer >= 1
        while (true) {
            System.out.print("Enter number of days worked (>= 1): ");
            if (sc.hasNextInt()) {
                days = sc.nextInt();
                if (days >= 1) {
                    break; // valid input
                } else {
                    // exact message required by your rule
                    System.out.println("Invalid, try again.");
                }
            } else {
                System.out.println("Invalid, try again.");
                sc.next(); // discard bad token
            }
        }

        //  creates a formatter for dollars, and sets starting pay to 1 penny, total = 0
        NumberFormat money = NumberFormat.getCurrencyInstance();

        // stored in BigInteger to avoid overflow when doubling
        BigInteger dailyPennies = BigInteger.ONE;        // 1 penny on day 1
        BigInteger totalPennies = BigInteger.ZERO;      // running total in pennies

        // Header for the output table
        System.out.println("\nDay\tPay (dollars)");
        System.out.println("---------------------");

        // --- Main loop: for each day, show pay, add to total, then double pay
        for (int day = 1; day <= days; day++) {
            // Convert pennies -> dollars as BigDecimal by dividing by 100
            BigDecimal dollars = new BigDecimal(dailyPennies).divide(new BigDecimal(100));

            // Format and print (NumberFormat accepts BigDecimal)
            System.out.println(day + "\t" + money.format(dollars));

            // Add today's pennies to the running total
            totalPennies = totalPennies.add(dailyPennies);

            // Double the daily pay for next day
            dailyPennies = dailyPennies.shiftLeft(1); // multiply by 2
        }

        // --- Display total pay (convert pennies -> dollars)
        System.out.println("---------------------");
        BigDecimal totalDollars = new BigDecimal(totalPennies).divide(new BigDecimal(100));
        System.out.println("Total pay: " + money.format(totalDollars));

        sc.close();
    }
}
