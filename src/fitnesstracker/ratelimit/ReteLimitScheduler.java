package fitnesstracker.ratelimit;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ReteLimitScheduler {

    private final RateLimiter rateLimiter;

    @Scheduled(fixedRate = 1000)
    public void refill() {
        rateLimiter.refill();
    }
}
