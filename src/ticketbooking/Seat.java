package ticketbooking;

public abstract class Seat {
    protected String seatNo;
    protected String section;
    protected String type;
    protected double basePrice;
    private String status;

    public Seat(String seatNo, String section, String type, double basePrice) {
        this.seatNo = seatNo;
        this.section = section;
        this.type = type;
        this.basePrice = basePrice;
        this.status = "Available";
    }

    public String getSeatNo() { return seatNo; }
    public String getSection() { return section; }
    public String getType() { return type; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getPrice() { return price(); }

    public abstract double price();
    public abstract String display();
}
