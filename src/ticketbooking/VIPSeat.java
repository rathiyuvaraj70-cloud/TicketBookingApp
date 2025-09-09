package ticketbooking;

public class VIPSeat extends Seat {

    public VIPSeat(String seatNo, String section, double basePrice) {
        super(seatNo, section, "VIP", basePrice);
    }

    @Override
    public double price() {
        return basePrice + 500; // VIP has additional cost
    }

    @Override
    public String display() {
        return seatNo + " [VIP, " + section + "] Rs." + price() + " (" + getStatus() + ")";
    }
}
