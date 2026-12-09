import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Events n1 = null, n2 = null, n3 = null, n4 = null, n5 = null;
        Venue v1 = null, v2 = null, v3 = null, v4 = null, v5 = null;
        Payment p1 = null, p2 = null, p3 = null, p4 = null, p5 = null;

        int nextId = 1, choice, count = 0;

        do {
            System.out.println("\n===== EVENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Event");
            System.out.println("2. View Event");
            System.out.println("3. Update Event");
            System.out.println("4. Delete Event");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (count == 5) {
                        System.out.println("Event Limit Reached!");
                        break;
                    }

                    Events n = new Events();
                    Venue v = new Venue();
                    Payment p = new Payment();

                    n.setEventId(nextId);

                    System.out.print("Enter Customer Name: ");
                    n.setCustomerName(sc.nextLine());

                    System.out.print("Enter Event Name: ");
                    n.setEventName(sc.nextLine());

                    System.out.print("Enter Venue Name: ");
                    v.setVenueName(sc.nextLine());

                    System.out.print("Enter Location: ");
                    v.setLocation(sc.nextLine());

                    System.out.print("Enter Venue Capacity: ");
                    int capacity = sc.nextInt();

                    System.out.print("Enter Actual Attendees Count: ");
                    int attendees = sc.nextInt();
                    sc.nextLine();

                    if (capacity <= 0 || attendees < 0 || attendees > capacity) {
                        System.out.println("Invalid capacity or attendee count!");
                        break;
                    }

                    v.setCapacity(capacity);
                    n.setActualAttendees(attendees);

                    System.out.print("Enter Payment Amount: ");
                    p.setAmount(sc.nextDouble());
                    sc.nextLine();

                    System.out.print("Enter Payment Mode: ");
                    p.setPaymentMode(sc.nextLine());

                    if (n1 == null) {
                        n1 = n; v1 = v; p1 = p;
                    } else if (n2 == null) {
                        n2 = n; v2 = v; p2 = p;
                    } else if (n3 == null) {
                        n3 = n; v3 = v; p3 = p;
                    } else if (n4 == null) {
                        n4 = n; v4 = v; p4 = p;
                    } else {
                        n5 = n; v5 = v; p5 = p;
                    }

                    count++;
                    System.out.println("Event Added Successfully!");
                    System.out.println("Event ID: " + nextId);
                    nextId++;
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No Event Found!");
                    } else {
                        if (n1 != null) {
                            System.out.println("\n===== EVENT DETAILS =====");
                            n1.display(); v1.display(); p1.display();
                        }
                        if (n2 != null) {
                            System.out.println("\n===== EVENT DETAILS =====");
                            n2.display(); v2.display(); p2.display();
                        }
                        if (n3 != null) {
                            System.out.println("\n===== EVENT DETAILS =====");
                            n3.display(); v3.display(); p3.display();
                        }
                        if (n4 != null) {
                            System.out.println("\n===== EVENT DETAILS =====");
                            n4.display(); v4.display(); p4.display();
                        }
                        if (n5 != null) {
                            System.out.println("\n===== EVENT DETAILS =====");
                            n5.display(); v5.display(); p5.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Event ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    Events un = null;
                    Venue uv = null;
                    Payment up = null;

                    if (n1 != null && n1.getEventId() == updateId) {
                        un = n1; uv = v1; up = p1;
                    } else if (n2 != null && n2.getEventId() == updateId) {
                        un = n2; uv = v2; up = p2;
                    } else if (n3 != null && n3.getEventId() == updateId) {
                        un = n3; uv = v3; up = p3;
                    } else if (n4 != null && n4.getEventId() == updateId) {
                        un = n4; uv = v4; up = p4;
                    } else if (n5 != null && n5.getEventId() == updateId) {
                        un = n5; uv = v5; up = p5;
                    }

                    if (un == null) {
                        System.out.println("Event ID Not Found!");
                        break;
                    }

                    System.out.println("Update Event Details:");

                    System.out.print("Enter New Customer Name: ");
                    un.setCustomerName(sc.nextLine());

                    System.out.print("Enter New Event Name: ");
                    un.setEventName(sc.nextLine());

                    System.out.print("Enter New Venue Name: ");
                    uv.setVenueName(sc.nextLine());

                    System.out.print("Enter New Location: ");
                    uv.setLocation(sc.nextLine());

                    System.out.print("Enter New Venue Capacity: ");
                    int newCapacity = sc.nextInt();

                    System.out.print("Enter New Actual Attendees Count: ");
                    int newAttendees = sc.nextInt();

                    if (newCapacity <= 0 || newAttendees < 0 ||
                        newAttendees > newCapacity) {
                        System.out.println("Invalid capacity or attendee count!");
                        sc.nextLine();
                        break;
                    }

                    uv.setCapacity(newCapacity);
                    un.setActualAttendees(newAttendees);
                    sc.nextLine();

                    System.out.print("Enter New Payment Amount: ");
                    up.setAmount(sc.nextDouble());
                    sc.nextLine();

                    System.out.print("Enter New Payment Mode: ");
                    up.setPaymentMode(sc.nextLine());

                    System.out.println("Event Updated Successfully!");
                    break;

                case 4:
                    System.out.print("Enter Event ID to Delete: ");
                    int deleteId = sc.nextInt();

                    if (n1 != null && n1.getEventId() == deleteId) {
                        n1 = null; v1 = null; p1 = null;
                    } else if (n2 != null && n2.getEventId() == deleteId) {
                        n2 = null; v2 = null; p2 = null;
                    } else if (n3 != null && n3.getEventId() == deleteId) {
                        n3 = null; v3 = null; p3 = null;
                    } else if (n4 != null && n4.getEventId() == deleteId) {
                        n4 = null; v4 = null; p4 = null;
                    } else if (n5 != null && n5.getEventId() == deleteId) {
                        n5 = null; v5 = null; p5 = null;
                    } else {
                        System.out.println("Event ID Not Found!");
                        break;
                    }

                    count--;
                    System.out.println("Event Deleted Successfully!");
                    break;

                case 5:
                    System.out.println("Thank You! Exiting Program.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

    }
}