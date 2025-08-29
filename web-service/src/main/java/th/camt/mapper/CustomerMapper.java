package th.camt.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import th.camt.domain.Customer;
import th.camt.dto.CustomerDTO;
import th.camt.domain.Booking;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "bookingIds", source = "bookings", qualifiedByName = "mapBookingsToIds")
    CustomerDTO toDTO(Customer customer);

    @Named("mapBookingsToIds")
    default List<Long> mapBookingsToIds(List<Booking> bookings) {
        if (bookings == null) return null;
        return bookings.stream().map(Booking::getId).collect(Collectors.toList());
    }

    Customer toEntity(CustomerDTO customerDTO);

    List<CustomerDTO> toDTOList(List<Customer> customers);

    List<Customer> toEntityList(List<CustomerDTO> customerDTOs);
}