package fitnesstracker.developer;

import fitnesstracker.application.dto.ApplicationResponse;
import fitnesstracker.developer.dto.DeveloperResponse;
import fitnesstracker.developer.dto.RegisterRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface DeveloperMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "applications", ignore = true)
    @Mapping(target = "password", ignore = true)
    Developer toEntity(RegisterRequest request);

    DeveloperResponse toResponse(Developer developer, List<ApplicationResponse> applications);
}
