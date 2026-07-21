package fitnesstracker.application;

import fitnesstracker.application.dto.ApiKeyResponse;
import fitnesstracker.application.dto.ApplicationRequest;
import fitnesstracker.developer.Developer;
import fitnesstracker.security.UserAdapter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService service;

    @PostMapping("/api/applications/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiKeyResponse register(@RequestBody @Valid ApplicationRequest request, @AuthenticationPrincipal UserAdapter userAdapter) {
        Developer developer = userAdapter.getDeveloper();
        return service.register(request, developer);
    }
}
