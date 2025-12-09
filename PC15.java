import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * UppercaseFileConverter
 * -----------------------
 * This program asks the user for:
 *  1. The name of an existing text file to read
 *  2. The name of a new file to create for writing
 *
 * It reads every line from the first file, converts it to uppercase,
 * and writes those lines into the new file.
 */
public class PC15 {
    public static void main(String[] args) throws IOException {
        Scanner kb = new Scanner(System.in);

        File inputFile = null;   // the file to read from
        PrintWriter out = null;  // the file to write to
        Scanner in = null;       // used to read lines from input file

        // --- Explain what the program does ---
        System.out.println("Welcome to the Uppercase File Converter!");
        System.out.println("You will enter the name of a text file to read,");
        System.out.println("and the name of a new file to create with all-uppercase text.\n");

        // --- Ask user for the input file name ---
        while (true) {
            System.out.println("Enter the name of the file you want to convert.");
            System.out.println("Example: PC15.txt");
            System.out.print("File to read: ");
            String inputName = kb.nextLine().trim();

            inputFile = new File(inputName);

            // check if file exists
            if (inputFile.exists() && inputFile.isFile()) {
                break;
            } else {
                System.out.println("Invalid, try again. File not found.\n");
            }
        }

        // --- Ask user for the name of the new file ---
        System.out.println("\nEnter a name for the NEW file that will contain the uppercase version.");
        System.out.println("Example: uppercase_notes.txt");
        System.out.print("File to create: ");
        String outputName = kb.nextLine().trim();

        // open both files
        in = new Scanner(inputFile);
        out = new PrintWriter(outputName);

        // --- Read, convert, and write lines ---
        while (in.hasNextLine()) {
            String line = in.nextLine();          // read a line from input file
            out.println(line.toUpperCase());      // convert to uppercase and write
        }

        // close all files
        in.close();
        out.close();
        kb.close();

        // --- Final message ---
        System.out.println("\nDone! The new uppercase file has been saved as: " + outputName);
    }
}
