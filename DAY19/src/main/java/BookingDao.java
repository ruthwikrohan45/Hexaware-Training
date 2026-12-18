
import java.util.List;
import java.util.Optional;

public interface BookingDao {

    Booking save(Booking booking);

    Optional<Booking> findById(Long id);

    List<Booking> findAll();

    boolean isSeatAvailable(String seatNumber);
}
