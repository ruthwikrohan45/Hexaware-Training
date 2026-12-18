
public class Booking {

    private String customerName;
    private String seatNumber;
    private double amount;

    public Booking(String customerName, String seatNumber, double amount) {
        this.customerName = customerName;
        this.seatNumber = seatNumber;
        this.amount = amount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public double getAmount() {
        return amount;
    }
}
