package fitnesstracker.security;

import fitnesstracker.application.Application;
import fitnesstracker.application.ApplicationRepository;
import fitnesstracker.ratelimit.RateLimiter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ApiTokenAuthenticationFilter extends OncePerRequestFilter {

    private final ApplicationRepository applicationRepository;

    private final RateLimiter rateLimiter;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String apiKey = request.getHeader("X-API-Key");

        if (apiKey == null || apiKey.isBlank()) {
            response.sendError(HttpStatus.UNAUTHORIZED.value());
            return;
        }

        Application app = applicationRepository.findByApiKey(apiKey).orElse(null);
        if (app == null) {
            response.sendError(HttpStatus.UNAUTHORIZED.value());
            return;
        }

        if (app.getCategory().equals(Application.Category.BASIC) && !rateLimiter.tryConsume(app.getApiKey())) {
            response.sendError(HttpStatus.TOO_MANY_REQUESTS.value());
            return;
        }

        var auth = new UsernamePasswordAuthenticationToken(app, null, List.of());
        SecurityContextHolder.getContext().setAuthentication(auth);
        filterChain.doFilter(request, response);
    }
}
