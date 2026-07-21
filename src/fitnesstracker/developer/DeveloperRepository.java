package fitnesstracker.developer;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DeveloperRepository extends JpaRepository<Developer, Long> {

    boolean existsByEmail(String email);

    Optional<Developer> findByEmail(String email);
}
