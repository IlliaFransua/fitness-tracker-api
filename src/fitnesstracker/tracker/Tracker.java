package fitnesstracker.tracker;

import fitnesstracker.application.Application;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "trackers")
@Getter
@Setter
public class Tracker {

    @Id
    @GeneratedValue
    private Long id;

    @NotBlank
    private String username;

    @NotBlank
    private String activity;

    @NotNull
    @PositiveOrZero
    private Integer duration;

    @NotNull
    @PositiveOrZero
    private Integer calories;

    @ManyToOne
    @JoinColumn(name = "application_id", nullable = false)
    private Application application;
}
