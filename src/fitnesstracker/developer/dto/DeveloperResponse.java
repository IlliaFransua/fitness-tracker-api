package fitnesstracker.developer.dto;

import fitnesstracker.application.dto.ApplicationResponse;

import java.util.List;

public record DeveloperResponse(Long id, String email, List<ApplicationResponse> applications) {
}
