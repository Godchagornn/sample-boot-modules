package th.camt.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import th.camt.domain.Booking;
import th.camt.dto.BookingDTO;

@Mapper(componentModel = "spring", uses = { CustomerMapper.class })
public interface BookingMapper {

    @Mapping(source = "room", target = "room")
    @Mapping(source = "customer", target = "customer")
    BookingDTO toDTO(Booking booking);

    @Mapping(source = "room", target = "room")
    @Mapping(source = "customer", target = "customer")
    Booking toEntity(BookingDTO bookingDTO);

    List<BookingDTO> toDTOList(List<Booking> bookings);

    List<Booking> toEntityList(List<BookingDTO> bookingDTOs);
}