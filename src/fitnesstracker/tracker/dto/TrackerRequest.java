package fitnesstracker.tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record TrackerRequest(@NotBlank String username, @NotBlank String activity,
                             @NotNull @PositiveOrZero Integer duration,
                             @NotNull @PositiveOrZero Integer calories) {
}
