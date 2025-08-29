package th.camt.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import th.camt.domain.RoomDetail;

public interface RoomDetailRepository extends JpaRepository<RoomDetail, Long> {
    List<RoomDetail> findByRoomType(String roomType);
    List<RoomDetail> findByAmenitiesContaining(String amenity);

}
