package fitnesstracker.developer;

import fitnesstracker.developer.dto.DeveloperResponse;
import fitnesstracker.developer.dto.RegisterRequest;
import fitnesstracker.security.UserAdapter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequiredArgsConstructor
public class DeveloperController {

    private final DeveloperService service;

    @PostMapping("/api/developers/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<?> register(@RequestBody @Valid RegisterRequest request) {
        Developer developer = service.register(request);
        String location = "/api/developers/" + developer.getId();
        return ResponseEntity.status(HttpStatus.CREATED).header("Location", location).build();
    }

    @GetMapping("/api/developers/{id}")
    public DeveloperResponse getBy(@PathVariable Long id, @AuthenticationPrincipal UserAdapter userAdapter) {
        var developer = userAdapter.getDeveloper();
        if (!developer.getId().equals(id)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        return service.getById(id);
    }
}
