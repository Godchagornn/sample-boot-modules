package th.camt.domain.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import th.camt.domain.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByRoomNumber(String roomNumber);
    List<Room> findByRoomDetail_RoomType(String roomType);
    
    @Query("SELECT r FROM Room r WHERE r.id NOT IN " +
           "(SELECT b.room.id FROM Booking b WHERE " +
           "b.checkInDate < :endDate AND b.checkOutDate > :startDate)")
    List<Room> findAvailableRooms(@Param("startDate") LocalDateTime startDate,
                                  @Param("endDate") LocalDateTime endDate);
}
