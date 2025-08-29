package lab.camt.domain.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import th.camt.domain.Booking;
import th.camt.domain.Customer;
import th.camt.domain.Room;
import th.camt.domain.RoomDetail;
import th.camt.domain.repository.BookingRepository;
import th.camt.domain.repository.CustomerRepository;
import th.camt.domain.repository.RoomRepository;
import th.camt.domain.repository.RoomDetailRepository;

@DataJpaTest
public class BookingRepositoryTest {

    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    RoomRepository roomRepository;

    @Autowired
    RoomDetailRepository roomDetailRepository;

    private Customer customer;
    private Room room;

    @BeforeEach
    public void setUp() {
        customer = new Customer();
        customer.setName("John Doe");
        customer.setEmail("john.doe@example.com");
        customer = customerRepository.save(customer);

        RoomDetail detail = roomDetailRepository.save(new RoomDetail(null, "Standard", "Wi-Fi, TV"));
        room = new Room();
        room.setRoomNumber("101");
        room.setRoomDetail(detail);
        room = roomRepository.save(room);

        bookingRepository.save(new Booking(null, LocalDateTime.parse("2023-08-18T12:30:00"), LocalDateTime.parse("2023-08-19T12:30:00"), room, customer));
        bookingRepository.save(new Booking(null, LocalDateTime.parse("2023-08-19T12:30:00"), LocalDateTime.parse("2023-08-20T12:30:00"), room, customer));
    }

    @Test
    public void testFindByCustomer() {
        List<Booking> bookings = bookingRepository.findByCustomerId(customer.getId());
        assertEquals(2, bookings.size());
    }

    @Test
    public void testFindByRoom() {
        List<Booking> bookings = bookingRepository.findByRoomId(room.getId());
        assertEquals(2, bookings.size());
    }

    @Test
    public void testCreateBooking() {
        RoomDetail detail = roomDetailRepository.save(new RoomDetail(null, "Deluxe", "Wi-Fi, TV, Air Conditioning"));
        Room newRoom = new Room();
        newRoom.setRoomNumber("102");
        newRoom.setRoomDetail(detail);
        newRoom = roomRepository.save(newRoom);

        Customer newCustomer = new Customer();
        newCustomer.setName("Jane Doe");
        newCustomer.setEmail("jane.doe@example.com");
        newCustomer = customerRepository.save(newCustomer);

        Booking booking = new Booking(null, LocalDateTime.parse("2023-08-20T12:30:00"), LocalDateTime.parse("2023-08-21T12:30:00"), newRoom, newCustomer);
        bookingRepository.save(booking);

        List<Booking> bookings = bookingRepository.findByRoomId(newRoom.getId());
        assertEquals(1, bookings.size());
    }

    @Test
    public void testDeleteBooking() {
        bookingRepository.deleteAll();
        List<Booking> bookings = bookingRepository.findAll();
        assertEquals(0, bookings.size());
    }
}