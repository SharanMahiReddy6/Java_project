package ui;
import api.AdminResource;
import model.*;
import java.util.Collection;
import java.util.Scanner;

public class AdminMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final AdminResource aresource = AdminResource.getInstance();

    public void start() {
        String choice;
        do {
            System.out.println("\n=== ADMIN MENU ===");
            System.out.println("1. See all Customers");
            System.out.println("2. See all Rooms");
            System.out.println("3. See all Reservations");
            System.out.println("4. Add a Room");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = scanner.nextLine();

            switch (choice) {
                case "1" -> seeAllCustomers();
                case "2" -> seeAllRooms();
                case "3" -> seeAllReservations();
                case "4" -> addRoomFlow();
                case "5" -> System.out.println("Returning to Main Menu...");
                default -> System.out.println("Invalid option. Please try again.");
            }

        } while (!choice.equals("5"));
    }
    private void seeAllCustomers() {
        var customers = aresource.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
        } else {
            customers.forEach(System.out::println);
        }
    }
    private void seeAllRooms() {
        Collection<IRoom> rooms = aresource.getAllRooms();
        if (rooms.isEmpty()) {
            System.out.println("No rooms found.");
        } else {
            rooms.forEach(System.out::println);
        }
    }
    private void seeAllReservations() {
        aresource.displayAllReservations();
    }

    private void addRoomFlow() {
        boolean addMoreRooms = true;
        while (addMoreRooms) {
            System.out.print("Enter room number: ");
            String roomNumber = scanner.nextLine();
            System.out.print("Enter price per night: ");
            double price = getValidPrice();
            RoomType roomType = getRoomType();
            IRoom room;
            if (price == 0) {
                room = new FreeRoom(roomNumber, roomType);
            } else {
                room = new Room(roomNumber, price, roomType);
            }

            aresource.addRoom(room);
            System.out.println("Room added successfully: " + room);
            boolean validResponse = false;
            while (!validResponse) {
                System.out.print("Do you want to add another room? (Y/N): ");
                String response = scanner.nextLine().trim().toLowerCase();
                if (response.equals("y")) {
                    addMoreRooms = true;
                    validResponse = true;
                } else if (response.equals("n")) {
                    addMoreRooms = false;
                    validResponse = true;
                } else {
                    System.out.println("Invalid input. Please enter Y or N.");
                }
            }
        }
    }

    private double getValidPrice() {
        double price = 0;
        boolean valid = false;
        while (!valid) {
            try {
                price = Double.parseDouble(scanner.nextLine());
                if (price < 0) {
                    System.out.print("Price cannot be negative. Enter again: ");
                } else {
                    valid = true;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid price. Enter again: ");
            }
        }
        return price;
    }

    private RoomType getRoomType() {
        while (true) {
            System.out.print("Enter room type (1 for SINGLE, 2 for DOUBLE): ");
            String input = scanner.nextLine();
            if (input.equals("1")) return RoomType.SINGLE;
            if (input.equals("2")) return RoomType.DOUBLE;
            System.out.println("Invalid choice. Try again.");
        }
    }
}
