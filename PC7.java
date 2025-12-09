import java.util.Scanner;
import java.text.NumberFormat;

/**
 * HotelOccupancy - Calculates the total and occupied rooms in a hotel.
 */
public class PC7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int floors = 0;

        // --- Input validation for number of floors ---
        while (true) {
            System.out.print("Enter number of floors (>= 1): ");
            if (sc.hasNextInt()) {
                floors = sc.nextInt();
                if (floors >= 1) {
                    break; // valid input
                } else {
                    System.out.println("Invalid, try again.");
                }
            } else {
                System.out.println("Invalid, try again.");
                sc.next(); // clear invalid input
            }
        }

        int totalRooms = 0;      // total rooms in hotel
        int totalOccupied = 0;   // total occupied rooms

        // --- Loop through each floor ---
        for (int floor = 1; floor <= floors; floor++) {
            int rooms = 0;
            int occ = 0;

            // Ask for number of rooms on this floor (must be >= 10)
            while (true) {
                System.out.print("Rooms on floor " + floor + " (>= 10): ");
                if (sc.hasNextInt()) {
                    rooms = sc.nextInt();
                    if (rooms >= 10) {
                        break;
                    } else {
                        System.out.println("Invalid, try again.");
                    }
                } else {
                    System.out.println("Invalid, try again.");
                    sc.next(); // discard bad input
                }
            }

            // Ask for occupied rooms (must be between 0 and total rooms)
            while (true) {
                System.out.print("Occupied on floor " + floor + " (0.." + rooms + "): ");
                if (sc.hasNextInt()) {
                    occ = sc.nextInt();
                    if (occ >= 0 && occ <= rooms) {
                        break;
                    } else {
                        System.out.println("Invalid, try again.");
                    }
                } else {
                    System.out.println("Invalid, try again.");
                    sc.next();
                }
            }

            // Add to totals
            totalRooms += rooms;
            totalOccupied += occ;
        }

        // --- Final calculations ---
        int unoccupied = totalRooms - totalOccupied;
        double rate = (double) totalOccupied / totalRooms;

        // Format the occupancy rate as a percentage
        NumberFormat pct = NumberFormat.getPercentInstance();
        pct.setMinimumFractionDigits(2);

        // --- Display summary ---
        System.out.println("\nHotel Summary:");
        System.out.println("Total rooms: " + totalRooms);
        System.out.println("Occupied rooms: " + totalOccupied);
        System.out.println("Unoccupied rooms: " + unoccupied);
        System.out.println("Occupancy rate: " + pct.format(rate));

        sc.close();
    }
}
