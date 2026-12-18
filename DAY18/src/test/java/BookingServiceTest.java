
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingDao bookingDao;

    @Mock
    private PaymentGateway paymentGateway;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void testSuccessfulBooking() {

        Booking booking = new Booking("Rahul", "A1", 2000);

        when(bookingDao.isSeatAvailable("A1")).thenReturn(true);
        when(paymentGateway.makePayment(2000)).thenReturn(true);
        when(bookingDao.save(booking)).thenReturn(booking);

        Booking result = bookingService.book(booking);

        assertNotNull(result);

        ArgumentCaptor<Booking> captor =
                ArgumentCaptor.forClass(Booking.class);

        verify(bookingDao).save(captor.capture());

        assertEquals("Rahul",
                captor.getValue().getCustomerName());

        verify(paymentGateway, times(1)).makePayment(2000);
        verify(bookingDao, times(1)).save(booking);
    }

    @Test
    void testPaymentFailure() {

        Booking booking = new Booking("Rahul", "A1", 2000);

        when(bookingDao.isSeatAvailable("A1")).thenReturn(true);
        when(paymentGateway.makePayment(2000)).thenReturn(false);

        assertThrows(RuntimeException.class,
                () -> bookingService.book(booking));

        verify(bookingDao, never()).save(any());
    }

    @Test
    void testDatabaseFailure() {

        Booking booking = new Booking("Rahul", "A1", 2000);

        when(bookingDao.isSeatAvailable("A1")).thenReturn(true);
        when(paymentGateway.makePayment(2000)).thenReturn(true);

        when(bookingDao.save(booking))
                .thenThrow(new RuntimeException("Database error"));

        assertThrows(RuntimeException.class,
                () -> bookingService.book(booking));

        verify(paymentGateway, times(1)).makePayment(2000);
        verify(bookingDao, times(1)).save(booking);
    }

    @Test
    void testUnavailableSeat() {

        Booking booking = new Booking("Rahul", "A1", 2000);

        when(bookingDao.isSeatAvailable("A1")).thenReturn(false);

        assertThrows(IllegalStateException.class,
                () -> bookingService.book(booking));

        verify(paymentGateway, never()).makePayment(anyDouble());
        verify(bookingDao, never()).save(any());
    }

    @Test
    void testOptionalBooking() {

        Booking booking = new Booking("Rahul", "A1", 2000);

        when(bookingDao.findById(1L))
                .thenReturn(Optional.of(booking));

        Optional<Booking> result = bookingService.getBooking(1L);

        assertTrue(result.isPresent());
        assertEquals("Rahul", result.get().getCustomerName());
    }

    @Test
    void testOptionalEmpty() {

        when(bookingDao.findById(2L))
                .thenReturn(Optional.empty());

        Optional<Booking> result = bookingService.getBooking(2L);

        assertTrue(result.isEmpty());
    }

    @Test
    void testStreamMethod() {

        List<Booking> bookings = List.of(
                new Booking("Rahul", "A1", 2000),
                new Booking("Priya", "A2", 5000),
                new Booking("John", "A3", 1000)
        );

        when(bookingDao.findAll()).thenReturn(bookings);

        List<Booking> result = bookingService
                .getBookingsAboveAmount(1500)
                .toList();

        assertEquals(2, result.size());
    }

    @ParameterizedTest
    @CsvSource({
            "A1, true",
            "B2, false",
            "C3, true"
    })
    void testSeatAvailability(String seat, boolean expected) {

        when(bookingDao.isSeatAvailable(seat)).thenReturn(expected);

        assertEquals(expected,
                bookingService.isSeatAvailable(seat));
    }

    @Test
    void testInvalidSeat() {

        assertFalse(bookingService.isSeatAvailable(""));
        assertFalse(bookingService.isSeatAvailable(null));

        verify(bookingDao, never()).isSeatAvailable(any());
    }
}
