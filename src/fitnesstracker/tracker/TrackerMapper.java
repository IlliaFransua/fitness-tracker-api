package fitnesstracker.tracker;

import fitnesstracker.tracker.dto.TrackerRequest;
import fitnesstracker.tracker.dto.TrackerResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TrackerMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "application", ignore = true)
    Tracker toEntity(TrackerRequest request);

    @Mapping(target = "application", ignore = true)
    TrackerResponse toResponse(Tracker tracker);
}
