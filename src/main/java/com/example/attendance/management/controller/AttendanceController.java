package com.example.attendance.management.controller;


import com.example.attendance.management.service.AttendanceService;
import com.example.attendance.management.entity.Attendance;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping("/mark")
    public ResponseEntity<Attendance> markAttendance(@RequestParam Long employeeId) {
        Attendance attendance = attendanceService.markAttendance(employeeId);
        return ResponseEntity.status(HttpStatus.CREATED).body(attendance);
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getAttendanceSummary(
            @RequestParam Long employeeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {

        Map<String, Object> summary = attendanceService.getAttendanceSummary(employeeId, from, to);
        return ResponseEntity.ok(summary);
    }
}

