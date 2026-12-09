
package com.hospital;
import java.util.*;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

public class ReportService {

    public void generateReport(List<Appointment> appointments) {

        if (appointments.isEmpty()) {
            System.out.println("No appointments available for the report.");
            return;
        }

        // 1. Count total appointments
        long totalAppointments = appointments.size();

        // 2. Count booked appointments
        long bookedCount = appointments.stream()
                .filter(a -> a.status().equals("BOOKED"))
                .count();

        // 3. Count cancelled appointments
        long cancelledCount = appointments.stream()
                .filter(a -> a.status().equals("CANCELLED"))
                .count();

        // 4. Calculate revenue from booked appointments
        double totalRevenue = appointments.stream()
                .filter(a -> a.status().equals("BOOKED"))
                .mapToDouble(Appointment::fee)
                .sum();

        // 5. Group appointments by doctor
        Map<String, Long> doctorWiseCount = appointments.stream()
                .collect(Collectors.groupingBy(
                        Appointment::doctorName,
                        Collectors.counting()
                ));

        // 6. Find doctor with the highest number of appointments
        Optional<Map.Entry<String, Long>> topDoctor =
                doctorWiseCount.entrySet().stream()
                        .max(Map.Entry.comparingByValue());

        // Display report
        System.out.println("""
                
                =====================================
                       HOSPITAL ANALYTICS REPORT
                =====================================
                """);

        System.out.println("Total Appointments: " + totalAppointments);
        System.out.println("Booked Appointments: " + bookedCount);
        System.out.println("Cancelled Appointments: " + cancelledCount);
        System.out.println("Total Revenue: Rs." + totalRevenue);

        System.out.println("\nDoctor Wise Appointments:");

        doctorWiseCount.forEach((doctor, count) ->
                System.out.println(doctor + " : " + count));

        topDoctor.ifPresent(entry ->
                System.out.println("\nDoctor with Highest Appointments: "
                        + entry.getKey() + " (" + entry.getValue() + ")"));
    }



    // Asynchronous report using Callable, Future and ExecutorService
    public void generateAsyncReport(List<Appointment> appointments) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Task 1: Calculate appointment statistics
        Callable<String> statisticsTask = () -> {
            long total = appointments.size();

            long booked = appointments.stream()
                    .filter(a -> a.status().equals("BOOKED"))
                    .count();

            long cancelled = appointments.stream()
                    .filter(a -> a.status().equals("CANCELLED"))
                    .count();

            return "Total Appointments: " + total
                    + "\nBooked Appointments: " + booked
                    + "\nCancelled Appointments: " + cancelled;
        };

        // Task 2: Calculate total revenue
        Callable<Double> revenueTask = () -> appointments.stream()
                .filter(a -> a.status().equals("BOOKED"))
                .mapToDouble(Appointment::fee)
                .sum();

        try {
            Future<String> statisticsFuture =
                    executor.submit(statisticsTask);

            Future<Double> revenueFuture =
                    executor.submit(revenueTask);

            // Get results from both asynchronous tasks
            String statistics = statisticsFuture.get();
            Double revenue = revenueFuture.get();

            System.out.println("""
                    
                    =====================================
                       ASYNCHRONOUS HOSPITAL REPORT
                    =====================================
                    """);

            System.out.println(statistics);
            System.out.println("Total Revenue: Rs." + revenue);

            System.out.println("\nAsync Report Generated Successfully!");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Report generation was interrupted.");

        } catch (ExecutionException e) {
            System.out.println("Error generating report: " + e.getMessage());

        } finally {
            executor.shutdown();
        }
    }

}

