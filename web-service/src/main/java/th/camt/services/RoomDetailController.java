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

import th.camt.domain.RoomDetail;
import th.camt.domain.repository.RoomDetailRepository;
import th.camt.dto.RoomDetailDTO;
import th.camt.mapper.RoomDetailMapper;

@RestController
public class RoomDetailController {

    @Autowired
    RoomDetailRepository roomDetailRepository;

    @Autowired
    RoomDetailMapper roomDetailMapper;

    // Create new room detail
    @PostMapping("/roomsdetail")
    public ResponseEntity<String> createRoomDetail(@RequestBody RoomDetailDTO roomDetailDTO) {
        RoomDetail roomDetail = roomDetailMapper.toEntity(roomDetailDTO);
        roomDetailRepository.save(roomDetail);
        return new ResponseEntity<>("Room detail created successfully", HttpStatus.CREATED);
    }

    // Get all room details
    @GetMapping("/roomsdetail")
    public ResponseEntity<List<RoomDetailDTO>> getRoomDetails() {
        List<RoomDetail> roomDetails = roomDetailRepository.findAll();
        List<RoomDetailDTO> roomDetailDTOs = roomDetailMapper.toDTOList(roomDetails);
        return new ResponseEntity<>(roomDetailDTOs, HttpStatus.OK);
    }

    // Get room detail by id
    @GetMapping("/roomsdetail/{id}")
    public ResponseEntity<RoomDetailDTO> getRoomDetailById(@PathVariable Long id) {
        return roomDetailRepository.findById(id)
                .map(roomDetail -> new ResponseEntity<>(roomDetailMapper.toDTO(roomDetail), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Update room detail
    @PatchMapping("/roomsdetail/{id}")
    public ResponseEntity<String> updateRoomDetail(@PathVariable Long id, @RequestBody RoomDetailDTO roomDetailDTO) {
        Optional<RoomDetail> optionalRoomDetail = roomDetailRepository.findById(id);

        if (!optionalRoomDetail.isPresent()) {
            return new ResponseEntity<>("Room detail not found", HttpStatus.NOT_FOUND);
        }

        RoomDetail existingRoomDetail = optionalRoomDetail.get();

        if (roomDetailDTO.getRoomType() != null) {
            existingRoomDetail.setRoomType(roomDetailDTO.getRoomType());
        }
        if (roomDetailDTO.getAmenities() != null) {
            existingRoomDetail.setAmenities(roomDetailDTO.getAmenities());
        }

        roomDetailRepository.save(existingRoomDetail);
        return new ResponseEntity<>("Room detail updated successfully", HttpStatus.OK);
    }

    // Delete room detail by id
    @DeleteMapping("/roomsdetail/{id}")
    public ResponseEntity<String> deleteRoomDetail(@PathVariable Long id) {
        if (!roomDetailRepository.existsById(id)) {
            return new ResponseEntity<>("Room detail not found", HttpStatus.NOT_FOUND);
        }
        roomDetailRepository.deleteById(id);
        return new ResponseEntity<>("Room detail deleted successfully", HttpStatus.NO_CONTENT);
    }
}