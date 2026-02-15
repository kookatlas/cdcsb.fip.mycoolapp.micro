package in.koost.cdcsb.fip.mycoolapp.micro.models;

import jakarta.persistence.*;
import jdk.jfr.Timestamp;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Family {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "head_id")
    private HeadOfTheFamily headOfTheFamily;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "spouse_id")
    private Spouse spouse;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "family_id")
    private List<Kids> kids;

    @Embedded
    private Address address;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate dateOfCreated;

    @UpdateTimestamp
    private LocalDate dateOfUpdated;
}
