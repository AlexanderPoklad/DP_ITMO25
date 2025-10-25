package ru.itmo.jpa.dto;

import lombok.Data;
import ru.itmo.jpa.model.enums.AttendanceStatus;
import java.time.LocalDateTime;

@Data
public class AttendanceDto {
    private Long id;
    private AttendanceStatus status;
    private LocalDateTime registeredAt;
    private LocalDateTime checkedAt;

    private ClientDto client;
    private TrainingSessionDto session;
}
