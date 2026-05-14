package model;

public class Room implements IRoom{
    private String Roomnum;
    private Double price;
    private RoomType Roomtype;

    public Room(String Roomnum, Double price, RoomType Roomtype) {
        this.Roomnum = Roomnum;
        this.price = price;
        this.Roomtype = Roomtype;
    }

    @Override
    public String getRoomNumber() {
        return Roomnum;
    }

    @Override
    public Double getRoomPrice() {
        return price;
    }

    @Override
    public RoomType getRoomType() {

        return Roomtype;
    }

    @Override
    public boolean isFree() {
        return price == 0.0;
    }

    @Override
    public String toString() {
        String priceInfo = (price == 0.0) ? "Free" : "$" + price + " per night";
        return String.format("Room %s (%s) - %s", Roomnum, Roomtype, priceInfo);
    }
}
