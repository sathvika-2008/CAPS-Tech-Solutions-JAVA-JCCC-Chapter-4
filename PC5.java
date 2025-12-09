import java.util.Scanner;

/**
 * LetterCounter – Counts how many times a specific character
 * appears in a user-entered line of text.
 */
public class PC5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Get a non-empty line of text ---
        String line = "";
        while (true) {
            System.out.print("Enter a line of text: ");
            line = sc.nextLine().trim();
            if (!line.isEmpty()) break;
            System.out.println("Invalid, try again.");
        }

        // --- Get exactly one character to search for ---
        char target;
        while (true) {
            System.out.print("Enter exactly one character to count: ");
            String input = sc.nextLine();
            if (input.length() == 1) {
                target = input.charAt(0); 
                break;
            } else {
                System.out.println("Invalid, try again.");
            }
        }

        // --- Count how many times the target appears ---
        int count = 0;
        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) == target) {
                count++;
            }
        }

        // --- Display the result ---
        System.out.println("Occurrences of '" + target + "': " + count);
        sc.close();
    }
}
