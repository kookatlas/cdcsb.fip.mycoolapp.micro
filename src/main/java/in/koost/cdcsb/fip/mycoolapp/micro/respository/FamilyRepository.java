package in.koost.cdcsb.fip.mycoolapp.micro.respository;

import in.koost.cdcsb.fip.mycoolapp.micro.models.Family;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FamilyRepository extends JpaRepository<Family, Integer> {
}

