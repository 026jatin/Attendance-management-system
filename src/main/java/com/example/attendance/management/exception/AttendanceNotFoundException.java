package com.example.attendance.management.exception;

public class AttendanceNotFoundException extends RuntimeException {
    public AttendanceNotFoundException(Long employeeId) {
        super("No attendance records found for employee ID " + employeeId);
    }
}

