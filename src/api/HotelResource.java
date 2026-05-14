package api;
import model.*;
import service.*;
import java.util.Collection;
import java.util.Date;
public class HotelResource {
    private static HotelResource instance;
    private CustomerService cservice = CustomerService.getInstance();
    private ReservationService rservice = ReservationService.getInstance();

    private HotelResource() {}

    public static HotelResource getInstance() {
        if (instance == null) {
            instance = new HotelResource();
        }
        return instance;
    }

    public Customer getCustomer(String email) {
        return cservice.getCustomer(email);
    }

    public void createACustomer(String mail, String fname, String lname) {
        cservice.addCustomer(mail, fname, lname);
    }

    public IRoom getRoom(String roomNumber) {
        return rservice.getARoom(roomNumber);
    }

    public Reservation bookARoom(String cust_email, IRoom room, Date checkIn, Date checkOut) {
        Customer cust = getCustomer(cust_email);
        return rservice.reserveARoom(cust, room, checkIn, checkOut);
    }

    public Collection<Reservation> getCustomersReservations(String customerEmail) {
        Customer customer = getCustomer(customerEmail);
        return rservice.getCustomersReservation(customer);
    }

    public Collection<IRoom> findARoom(Date checkIn, Date checkOut) {
        return rservice.findRooms(checkIn, checkOut);
    }
}
