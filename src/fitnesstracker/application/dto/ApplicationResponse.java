package fitnesstracker.application.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.RequiredArgsConstructor;

public record ApplicationResponse(Long id, String name, String description,
                                  @JsonProperty("apikey") String apiKey, Category category) {

    @RequiredArgsConstructor
    public enum Category {
        BASIC("basic"), PREMIUM("premium");

        private final String name;

        @JsonValue
        public String getName() {
            return name;
        }
    }
}
