package ru.itmo.jpa.dto;

import lombok.Data;
import ru.itmo.jpa.model.enums.SessionStatus;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class TrainingSessionDto {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime startDateTime;
    private int durationMinutes;
    private int capacity;
    private SessionStatus status;

    private InstructorDto instructor;
    private List<AttendanceDto> attendees;
}
