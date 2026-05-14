package model;
import java.util.Date;
public class Reservation {
    private Customer cust;
    private IRoom room;
    private Date Checkin;
    private Date Checkout;

    public Reservation(Customer cust, IRoom room, Date Checkin, Date Checkout) {
        this.cust = cust;
        this.room = room;
        this.Checkin = Checkin;
        this.Checkout = Checkout;
    }
    public Customer getCustomer() {
        return cust;
    }

    public IRoom getRoom() {
        return room;
    }

    public Date getCheckInDate() {
        return Checkin;
    }

    public Date getCheckOutDate() {
        return Checkout;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "customer=" + cust +
                ", room=" + room +
                ", checkIn=" + Checkin +
                ", checkOut=" + Checkout +
                '}';
    }
}
