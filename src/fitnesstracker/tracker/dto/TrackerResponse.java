package fitnesstracker.tracker.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TrackerResponse {

    private Long id;
    private String username;
    private String activity;
    private Integer duration;
    private Integer calories;
    private String application;
}
