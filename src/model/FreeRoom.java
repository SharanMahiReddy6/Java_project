package model;

public class FreeRoom extends Room{
    public FreeRoom(String roomnum, RoomType rType) {
        super(roomnum, 0.0, rType);
    }

    @Override
    public String toString() {
        return "FreeRoom: " + super.toString();
    }
}
