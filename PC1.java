import java.util.Scanner;

/** SumOfNumbers: sums 1..n with input validation (reprompts). */
public class PC1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;

        // Input validation loop
        while (true) {
            System.out.print("Enter a positive integer (>=1): ");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                if (n >= 1) {
                    break; // valid input
                } else {
                    System.out.println("Error: number must be >= 1.");
                }
            } else {
                System.out.println("Error: please enter an integer.");
                sc.next(); // discard invalid input
            }
        }

        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += i;
        }

        System.out.println("Sum of 1.." + n + " = " + total);
        sc.close();
    }
}
