package fitnesstracker.application.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

public record ApplicationRequest(@NotBlank String name, @NotNull String description, @NotNull Category category) {

    @Getter
    @RequiredArgsConstructor
    public enum Category {
        BASIC("basic"), PREMIUM("premium");

        private final String name;

        @JsonCreator
        public static Category decode(String category) {
            return Arrays.stream(Category.values())
                    .filter(value -> value.name().equalsIgnoreCase(category))
                    .findFirst()
                    .orElse(null);
        }
    }
}
