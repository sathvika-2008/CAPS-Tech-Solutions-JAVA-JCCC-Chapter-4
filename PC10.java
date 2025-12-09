import java.util.Scanner;

/**
 * LargestAndSmallest
 * -------------------
 * This program lets the user enter a series of integers.
 * Entering -99 ends the input.
 * After the input ends, the program shows the largest
 * and smallest numbers entered.
 */
public class PC10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int SENTINEL = -99;  // special value to end input
        int number;                // holds each number entered
        int largest;               // largest number found so far
        int smallest;              // smallest number found so far

        System.out.println("Enter integers, one per line.");
        System.out.println("Enter -99 when you are finished.\n");

        // --- get the first number to start comparisons ---
        while (true) {
            System.out.print("Enter a number (or -99 to stop): ");
            if (sc.hasNextInt()) {
                number = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid, try again.");
                sc.next(); // clear invalid input
            }
        }

        // if user immediately enters -99, no data entered
        if (number == SENTINEL) {
            System.out.println("No numbers were entered.");
            sc.close();
            return; // stop program here
        }

        // initialize both largest and smallest to the first number
        largest = number;
        smallest = number;

        // --- read the rest of the numbers ---
        while (true) {
            System.out.print("Enter another number (or -99 to stop): ");
            if (sc.hasNextInt()) {
                number = sc.nextInt();
            } else {
                System.out.println("Invalid, try again.");
                sc.next();
                continue; // skip rest of loop and ask again
            }

            // stop if sentinel is entered
            if (number == SENTINEL) {
                break;
            }

            // update smallest and largest if needed
            if (number < smallest) smallest = number;
            if (number > largest)  largest = number;
        }

        // --- show final results ---
        System.out.println("\nSmallest number: " + smallest);
        System.out.println("Largest number:  " + largest);

        sc.close();
    }
}
