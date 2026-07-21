package fitnesstracker.tracker;

import fitnesstracker.application.Application;
import fitnesstracker.tracker.dto.TrackerRequest;
import fitnesstracker.tracker.dto.TrackerResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrackerService {

    private final TrackerRepository repository;

    private final TrackerMapper mapper;

    public void create(TrackerRequest request, Application application) {
        var tracker = mapper.toEntity(request);
        tracker.setApplication(application);
        repository.save(tracker);
    }

    public List<TrackerResponse> findAll() {
        Sort sort = Sort.by("id").descending();
        return repository.findAll(sort).stream().map(tracker -> {
            var response = mapper.toResponse(tracker);
            response.setApplication(tracker.getApplication().getName());
            return response;
        }).toList();
    }
}
