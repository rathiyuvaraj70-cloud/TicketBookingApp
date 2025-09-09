package ticketbooking;

import java.util.ArrayList;
import java.util.List;

public class Event {
    private static int counter = 1;
    private int eventId;
    private String name;
    private String date;
    private String venue;
    private List<Seat> seatMap;

    public Event(String name, String date, String venue) {
        this.eventId = counter++;
        this.name = name;
        this.date = date;
        this.venue = venue;
        this.seatMap = new ArrayList<>();
    }

    public int getEventId() { return eventId; }
    public String getName() { return name; }
    public String getDate() { return date; }
    public String getVenue() { return venue; }
    public List<Seat> getSeatMap() { return seatMap; }

    public void addSeat(Seat seat) {
        seatMap.add(seat);
    }

    public List<Seat> availableSeats() {
        List<Seat> result = new ArrayList<>();
        for (Seat s : seatMap) {
            if (s.getStatus().equals("Available")) result.add(s);
        }
        return result;
    }

    public void showSummary() {
        System.out.println("Event[" + eventId + "] " + name + " @ " + venue + " on " + date);
    }

    public double occupancyPercent() {
        int booked = 0;
        for (Seat s : seatMap) {
            if (s.getStatus().equals("Booked")) booked++;
        }
        return (seatMap.size() == 0) ? 0 : (booked * 100.0 / seatMap.size());
    }
}
