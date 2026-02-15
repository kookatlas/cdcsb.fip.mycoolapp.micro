package in.koost.cdcsb.fip.mycoolapp.micro.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HeadOfTheFamily {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String HeadOfTheFamily;
    private String Gender;
    private String mobile;
    private String email;
    private String occupation;
    private String adhaar;
    private LocalDate dob;

    @Embedded
    private Address address;
    private String age;


}
