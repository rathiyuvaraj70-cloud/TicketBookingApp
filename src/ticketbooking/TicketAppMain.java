package ticketbooking;

import java.util.List;

public class TicketAppMain {
    public static void main(String[] args) {
        TicketingService service = new TicketingService();

        Event concert = new Event("Rock Concert", "2025-10-05", "Grand Arena");

        for (int i = 1; i <= 2; i++)
            concert.addSeat(new VIPSeat("A" + i, "VIP", 2000));

        for (int i = 1; i <= 3; i++)
            concert.addSeat(new RegularSeat("B" + i, "Regular", 500));

        service.addEvent(concert);

        // Booking created with your name
        List<Seat> seatsToBook = service.findSeats(concert.getEventId(), 2);
        Booking b1 = service.book(concert.getEventId(), "Dulsiya", seatsToBook);
        b1.printReceipt();

        // Example: Change name after booking (optional)
        b1.setBuyer("Dulsiya Yuvaraj");
        System.out.println("\nUpdated Receipt After Buyer Name Change:");
        b1.printReceipt();

        service.cancel(b1.getBookingId());

        System.out.println("\n Sales Summary ");
        for (Event e : service.searchEvents("")) {
            e.showSummary();
            System.out.printf("Occupancy: %.2f%%\n", e.occupancyPercent());
        }

        System.out.println("Total Revenue: Rs." + TicketingService.getTotalRevenue());
    }
}


