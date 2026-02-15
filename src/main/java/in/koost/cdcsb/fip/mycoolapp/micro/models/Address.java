package in.koost.cdcsb.fip.mycoolapp.micro.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address {

    private String street;

    private String city;

    private String state;

    private String country;

    private Integer pincode;

}
