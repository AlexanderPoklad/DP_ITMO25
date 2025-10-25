package ru.itmo.jpa.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itmo.jpa.dto.AttendanceDto;
import ru.itmo.jpa.model.Attendance;
import ru.itmo.jpa.service.AttendanceService;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @Operation(summary = "все посещения")
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public List<AttendanceDto> getAll() {
        return attendanceService.getAll();
    }

    @Operation(summary = "добавить новое посещение")
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public ResponseEntity<AttendanceDto> create(@RequestBody Attendance attendance) {
        return ResponseEntity.ok(attendanceService.create(attendance));
    }

    @Operation(summary = "посещения по id клиента")
    @GetMapping("/client/{clientId}")
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public List<AttendanceDto> getByClientId(@PathVariable Long clientId) {
        return attendanceService.getByClientId(clientId);
    }
}
