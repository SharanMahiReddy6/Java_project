package api;
import model.*;
import service.*;
import java.util.Collection;
import java.util.List;

public class AdminResource {
    private static AdminResource instance;
    private final CustomerService cservice = CustomerService.getInstance();
    private final ReservationService rservice = ReservationService.getInstance();

    // Private constructor for singleton
    private AdminResource() {}

    public static AdminResource getInstance() {
        if (instance == null) {
            instance = new AdminResource();
        }
        return instance;
    }


    public Customer getCustomer(String email) {
        return cservice.getCustomer(email);
    }
    public void addRoom(List<IRoom> rooms) {
        for (IRoom room : rooms) {
            rservice.addRoom(room);
        }
    }

    public void addRoom(IRoom room) {
        rservice.addRoom(room);
    }

    public Collection<IRoom> getAllRooms() {
        return rservice.getAllRooms();
    }


    public Collection<Customer> getAllCustomers() {
        return cservice.getAllCustomers();
    }

    public void displayAllReservations() {
        rservice.printAllReservation();
    }
}
