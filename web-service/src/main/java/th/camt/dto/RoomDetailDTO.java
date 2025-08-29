package th.camt.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomDetailDTO {
    private Long id;
    private String roomType;
    private String amenities;
}
