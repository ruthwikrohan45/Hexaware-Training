
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class BookingService {

    private final BookingDao bookingDao;
    private final PaymentGateway paymentGateway;

    public BookingService(BookingDao bookingDao,
                          PaymentGateway paymentGateway) {
        this.bookingDao = bookingDao;
        this.paymentGateway = paymentGateway;
    }

    public Booking book(Booking booking) {

        if (!isSeatAvailable(booking.getSeatNumber())) {
            throw new IllegalStateException("Seat not available");
        }

        boolean payment = paymentGateway.makePayment(booking.getAmount());

        if (!payment) {
            throw new RuntimeException("Payment failed");
        }

        return bookingDao.save(booking);
    }

    public boolean isSeatAvailable(String seatNumber) {

        if (seatNumber == null || seatNumber.isBlank()) {
            return false;
        }

        return bookingDao.isSeatAvailable(seatNumber);
    }

    public Optional<Booking> getBooking(Long id) {
        return bookingDao.findById(id);
    }

    public Stream<Booking> getBookingsAboveAmount(double amount) {
        return bookingDao.findAll()
                .stream()
                .filter(booking -> booking.getAmount() > amount);
    }
}
