package fitnesstracker.developer;

import fitnesstracker.application.ApplicationMapper;
import fitnesstracker.developer.dto.DeveloperResponse;
import fitnesstracker.developer.dto.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class DeveloperService {

    private final DeveloperRepository repository;

    private final DeveloperMapper mapper;

    private final PasswordEncoder passwordEncoder;

    private final ApplicationMapper applicationMapper;

    @Transactional
    public Developer register(RegisterRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        Developer developer = mapper.toEntity(request);
        developer.setPassword(passwordEncoder.encode(request.password()));
        repository.save(developer);
        return developer;
    }

    @Transactional(readOnly = true)
    public DeveloperResponse getById(Long id) {
        Developer dev = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        var apps = dev.getApplications().stream().map(applicationMapper::toResponse).toList();
        return mapper.toResponse(dev, apps);
    }
}
