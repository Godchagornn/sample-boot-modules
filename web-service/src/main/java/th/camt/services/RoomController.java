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

import th.camt.domain.Room;
import th.camt.domain.RoomDetail;
import th.camt.domain.repository.RoomDetailRepository;
import th.camt.domain.repository.RoomRepository;
import th.camt.dto.RoomDTO;
import th.camt.mapper.RoomMapper;

@RestController
public class RoomController {

    @Autowired
    RoomRepository roomRepository;

    @Autowired
    RoomMapper roomMapper;

    @Autowired
    RoomDetailRepository roomDetailRepository;

    // Create new room
    @PostMapping("/rooms")
    public ResponseEntity<String> createRoom(@RequestBody RoomDTO roomDTO) {
        Room room = roomMapper.toEntity(roomDTO);
        roomRepository.save(room);
        return new ResponseEntity<>("Room created successfully", HttpStatus.CREATED);
    }

    // Get all rooms
    @GetMapping("/rooms")
    public ResponseEntity<List<RoomDTO>> getRooms() {
        List<Room> rooms = roomRepository.findAll();
        List<RoomDTO> roomDTOs = roomMapper.toDTOList(rooms);
        return new ResponseEntity<>(roomDTOs, HttpStatus.OK);
    }

    // Get room by id
    @GetMapping("/rooms/{id}")
    public ResponseEntity<RoomDTO> getRoomById(@PathVariable Long id) {
        return roomRepository.findById(id)
                .map(room -> new ResponseEntity<>(roomMapper.toDTO(room), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Update room
    @PatchMapping("/rooms/{id}")
    public ResponseEntity<String> updateRoom(@PathVariable Long id, @RequestBody RoomDTO roomDTO) {
        Optional<Room> optionalRoom = roomRepository.findById(id);

        if (!optionalRoom.isPresent()) {
            return new ResponseEntity<>("Room not found", HttpStatus.NOT_FOUND);
        }

        Room existingRoom = optionalRoom.get();

        if (roomDTO.getRoomNumber() != null) {
            existingRoom.setRoomNumber(roomDTO.getRoomNumber());
        }

        if (roomDTO.getRoomDetail() != null) {
            Optional<RoomDetail> optionalRoomDetail = roomDetailRepository.findById(roomDTO.getRoomDetail().getId());
            if (optionalRoomDetail.isPresent()) {
                existingRoom.setRoomDetail(optionalRoomDetail.get());
            }
        }

        roomRepository.save(existingRoom);
        return new ResponseEntity<>("Room updated successfully", HttpStatus.OK);
    }

    // Delete room by id
    @DeleteMapping("/rooms/{id}")
    public ResponseEntity<String> deleteRoom(@PathVariable Long id) {
        if (!roomRepository.existsById(id)) {
            return new ResponseEntity<>("Room not found", HttpStatus.NOT_FOUND);
        }
        roomRepository.deleteById(id);
        return new ResponseEntity<>("Room deleted successfully", HttpStatus.NO_CONTENT);
    }
}