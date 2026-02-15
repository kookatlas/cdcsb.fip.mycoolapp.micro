package in.koost.cdcsb.fip.mycoolapp.micro.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FamilyDTO {

    private Integer id;
    private HeadOfTheFamilyDTO headOfTheFamily;
    private SpouseDTO spouse;
    private List<KidsDTO> kids;
    private AddressDTO address;
    private LocalDateTime dateOfCreated;
    private LocalDateTime dateOfUpdated;
}