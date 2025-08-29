package th.camt.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingDTO {
    private Long id;
    private LocalDateTime checkInDate;
    private LocalDateTime checkOutDate;
    private RoomDTO room;
    private CustomerDTO customer;
}