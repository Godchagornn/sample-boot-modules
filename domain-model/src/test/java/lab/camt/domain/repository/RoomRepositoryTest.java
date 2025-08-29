package lab.camt.domain.repository;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import th.camt.domain.Room;
import th.camt.domain.RoomDetail;
import th.camt.domain.repository.RoomRepository;
import th.camt.domain.repository.RoomDetailRepository;

@DataJpaTest
public class RoomRepositoryTest {

    @Autowired
    RoomRepository roomRepository;

    @Autowired
    RoomDetailRepository roomDetailRepository;

    @BeforeEach
    public void setUp() {
        RoomDetail standard = roomDetailRepository.save(new RoomDetail(null, "Standard", "Wi-Fi, TV"));
        RoomDetail deluxe = roomDetailRepository.save(new RoomDetail(null, "Deluxe", "Wi-Fi, TV, Air Conditioning"));
        roomRepository.save(new Room(null, "101", standard));
        roomRepository.save(new Room(null, "102", deluxe));
    }

    @Test
    public void testFindByRoomNumber() {
        List<Room> rooms = roomRepository.findByRoomNumber("101");
        assertEquals(1, rooms.size());
        assertEquals("Standard", rooms.get(0).getRoomDetail().getRoomType());
    }

    @Test
    public void testCreateRoom() {
        RoomDetail suite = roomDetailRepository.save(new RoomDetail(null, "Suite", "Wi-Fi, TV, Jacuzzi"));
        Room room = new Room(null, "103", suite);
        roomRepository.save(room);

        List<Room> rooms = roomRepository.findByRoomNumber("103");
        assertEquals(1, rooms.size());
        assertEquals("Suite", rooms.get(0).getRoomDetail().getRoomType());
    }

    @Test
    public void testDeleteRoom() {
        roomRepository.deleteAll();
        List<Room> rooms = roomRepository.findAll();
        assertEquals(0, rooms.size());
    }
}