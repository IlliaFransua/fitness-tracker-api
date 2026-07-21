package fitnesstracker.ratelimit;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class RateLimiter {

    private final Map<String, AtomicInteger> buckets = new ConcurrentHashMap<>();

    private final int MAX_ATTEMPTS = 1;

    public boolean tryConsume(String apiKey) {
        AtomicInteger attempts = buckets.computeIfAbsent(apiKey, k -> new AtomicInteger(MAX_ATTEMPTS));
        int prev = attempts.getAndUpdate(v -> v > 0 ? v - 1 : v);
        return prev > 0;
    }

    public void refill() {
        buckets.values().forEach(apiKey -> {
            if (apiKey.get() < MAX_ATTEMPTS) {
                apiKey.incrementAndGet();
            }
        });
    }
}
