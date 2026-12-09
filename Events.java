public class Events {
	private int eventId;
    public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	private String customerName;
    private String eventName;
    private int actualAttendees;
    
    

    public int getActualAttendees() {
		return actualAttendees;
	}

	public void setActualAttendees(int actualAttendees) {
		this.actualAttendees = actualAttendees;
	}

	public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public void display() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Event Name: " + eventName);
    }
}