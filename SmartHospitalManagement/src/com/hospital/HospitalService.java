
package com.hospital;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class HospitalService {

    private List<Appointment> appointments = new ArrayList<>();
    private int nextAppointmentId = 5001;

    public void bookAppointment(
            int patientId,
            int doctorId,
            LocalDate date,
            LocalTime time,
            List<Doctor> doctors,
            Map<Integer, Patient> patients) {

        // Step 1: Find patient using Optional
        Optional<Patient> patientOpt =
                Optional.ofNullable(patients.get(patientId));

        if (patientOpt.isEmpty()) {
            System.out.println("Invalid Patient ID!");
            return;
        }

        // Step 2: Find doctor using Optional
        Optional<Doctor> doctorOpt = doctors.stream()
                .filter(d -> d.id() == doctorId)
                .findFirst();

        if (doctorOpt.isEmpty()) {
            System.out.println("Invalid Doctor ID!");
            return;
        }

        Patient patient = patientOpt.get();
        Doctor doctor = doctorOpt.get();

        // Step 3: Check duplicate booking
        boolean duplicate = appointments.stream()
                .anyMatch(a ->
                        a.doctorName().equals(doctor.name())
                        && a.date().equals(date)
                        && a.time().equals(time)
                        && a.status().equals("BOOKED"));

        if (duplicate) {
            System.out.println("This doctor already has an appointment at this date and time!");
            return;
        }

        // Step 4: Create appointment
        Appointment appointment = new Appointment(
                nextAppointmentId++,
                patient.name(),
                doctor.name(),
                date,
                time,
                doctor.fee(),
                "BOOKED"
        );

        // Step 5: Store appointment
        appointments.add(appointment);

        System.out.println("\nAppointment booked successfully!");
        System.out.println("Appointment ID: " + appointment.appointmentId());
        System.out.println("Patient Name: " + appointment.patientName());
        System.out.println("Doctor Name: " + appointment.doctorName());
        System.out.println("Date: " + appointment.date());
        System.out.println("Time: " + appointment.time());
        System.out.println("Fee: Rs." + appointment.fee());
        System.out.println("Status: " + appointment.status());
    }
    public List<Appointment> getAppointments() {
    return List.copyOf(appointments);
}
}
