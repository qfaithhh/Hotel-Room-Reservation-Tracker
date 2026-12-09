
package hotelroomreservationtracker;
// INHERITANCE: DeluxeRoom inherits properties and methods from Room.
public class DeluxeRoom extends Room {
    private String extraFeature;

    // Constructor
    public DeluxeRoom(int roomNumber, String extraFeature) {
        super(roomNumber);
        this.extraFeature = extraFeature;
    }

    // Getter
    public String getExtraFeature() {
        return extraFeature;
    }

  // POLYMORPHISM: Returns Deluxe as this room's type.
    @Override
    public String getRoomType() {
        return "Deluxe";
    }
}
