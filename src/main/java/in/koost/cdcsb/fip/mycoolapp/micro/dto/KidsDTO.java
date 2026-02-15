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
public class KidsDTO {
    private Integer id;
    private String kidName;
    private String gender;
    private String age;
    private LocalDate dob;
    private String school;
}
