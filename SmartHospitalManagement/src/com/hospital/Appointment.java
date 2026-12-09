

package com.hospital;
import java.time.LocalDate;
import java.time.LocalTime;

public record Appointment(
    int appointmentId,
    String patientName,
    String doctorName,
    LocalDate date,
    LocalTime time,
    double fee,
    String status
) {}
