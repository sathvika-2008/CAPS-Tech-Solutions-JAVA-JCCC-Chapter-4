import java.util.Random;
import java.util.Scanner;
import java.text.NumberFormat;

/**
 * SlotMachineSimulation
 * ---------------------
 * This program simulates a slot machine.
 * The user enters a bet, and the program randomly generates
 * three slot symbols (Cherry, Lemon, Bar, Seven, Bell).
 * 
 * - 3 matching symbols: win 10x the bet
 * - 2 matching symbols: win 2x the bet
 * - 0 matches: lose the bet
 */
public class PC22 {

    // Converts a random number (1–6) into a slot machine symbol.
    public static String symbolFor(int n) {
        if (n == 1) return "Cherry";
        else if (n == 2) return "Melon";
        else if (n == 3) return "Bar";
        else if (n == 4) return "Orange";
        else if (n == 5) return "Plum";
        else return "Bell"; // n == 6
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rng = new Random();
        NumberFormat money = NumberFormat.getCurrencyInstance();

        String playAgain = "yes"; // start loop

        double balance = 0.0; // <-- NEW: balance that carries over

        // --- Main game loop ---
        while (playAgain.equalsIgnoreCase("yes")) {

            double bet = 0.0;

            // --- Input validation loop for bet amount ---
            while (true) {
                System.out.print("Enter your bet (> 0): ");
                if (sc.hasNextDouble()) {
                    bet = sc.nextDouble();
                    if (bet > 0) {
                        break; // valid bet
                    } else {
                        System.out.println("Invalid, try again. Bet must be greater than 0.");
                    }
                } else {
                    System.out.println("Invalid, try again. Please enter a number.");
                    sc.next(); // discard invalid input
                }
            }

            // --- Generate three random numbers for slot reels (1–6) ---
            int r1 = rng.nextInt(6) + 1;
            int r2 = rng.nextInt(6) + 1;
            int r3 = rng.nextInt(6) + 1;

            // Get the names of the symbols
            String s1 = symbolFor(r1);
            String s2 = symbolFor(r2);
            String s3 = symbolFor(r3);

            // Display the results of the spin
            System.out.println("\nReels: [" + s1 + " | " + s2 + " | " + s3 + "]");

            // --- Determine winnings based on matches ---
            double multiplier;
            if (r1 == r2 && r2 == r3) {
                multiplier = 10.0; // 3 symbols match
            } else if (r1 == r2 || r1 == r3 || r2 == r3) {
                multiplier = 2.0;  // 2 symbols match
            } else {
                multiplier = 0.0;  // no match
            }

            // --- Calculate winnings and net result ---
            double winnings = bet * multiplier;
            double net = winnings - bet;

            // Add the net change to the balance
            balance += net;   // <-- NEW: balance updates every turn

            // Display the results
            System.out.println("Payout: " + money.format(winnings));

            if (net > 0)
                System.out.println("You gained " + money.format(net) + "!");
            else if (net < 0)
                System.out.println("You lost " + money.format(Math.abs(net)) + ".");
            else
                System.out.println("You broke even.");

            // Display running balance
            System.out.println("Current balance: " + money.format(balance));

            // --- Ask user if they want to play again ---
            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next();

            // Input validation for playAgain
            while (!playAgain.equalsIgnoreCase("yes") && !playAgain.equalsIgnoreCase("no")) {
                System.out.print("Invalid, try again. Enter 'yes' or 'no': ");
                playAgain = sc.next();
            }

            System.out.println(); // spacing
        }

        // Close scanner
        sc.close();
        System.out.println("Final balance: " + money.format(balance));
        System.out.println("Thanks for playing!");
    }
}

//used ai to explain the purpose of the game and to understand the rules of the slot machine simulation.
