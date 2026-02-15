package in.koost.cdcsb.fip.mycoolapp.micro.utils;

import in.koost.cdcsb.fip.mycoolapp.micro.dto.FamilyDTO;
import in.koost.cdcsb.fip.mycoolapp.micro.models.Family;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FamilyMapper {
    FamilyDTO toDto(Family family);
    Family toEntity(FamilyDTO familyDto);
}
