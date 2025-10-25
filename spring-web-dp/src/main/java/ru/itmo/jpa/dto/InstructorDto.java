package ru.itmo.jpa.dto;

import lombok.Data;
import ru.itmo.jpa.model.enums.Role;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class InstructorDto {
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String phone;
    private String email;
    private Role role;
    private LocalDate hireDate;
    private BigDecimal salary;

    private List<String> qualifications;
    private List<TrainingSessionDto> sessions;
}
