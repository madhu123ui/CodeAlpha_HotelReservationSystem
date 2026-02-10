import java.io.*;
import java.util.*;

class Room {
    int roomNumber;
    String category;
    boolean isBooked;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.isBooked = false;
    }
}

class Booking {
    String customerName;
    int roomNumber;
    String category;

    Booking(String name, int roomNumber, String category) {
        this.customerName = name;
        this.roomNumber = roomNumber;
        this.category = category;
    }
}

public class HotelReservationSystem {

    static List<Room> rooms = new ArrayList<>();
    static List<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "bookings.txt";

    public static void main(String[] args) {
        loadRooms();
        loadBookings();

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> viewRooms();
                case 2 -> bookRoom();
                case 3 -> cancelBooking();
                case 4 -> viewBookings();
                case 5 -> {
                    saveBookings();
                    System.out.println("Thank you! System closed.");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // Load rooms (fixed rooms)
    static void loadRooms() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
    }

    // View all rooms
    static void viewRooms() {
        System.out.println("\n--- Room List ---");
        for (Room r : rooms) {
            System.out.println("Room " + r.roomNumber + " | " + r.category + " | " + (r.isBooked ? "Booked" : "Available"));
        }
    }

    // Book room
    static void bookRoom() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Choose Category (Standard/Deluxe/Suite): ");
        String cat = sc.nextLine();

        for (Room r : rooms) {
            if (r.category.equalsIgnoreCase(cat) && !r.isBooked) {
                r.isBooked = true;
                bookings.add(new Booking(name, r.roomNumber, r.category));
                System.out.println("Room booked successfully! Room No: " + r.roomNumber);
                System.out.println("Payment Successful (Simulation)");
                return;
            }
        }
        System.out.println("No available rooms in this category.");
    }

    // Cancel booking
    static void cancelBooking() {
        System.out.print("Enter your name to cancel booking: ");
        String name = sc.nextLine();

        Iterator<Booking> it = bookings.iterator();
        while (it.hasNext()) {
            Booking b = it.next();
            if (b.customerName.equalsIgnoreCase(name)) {
                it.remove();
                for (Room r : rooms) {
                    if (r.roomNumber == b.roomNumber) {
                        r.isBooked = false;
                    }
                }
                System.out.println("Booking cancelled for " + name);
                return;
            }
        }
        System.out.println("No booking found.");
    }

    // View all bookings
    static void viewBookings() {
        System.out.println("\n--- Booking Details ---");
        if (bookings.isEmpty()) {
            System.out.println("No bookings yet.");
        }
        for (Booking b : bookings) {
            System.out.println("Name: " + b.customerName + " | Room: " + b.roomNumber + " | Category: " + b.category);
        }
    }

    // Save bookings to file
    static void saveBookings() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Booking b : bookings) {
                pw.println(b.customerName + "," + b.roomNumber + "," + b.category);
            }
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    // Load bookings from file
    static void loadBookings() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                bookings.add(new Booking(data[0], Integer.parseInt(data[1]), data[2]));
                for (Room r : rooms) {
                    if (r.roomNumber == Integer.parseInt(data[1])) {
                        r.isBooked = true;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }
}
