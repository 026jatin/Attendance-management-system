package com.example.attendance.management.service;



import com.example.attendance.management.entity.Attendance;
import com.example.attendance.management.entity.AttendanceType;
import com.example.attendance.management.exception.AttendanceNotFoundException;
import com.example.attendance.management.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public Attendance markAttendance(Long employeeId) {

        if (employeeId == null) {
            throw new IllegalArgumentException("Employee ID must not be null");
        }
        Attendance last = attendanceRepository.findTopByEmployeeIdOrderByTimestampDesc(employeeId);
        AttendanceType nextType = (last == null || last.getType() == AttendanceType.PUNCH_OUT)
                ? AttendanceType.PUNCH_IN
                : AttendanceType.PUNCH_OUT;

        Attendance attendance = Attendance.builder()
                .employeeId(employeeId)
                .type(nextType)
                .timestamp(LocalDateTime.now())
                .build();

        return attendanceRepository.save(attendance);
    }

    public Map<String, Object> getAttendanceSummary(Long employeeId, LocalDateTime from, LocalDateTime to) {
        List<Attendance> records = attendanceRepository.findByEmployeeIdAndTimestampBetween(employeeId, from, to);
        if (records.isEmpty()) {
            throw new AttendanceNotFoundException(employeeId);
        }
        records.sort(Comparator.comparing(Attendance::getTimestamp));

        Map<LocalDate, List<Attendance>> groupedByDay = new HashMap<>();
        for (Attendance record : records) {
            groupedByDay.computeIfAbsent(record.getTimestamp().toLocalDate(), k -> new ArrayList<>()).add(record);
        }

        Map<String, Object> result = new LinkedHashMap<>();
        List<Map<String, Object>> days = new ArrayList<>();
        Duration totalDuration = Duration.ZERO;

        for (var entry : groupedByDay.entrySet()) {
            LocalDate day = entry.getKey();
            List<Attendance> dayRecords = entry.getValue();
            dayRecords.sort(Comparator.comparing(Attendance::getTimestamp));

            Duration dayDuration = Duration.ZERO;

            for (int i = 0; i < dayRecords.size(); i++) {
                if (dayRecords.get(i).getType() == AttendanceType.PUNCH_IN) {
                    LocalDateTime in = dayRecords.get(i).getTimestamp();

                    LocalDateTime out;
                    if (i + 1 < dayRecords.size() && dayRecords.get(i + 1).getType() == AttendanceType.PUNCH_OUT) {
                        out = dayRecords.get(i + 1).getTimestamp();
                        i++; // skip the paired OUT
                    } else {
                        // Incomplete session → assume "to" time as punch out
                        out = to.isAfter(in) ? to : in;
                    }

                    dayDuration = dayDuration.plus(Duration.between(in, out));
                }
            }

            totalDuration = totalDuration.plus(dayDuration);

            Map<String, Object> daySummary = new HashMap<>();
            daySummary.put("date", day);
            daySummary.put("records", dayRecords);
            daySummary.put("workHours", dayDuration.toHours() + "h " + (dayDuration.toMinutes() % 60) + "m");

            days.add(daySummary);
        }

        result.put("employeeId", employeeId);
        result.put("days", days);
        result.put("totalWorkHours", totalDuration.toHours() + "h " + (totalDuration.toMinutes() % 60) + "m");
        return result;
    }

}

