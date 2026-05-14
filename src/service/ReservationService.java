package service;
import model.*;
import java.util.*;
public class ReservationService {
    private static ReservationService instance = null;

    private final Map<String, IRoom> rMap = new HashMap<>();
    private final Set<Reservation> reserve = new HashSet<>();

    private ReservationService() {}

    public static ReservationService getInstance() {
        if (instance == null) {
            instance = new ReservationService();
        }
        return instance;
    }

    public void addRoom(IRoom room) {
        if (!rMap.containsKey(room.getRoomNumber())) {
            rMap.put(room.getRoomNumber(), room);
        }
    }

    public IRoom getARoom(String roomNumber) {
        return rMap.get(roomNumber);
    }

    public Reservation reserveARoom(Customer customer, IRoom room, Date checkIn, Date checkOut) {
        for (Reservation res : reserve) {
            if (res.getRoom().getRoomNumber().equals(room.getRoomNumber())) {
                if (datesOverlap(checkIn, checkOut, res.getCheckInDate(), res.getCheckOutDate())) {
                    System.out.println("Room " + room.getRoomNumber() + " is already booked for those dates.");
                    return null;
                }
            }
        }

        Reservation newReservation = new Reservation(customer, room, checkIn, checkOut);
        reserve.add(newReservation);
        System.out.println("Room " + room.getRoomNumber() + " successfully booked for " + customer.getFirstName());
        return newReservation;
    }

    public Collection<IRoom> findRooms(Date checkIn, Date checkOut) {
        List<IRoom> availableRooms = new ArrayList<>();

        for (IRoom room : rMap.values()) {
            boolean available = true;
            for (Reservation res : reserve) {
                if (res.getRoom().getRoomNumber().equals(room.getRoomNumber())) {
                    if (datesOverlap(checkIn, checkOut, res.getCheckInDate(), res.getCheckOutDate())) {
                        available = false;
                        break;
                    }
                }
            }
            if (available) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }
    public Collection<Reservation> getCustomersReservation(Customer customer) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation res : reserve) {
            if (res.getCustomer().equals(customer)) {
                result.add(res);
            }
        }
        return result;
    }
    public void printAllReservation() {
        if (reserve.isEmpty()) {
            System.out.println("no reservations found.");
        } else {
            for (Reservation res : reserve) {
                System.out.println(res);
            }
        }
    }
    public Collection<IRoom> getAllRooms() {
        return rMap.values();
    }

    private boolean datesOverlap(Date start1, Date end1, Date start2, Date end2) {
        return !(end1.before(start2) || start1.after(end2));
    }
}
