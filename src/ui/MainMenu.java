package ui;
import api.HotelResource;
import model.Customer;
import model.IRoom;
import model.Reservation;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Calendar;
import java.util.Scanner;

public class MainMenu {
    private static final Scanner scanner = new Scanner(System.in);
    private static final HotelResource hresource = HotelResource.getInstance();
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

    public void start() {
        boolean exit = false;

        while (!exit) {
            System.out.println("====================================");
            System.out.println("Welcome to the Hotel Reservation App");
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Find and reserve a room");
            System.out.println("2. See my reservations");
            System.out.println("3. Create an account");
            System.out.println("4. Admin options");
            System.out.println("5. Exit the application");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> findAndReserveRoom();
                case "2" -> seeReservations();
                case "3" -> createAccount();
                case "4" -> {
                    AdminMenu adminMenu = new AdminMenu();
                    adminMenu.start();
                }
                case "5" -> {
                    System.out.println("Goodbye!");
                    exit = true;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
    private void findAndReserveRoom() {
        try {
            System.out.print("Enter your Check-In Date (dd-MM-yyyy): ");
            Date checkInDate = new SimpleDateFormat("dd-MM-yyyy").parse(scanner.nextLine());

            System.out.print("Enter your Check-Out Date (dd-MM-yyyy): ");
            Date checkOutDate = new SimpleDateFormat("dd-MM-yyyy").parse(scanner.nextLine());

            if (!checkOutDate.after(checkInDate)) {
                System.out.println("Check-Out date must be after Check-In date!");
                return;
            }

            Collection<IRoom> availableRooms = hresource.findARoom(checkInDate, checkOutDate);

            Date altCheckIn = null, altCheckOut = null;
            if (availableRooms.isEmpty()) {
                System.out.println("\nNo rooms available for the selected dates.");
                System.out.println("Searching for alternative dates.");

                Calendar cal = Calendar.getInstance();
                cal.setTime(checkInDate);
                cal.add(Calendar.DATE, 7);
                altCheckIn = cal.getTime();

                cal.setTime(checkOutDate);
                cal.add(Calendar.DATE, 7);
                altCheckOut = cal.getTime();

                availableRooms = hresource.findARoom(altCheckIn, altCheckOut);

                if (availableRooms.isEmpty()) {
                    System.out.println("No rooms available even for alternative dates.");
                    return;
                }

                System.out.println("New available dates found:");
                System.out.println("Check-In: " + new SimpleDateFormat("dd-MM-yyyy").format(altCheckIn));
                System.out.println("Check-Out: " + new SimpleDateFormat("dd-MM-yyyy").format(altCheckOut));

                if (!askYesNo("Would you like to see available rooms for these dates? (y/n): ")) {
                    System.out.println("Returning to Main Menu...");
                    return;
                }

                checkInDate = altCheckIn;
                checkOutDate = altCheckOut;
            }

            System.out.println("\nAvailable Rooms:");
            for (IRoom room : availableRooms) {
                System.out.println("Room Number: " + room.getRoomNumber() +
                        ", Price: $" + room.getRoomPrice() +
                        ", Type: " + room.getRoomType());
            }

            if (!askYesNo("Would you like to book a room? (y/n): ")) {
                System.out.println("Returning to Main Menu...");
                return;
            }

            System.out.print("Enter your email (name@domain.com): ");
            String email = scanner.nextLine();

            Customer customer = hresource.getCustomer(email);
            if (customer == null) {
                System.out.println("No account found with this email. Please create an account.");
                return;
            }

            System.out.print("Enter room number to reserve: ");
            String roomNumber = scanner.nextLine();
            IRoom room = hresource.getRoom(roomNumber);

            if (room == null) {
                System.out.println("Invalid room number.");
                return;
            }

            Reservation reservation = hresource.bookARoom(email, room, checkInDate, checkOutDate);
            if (reservation == null) {
                System.out.println("Room " + roomNumber + " is already booked for those dates.");
                return;
            }

            System.out.println("\n------------------------------------------------");
            System.out.println("Reservation successful!");
            System.out.println("------------------------------------------------");
            System.out.println("Reservation Details:");
            System.out.println("Customer: First Name: " + customer.getFirstName()
                    + ", Last Name: " + customer.getLastName()
                    + ", Email: " + customer.getEmail());
            System.out.println("Room: Room Number: " + room.getRoomNumber()
                    + ", Price: $" + room.getRoomPrice()
                    + ", Type: " + room.getRoomType());
            System.out.println("Check-In Date: " + checkInDate);
            System.out.println("Check-Out Date: " + checkOutDate);
            System.out.println("------------------------------------------------");

        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use dd/MM/yyyy (example: 7/11/2025).");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private boolean askYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String response = scanner.nextLine().trim().toLowerCase();
            if (response.equals("y")) return true;
            if (response.equals("n")) return false;
            System.out.println("Invalid input. Please enter Y or N.");
        }
    }
    private void seeReservations() {
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();
        Collection<Reservation> reservations = hresource.getCustomersReservations(email);

        if (reservations.isEmpty()) {
            System.out.println(" No reservations found for this email.");
        } else {
            System.out.println("Your reservations:");
            for (Reservation res : reservations) {
                System.out.println(res);
            }
        }
    }
    private void createAccount() {
        System.out.print("Enter Your Email(name@domain.com): ");
        String email = scanner.nextLine();

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();

        try {
            hresource.createACustomer(email, firstName, lastName);
            System.out.println("Account created successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println(" " + e.getMessage());
        }
    }
}
