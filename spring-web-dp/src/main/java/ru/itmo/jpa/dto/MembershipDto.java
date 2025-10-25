package ru.itmo.jpa.dto;

import lombok.Data;
import ru.itmo.jpa.model.enums.MembershipType;
import ru.itmo.jpa.model.enums.MembershipStatus;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class MembershipDto {
    private Long id;
    private MembershipType type;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer remainingVisits;
    private BigDecimal price;
    private MembershipStatus status;

    private ClientDto client;
}
