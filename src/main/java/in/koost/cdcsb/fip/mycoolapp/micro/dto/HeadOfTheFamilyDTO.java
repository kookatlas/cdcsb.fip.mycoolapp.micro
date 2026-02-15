package in.koost.cdcsb.fip.mycoolapp.micro.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HeadOfTheFamilyDTO {
    private Integer id;
    private String name;
    private String gender;
    private String mobile;
    private String email;
    private AddressDTO address;
    private LocalDate dob;
    private String age;
    private String occupation;
}
