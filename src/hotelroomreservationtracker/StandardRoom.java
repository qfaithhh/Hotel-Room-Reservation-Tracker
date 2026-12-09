
package hotelroomreservationtracker;
// INHERITANCE: StandardRoom inherits properties and methods from Room.
public class StandardRoom extends Room {
    private String bedType;

    // Constructor
    public StandardRoom(int roomNumber, String bedType) {
        super(roomNumber);
        this.bedType = bedType;
    }

    // Getter
    public String getBedType() {
        return bedType;
    }

    // POLYMORPHISM: Returns Standard as this room's type.
    @Override
    public String getRoomType() {
        return "Standard";
    }
}
