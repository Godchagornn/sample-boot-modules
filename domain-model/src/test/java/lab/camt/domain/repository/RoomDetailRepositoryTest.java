package lab.camt.domain.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import th.camt.domain.RoomDetail;
import th.camt.domain.repository.RoomDetailRepository;

@DataJpaTest
public class RoomDetailRepositoryTest {

    @Autowired
    RoomDetailRepository roomDetailRepository;

    @BeforeEach
    public void setUp() {
        roomDetailRepository.save(new RoomDetail(null, "Standard", "Wi-Fi, TV"));
        roomDetailRepository.save(new RoomDetail(null, "Deluxe", "Wi-Fi, TV, Air Conditioning"));
    }

    @Test
    public void testFindByRoomType() {
        List<RoomDetail> roomDetails = roomDetailRepository.findByRoomType("Standard");
        assertEquals(1, roomDetails.size());
        assertEquals("Wi-Fi, TV", roomDetails.get(0).getAmenities());
    }

    @Test
    public void testCreateRoomDetail() {
        RoomDetail roomDetail = new RoomDetail(null, "Suite", "Wi-Fi, TV, Jacuzzi");
        roomDetailRepository.save(roomDetail);

        List<RoomDetail> roomDetails = roomDetailRepository.findByRoomType("Suite");
        assertEquals(1, roomDetails.size());
        assertEquals("Wi-Fi, TV, Jacuzzi", roomDetails.get(0).getAmenities());
    }

    @Test
    public void testDeleteRoomDetail() {
        roomDetailRepository.deleteAll();
        List<RoomDetail> roomDetails = roomDetailRepository.findAll();
        assertEquals(0, roomDetails.size());
    }
}
