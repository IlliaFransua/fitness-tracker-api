package fitnesstracker.application;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findAllByDeveloperId(Long id, Sort sort);

    boolean existsByApiKey(String apiKey);

    boolean existsByName(String name);

    Optional<Application> findByApiKey(String apiKey);
}
