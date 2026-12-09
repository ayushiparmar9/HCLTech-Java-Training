



package com.hospital;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.function.*;

public class Main {

    // Doctor Records
    static List<Doctor> doctors = List.of(
        new Doctor(101, "Dr. Amit", "Cardiologist", 800),
        new Doctor(102, "Dr. Priya", "Dermatologist", 600),
        new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
        new Doctor(104, "Dr. Neha", "Dentist", 500),
        new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    // Patient Records
    static Map<Integer, Patient> patients = Map.of(
        201, new Patient(201, "Rahul", 25, "9876543210"),
        202, new Patient(202, "Priya", 30, "9876543211"),
        203, new Patient(203, "Aman", 22, "9876543212"),
        204, new Patient(204, "Sneha", 28, "9876543213")
    );

    static HospitalService hospitalService = new HospitalService();
    static ReportService reportService = new ReportService();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Consumer<Doctor> displayDoctor =
                d -> System.out.println(d);

        int choice;

        do {
            System.out.println("""
                    
                    =====================================
                       HOSPITAL APPOINTMENT MANAGEMENT
                    =====================================
                    1. Display All Doctors
                    2. Search Doctor By Specialization
                    3. Search Patient By ID
                    4. Book Appointment
                    5. Display All Appointments
                    6. Search Appointment By ID
                    7. Cancel Appointment
                    8. Display Today's Appointments
                    9. Generate Hospital Report
                    10. Generate Async Report
                    11. Exit
                    """);

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.println("\n--- ALL DOCTORS ---");
                    doctors.forEach(displayDoctor);
                }

                case 2 -> {
                    System.out.print("Enter Specialization: ");
                    String specialization = sc.nextLine().strip();

                    doctors.stream()
                            .filter(d -> d.specialization()
                                    .equalsIgnoreCase(specialization))
                            .forEach(displayDoctor);
                }

                case 3 -> {
                    System.out.print("Enter Patient ID: ");
                    int patientId = sc.nextInt();
                    sc.nextLine();

                    Optional.ofNullable(patients.get(patientId))
                            .ifPresentOrElse(
                                    System.out::println,
                                    () -> System.out.println("Patient Not Found")
                            );
                }

                case 4 -> {
                    System.out.print("Enter Patient ID: ");
                    int pId = sc.nextInt();

                    System.out.print("Enter Doctor ID: ");
                    int dId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Date (yyyy-mm-dd): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());

                    System.out.print("Enter Time (HH:mm): ");
                    LocalTime time = LocalTime.parse(sc.nextLine());

                    hospitalService.bookAppointment(
                            pId, dId, date, time, doctors, patients
                    );
                }

                case 5 ->
                    System.out.println("Appointment display will be added next.");

                case 6 ->
                    System.out.println("Appointment search will be added next.");

                case 7 ->
                    System.out.println("Appointment cancellation will be added next.");

                case 8 ->
                    System.out.println("Today's appointment display will be added next.");

                case 9 ->
                    reportService.generateReport(
                            hospitalService.getAppointments()
                    );

                case 10 ->
                    System.out.println("Async report will be connected next.");

                case 11 ->
                    System.out.println("Exiting Hospital Management System...");

                default ->
                    System.out.println("Invalid Choice! Please try again.");
            }

        } while (choice != 11);

        sc.close();
    }
}
