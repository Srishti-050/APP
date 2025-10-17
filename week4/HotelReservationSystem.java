import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

// Room class
class Room {
    private int roomNumber;
    private String type;
    private double price;
    private boolean available;

    public Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.available = true;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public void displayRoom() {
        System.out.println("Room No: " + roomNumber + ", Type: " + type + ", Price: " + price + ", Available: " + available);
    }
}

// Customer class
class Customer {
    private String name;
    private String contact;

    public Customer(String name, String contact) {
        this.name = name;
        this.contact = contact;
    }

    public String getName() { return name; }
    public String getContact() { return contact; }
}

// Reservation class
class Reservation {
    private Customer customer;
    private Room room;
    private String date; // format: YYYY-MM-DD

    public Reservation(Customer customer, Room room, String date) {
        this.customer = customer;
        this.room = room;
        this.date = date;
    }

    public Customer getCustomer() { return customer; }
    public Room getRoom() { return room; }
    public String getDate() { return date; }

    // Save reservation to CSV file
    public void saveToFile() {
        try (FileWriter fw = new FileWriter("reservations.csv", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(customer.getName() + "," + customer.getContact() + "," + room.getRoomNumber() + "," + date);
        } catch (IOException e) {
            System.out.println("Error saving reservation: " + e.getMessage());
        }
    }
}

// Hotel Management class
public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Sample rooms
        rooms.add(new Room(101, "Single", 100));
        rooms.add(new Room(102, "Double", 150));
        rooms.add(new Room(103, "Suite", 250));

        while (true) {
            System.out.println("\nHotel Reservation System");
            System.out.println("1. Display Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> displayRooms();
                case 2 -> bookRoom();
                case 3 -> cancelReservation();
                case 4 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // Display rooms and availability
    static void displayRooms() {
        for (Room room : rooms) {
            room.displayRoom();
        }
    }

    // Book a room
    static void bookRoom() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your contact: ");
        String contact = sc.nextLine();
        System.out.print("Enter room number: ");
        int roomNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter booking date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        Room selectedRoom = null;
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNo) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room not found!");
            return;
        }

        if (!isRoomAvailable(roomNo, date)) {
            System.out.println("Room not available on this date!");
            return;
        }

        Customer customer = new Customer(name, contact);
        Reservation reservation = new Reservation(customer, selectedRoom, date);
        reservation.saveToFile();
        System.out.println("Room booked successfully!");
    }

    // Cancel reservation
    static void cancelReservation() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter room number: ");
        int roomNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter booking date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        try {
            File inputFile = new File("reservations.csv");
            File tempFile = new File("temp.csv");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            PrintWriter writer = new PrintWriter(new FileWriter(tempFile));

            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(name) && Integer.parseInt(parts[2]) == roomNo && parts[3].equals(date)) {
                    found = true;
                    continue; // skip this line to delete
                }
                writer.println(line);
            }

            writer.close();
            reader.close();

            if (!inputFile.delete() || !tempFile.renameTo(inputFile)) {
                System.out.println("Error updating reservations file.");
            }

            if (found) System.out.println("Reservation canceled successfully!");
            else System.out.println("Reservation not found!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Check if room is available on a given date
    static boolean isRoomAvailable(int roomNo, String date) {
        try (BufferedReader br = new BufferedReader(new FileReader("reservations.csv"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int bookedRoom = Integer.parseInt(parts[2]);
                String bookedDate = parts[3];
                if (bookedRoom == roomNo && bookedDate.equals(date)) {
                    return false;
                }
            }
        } catch (FileNotFoundException e) {
            // File not created yet, so all rooms are available
        } catch (IOException e) {
            System.out.println("Error reading reservations file: " + e.getMessage());
        }
        return true;
    }
}
