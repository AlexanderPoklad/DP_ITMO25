package ru.itmo.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.itmo.jpa.model.Attendance;

import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByClient_Id(Long clientId);
    List<Attendance> findBySession_Id(Long sessionId);

    List<Attendance> findByClientId(Long clientId);
}
