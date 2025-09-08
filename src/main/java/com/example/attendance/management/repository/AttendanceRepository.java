package com.example.attendance.management.repository;


import com.example.attendance.management.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByEmployeeIdAndTimestampBetween(Long employeeId, LocalDateTime from, LocalDateTime to);

    Attendance findTopByEmployeeIdOrderByTimestampDesc(Long employeeId);
}

