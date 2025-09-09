package ticketbooking;

public class RegularSeat extends Seat {

    public RegularSeat(String seatNo, String section, double basePrice) {
        super(seatNo, section, "Regular", basePrice);
    }

    @Override
    public double price() {
        return basePrice;
    }

    @Override
    public String display() {
        return seatNo + " [Regular, " + section + "] Rs." + price() + " (" + getStatus() + ")";
    }
}
