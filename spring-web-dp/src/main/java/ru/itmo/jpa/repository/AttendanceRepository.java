package ru.itmo.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<ru.itmo.jpa.model.Attendance, Long> {
    List<ru.itmo.jpa.model.Attendance> findByClient_Id(Long clientId);
    List<ru.itmo.jpa.model.Attendance> findBySession_Id(Long sessionId);
}
