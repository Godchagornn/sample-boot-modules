package th.camt.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import th.camt.domain.Booking;
import th.camt.domain.Customer;
import th.camt.domain.Room;
import th.camt.domain.repository.BookingRepository;
import th.camt.domain.repository.CustomerRepository;
import th.camt.domain.repository.RoomRepository;
import th.camt.dto.BookingDTO;
import th.camt.mapper.BookingMapper;

@RestController
public class BookingController {

    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    BookingMapper bookingMapper;

    @Autowired
    RoomRepository roomRepository;

    @Autowired
    CustomerRepository customerRepository;

    // Create Booking
    @PostMapping("/bookings")
    public ResponseEntity<String> createBooking(@RequestBody BookingDTO bookingDTO) {
        Booking booking = bookingMapper.toEntity(bookingDTO);
        bookingRepository.save(booking);
        return new ResponseEntity<>("Booking created successfully", HttpStatus.CREATED);
    }

    // Get All Bookings
    @GetMapping("/bookings")
    public ResponseEntity<List<BookingDTO>> getBookings() {
        List<Booking> bookings = bookingRepository.findAll();
        List<BookingDTO> bookingDTOs = bookingMapper.toDTOList(bookings);
        return new ResponseEntity<>(bookingDTOs, HttpStatus.OK);
    }

    // Get Booking by ID
    @GetMapping("/bookings/{id}")
    public ResponseEntity<BookingDTO> getBookingById(@PathVariable Long id) {
        return bookingRepository.findById(id)
                .map(booking -> new ResponseEntity<>(bookingMapper.toDTO(booking), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Update Booking (PATCH)
    @PatchMapping("/bookings/{id}")
    public ResponseEntity<String> updateBooking(@PathVariable Long id, @RequestBody BookingDTO bookingDTO) {
        Optional<Booking> optionalBooking = bookingRepository.findById(id);

        if (!optionalBooking.isPresent()) {
            return new ResponseEntity<>("Booking not found", HttpStatus.NOT_FOUND);
        }

        Booking existingBooking = optionalBooking.get();

        if (bookingDTO.getCheckInDate() != null) {
            existingBooking.setCheckInDate(bookingDTO.getCheckInDate());
        }
        if (bookingDTO.getCheckOutDate() != null) {
            existingBooking.setCheckOutDate(bookingDTO.getCheckOutDate());
        }

        if (bookingDTO.getRoom() != null) {
            Optional<Room> optionalRoom = roomRepository.findById(bookingDTO.getRoom().getId());
            if (optionalRoom.isPresent()) {
                existingBooking.setRoom(optionalRoom.get());
            }
        }
        
        if (bookingDTO.getCustomer() != null) {
            Optional<Customer> optionalCustomer = customerRepository.findById(bookingDTO.getCustomer().getId());
            if (optionalCustomer.isPresent()) {
                existingBooking.setCustomer(optionalCustomer.get());
            }
        }

        bookingRepository.save(existingBooking);
        return new ResponseEntity<>("Booking updated successfully", HttpStatus.OK);
    }

    // Delete Booking by ID
    @DeleteMapping("/bookings/{id}")
    public ResponseEntity<String> deleteBooking(@PathVariable Long id) {
        if (!bookingRepository.existsById(id)) {
            return new ResponseEntity<>("Booking not found", HttpStatus.NOT_FOUND);
        }
        bookingRepository.deleteById(id);
        return new ResponseEntity<>("Booking deleted successfully", HttpStatus.NO_CONTENT);
    }
}