package tn.esprit.autoloc.autolocapi.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.dto.EmployeDTO;

@Mapper(componentModel = "spring", uses = AgenceMapper.class)
public interface EmployeMapper {

    EmployeDTO toDto(Employe employe);

    Employe toEntity(EmployeDTO employeDTO);
}
