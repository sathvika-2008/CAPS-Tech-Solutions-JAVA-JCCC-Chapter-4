import java.util.Random;
import java.util.Scanner;

/**
 * RandomNumberGuessingGame
 */
public class PC17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rng = new Random();

        // Generate a random number between 1 and 100
        int secret = rng.nextInt(100) + 1;

        // Introduce the game
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("Try to guess it!\n");

        // Loop until the user guesses correctly
        while (true) {
            int guess = 0;

            // --- Input validation loop ---
            while (true) {
                System.out.print("Enter your guess (1-100): ");
                if (sc.hasNextInt()) {
                    guess = sc.nextInt();
                    if (guess >= 1 && guess <= 100) {
                        break; // valid input
                    } else {
                        System.out.println("Invalid, try again. Must be between 1 and 100.");
                    }
                } else {
                    System.out.println("Invalid, try again. Please enter a number.");
                    sc.next(); // discard invalid input
                }
            }

            // --- Compare guess to secret number ---
            if (guess < secret) {
                System.out.println("Too low. Try again!\n");
            } else if (guess > secret) {
                System.out.println("Too high. Try again!\n");
            } else {
                System.out.println(" Correct! You guessed the number!");
                break; // exit loop when correct
            }
        }

        // Close scanner
        sc.close();
    }
}
