package ticketbooking;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TicketingService {
    private Map<Integer, Event> events = new HashMap<>();
    private Map<String, Booking> bookings = new HashMap<>();
    private static double totalRevenue = 0;

    public void addEvent(Event e) {
        events.put(e.getEventId(), e);
    }

    public List<Event> searchEvents(String keyword) {
        List<Event> result = new ArrayList<>();
        for (Event e : events.values()) {
            if (e.getName().toLowerCase().contains(keyword.toLowerCase())) result.add(e);
        }
        return result;
    }

    public List<Seat> findSeats(int eventId, int count) {
        List<Seat> result = new ArrayList<>();
        for (Seat s : events.get(eventId).availableSeats()) {
            result.add(s);
            if (result.size() == count) break;
        }
        return result;
    }

    public List<Seat> findSeats(int eventId, String type) {
        List<Seat> result = new ArrayList<>();
        for (Seat s : events.get(eventId).availableSeats()) {
            if (s.getType().equalsIgnoreCase(type)) result.add(s);
        }
        return result;
    }

    public Booking book(int eventId, String buyer, List<Seat> seats) {
        for (Seat s : seats) s.setStatus("Booked");
        Booking b = new Booking(eventId, buyer, seats);
        bookings.put(b.getBookingId(), b);
        totalRevenue += b.getAmount(); // FIXED: Missing semicolon added
        return b;
    }

    public void cancel(String bookingId) {
        Booking b = bookings.get(bookingId);
        if (b != null && b.getState().equals("Confirmed")) {
            b.cancel();
            System.out.println("Booking " + bookingId + " cancelled.");
        }
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }
}
