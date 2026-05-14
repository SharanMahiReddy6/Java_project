package model;

public interface IRoom {
    String getRoomNumber();  // unique room id
    Double getRoomPrice();
    RoomType getRoomType();
    boolean isFree();
}
