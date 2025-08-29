package th.camt.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import th.camt.domain.RoomDetail;
import th.camt.dto.RoomDetailDTO;

@Mapper(componentModel = "spring")
public interface RoomDetailMapper {

    RoomDetailDTO toDTO(RoomDetail roomDetail);

    RoomDetail toEntity(RoomDetailDTO roomDetailDTO);

    List<RoomDetailDTO> toDTOList(List<RoomDetail> roomDetails);

    List<RoomDetail> toEntityList(List<RoomDetailDTO> roomDetailDTOs);
}