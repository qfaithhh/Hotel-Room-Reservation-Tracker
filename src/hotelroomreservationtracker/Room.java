
// PARENT
package hotelroomreservationtracker;
// ABSTRACTION: Abstract parent class for all room types.
public abstract class Room {
    
    private int roomNumber;
    private String guestName;
    private String status;
    
    // Constructor
    public Room(int roomNumber) {
          
        this.roomNumber = roomNumber;
        this.guestName = "None";
        this.status = "Available";
        
    }

    // ABSTRACT METHOD: Requires child classes to define their own room type.
    public abstract String getRoomType();

    // Getters
    public int getRoomNumber() {
        return roomNumber;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setGuestName(String guestName) {
        if (guestName != null && !guestName.trim().isEmpty()) {
            this.guestName = guestName;
        }
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
