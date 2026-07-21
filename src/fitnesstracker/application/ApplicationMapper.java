package fitnesstracker.application;

import fitnesstracker.application.dto.ApiKeyResponse;
import fitnesstracker.application.dto.ApplicationRequest;
import fitnesstracker.application.dto.ApplicationResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ApplicationMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "apiKey", ignore = true)
    @Mapping(target = "developer", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "trackers", ignore = true)
    Application toEntity(ApplicationRequest request);

    ApiKeyResponse toApiKeyResponse(Application application);

    ApplicationResponse toResponse(Application application);
}
