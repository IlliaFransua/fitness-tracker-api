package fitnesstracker.tracker;

import fitnesstracker.application.Application;
import fitnesstracker.tracker.dto.TrackerRequest;
import fitnesstracker.tracker.dto.TrackerResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TrackerController {

    private final TrackerService service;

    @PostMapping("/api/tracker")
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@RequestBody @Valid TrackerRequest request, @AuthenticationPrincipal Application application) {
        service.create(request, application);
    }

    @GetMapping("/api/tracker")
    public List<TrackerResponse> findAll() {
        return service.findAll();
    }
}
