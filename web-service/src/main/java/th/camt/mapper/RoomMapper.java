package th.camt.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import th.camt.domain.Room;
import th.camt.dto.RoomDTO;

@Mapper(componentModel = "spring")
public interface RoomMapper {

    @Mapping(source = "roomDetail.id", target = "roomDetail.id")
    RoomDTO toDTO(Room room);

    @Mapping(source = "roomDetail.id", target = "roomDetail.id")
    Room toEntity(RoomDTO roomDTO);

    List<RoomDTO> toDTOList(List<Room> rooms);

    List<Room> toEntityList(List<RoomDTO> roomDTOs);
}
