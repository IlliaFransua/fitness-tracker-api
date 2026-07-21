package fitnesstracker.application;

import fitnesstracker.application.dto.ApiKeyResponse;
import fitnesstracker.application.dto.ApplicationRequest;
import fitnesstracker.application.service.ApiKeyGenerator;
import fitnesstracker.developer.Developer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository repository;

    private final ApiKeyGenerator apiKeyGenerator;

    private final ApplicationMapper mapper;

    @Transactional
    public ApiKeyResponse register(ApplicationRequest request, Developer developer) {
        if (repository.existsByName(request.name())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        String apiKey = generateApiKey();
        Application application = mapper.toEntity(request);
        application.setApiKey(apiKey);
        application.setDeveloper(developer);
        application.setCreatedAt(Instant.now());
        repository.save(application);
        return mapper.toApiKeyResponse(application);
    }

    private String generateApiKey() {
        for (int i = 0; i < 100; i++) {
            String apiKey = apiKeyGenerator.generate(20);
            if (!repository.existsByApiKey(apiKey)) {
                return apiKey;
            }
        }
        throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
