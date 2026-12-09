public class Venue {
    private String venueName;
    private String location;
    private int capacity;

    public String getVenueName() {
        return venueName;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void display() {
        System.out.println("Venue Name: " + venueName);
        System.out.println("Location: " + location);
        System.out.println("Capacity: " + capacity);
    }
}