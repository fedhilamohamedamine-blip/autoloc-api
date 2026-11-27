package tn.esprit.autoloc.autolocapi;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
interface MapStructSmokeMapper {

    @Mapping(target = "name", source = "label")
    Target toTarget(Source source);

    record Source(String label) {
    }

    record Target(String name) {
    }
}
