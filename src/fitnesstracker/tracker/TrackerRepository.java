package fitnesstracker.tracker;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrackerRepository extends JpaRepository<Tracker, Long> {

    List<Tracker> findAllByApplicationId(Long id, Sort sort);
}
