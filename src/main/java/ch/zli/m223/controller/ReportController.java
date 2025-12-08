package ch.zli.m223.controller;

import ch.zli.m223.model.Entry;
import ch.zli.m223.service.EntryService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/reports")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReportController {

    @Inject
    EntryService entryService;

    /**
     * Arbeitszeitbericht für einen bestimmten Mitarbeiter.
     * GET /reports/employee/{employeeId}
     * Query-Parameter: startDate, endDate (optional)
     */
    @GET
    @Path("/employee/{employeeId}")
    public Response getEmployeeReport(
            @PathParam("employeeId") Long employeeId,
            @QueryParam("startDate") String startDate,
            @QueryParam("endDate") String endDate) {
        
        List<Entry> allEntries = entryService.findAll();
        
        // Filtere nach Mitarbeiter
        List<Entry> employeeEntries = allEntries.stream()
                .filter(e -> e.getEmployee() != null && e.getEmployee().getId().equals(employeeId))
                .toList();
        
        // Berechne Gesamtarbeitszeit
        long totalMinutes = calculateTotalMinutes(employeeEntries);
        
        Map<String, Object> report = new HashMap<>();
        report.put("employeeId", employeeId);
        report.put("totalEntries", employeeEntries.size());
        report.put("totalHours", totalMinutes / 60.0);
        report.put("startDate", startDate != null ? startDate : "Alle");
        report.put("endDate", endDate != null ? endDate : "Alle");
        report.put("entries", employeeEntries);
        
        return Response.ok(report).build();
    }

    /**
     * Arbeitszeitbericht für ein bestimmtes Projekt.
     * GET /reports/project/{projectId}
     * Query-Parameter: startDate, endDate (optional)
     */
    @GET
    @Path("/project/{projectId}")
    public Response getProjectReport(
            @PathParam("projectId") Long projectId,
            @QueryParam("startDate") String startDate,
            @QueryParam("endDate") String endDate) {
        
        List<Entry> allEntries = entryService.findAll();
        
        // Filtere nach Projekt
        List<Entry> projectEntries = allEntries.stream()
                .filter(e -> e.getProject() != null && e.getProject().getId().equals(projectId))
                .toList();
        
        // Berechne Gesamtarbeitszeit
        long totalMinutes = calculateTotalMinutes(projectEntries);
        
        Map<String, Object> report = new HashMap<>();
        report.put("projectId", projectId);
        report.put("totalEntries", projectEntries.size());
        report.put("totalHours", totalMinutes / 60.0);
        report.put("startDate", startDate != null ? startDate : "Alle");
        report.put("endDate", endDate != null ? endDate : "Alle");
        report.put("entries", projectEntries);
        
        return Response.ok(report).build();
    }

    /**
     * Gesamtübersicht aller Arbeitszeiten.
     * GET /reports/summary
     * Query-Parameter: startDate, endDate (optional)
     */
    @GET
    @Path("/summary")
    public Response getSummaryReport(
            @QueryParam("startDate") String startDate,
            @QueryParam("endDate") String endDate) {
        
        List<Entry> allEntries = entryService.findAll();
        
        // Berechne Gesamtarbeitszeit
        long totalMinutes = calculateTotalMinutes(allEntries);
        
        Map<String, Object> report = new HashMap<>();
        report.put("totalEntries", allEntries.size());
        report.put("totalHours", totalMinutes / 60.0);
        report.put("startDate", startDate != null ? startDate : "Alle");
        report.put("endDate", endDate != null ? endDate : "Alle");
        report.put("averageHoursPerEntry", allEntries.isEmpty() ? 0 : (totalMinutes / 60.0) / allEntries.size());
        
        return Response.ok(report).build();
    }

    /**
     * Tägliche Übersicht der Arbeitszeiten.
     * GET /reports/daily
     * Query-Parameter: date (optional, default: heute)
     */
    @GET
    @Path("/daily")
    public Response getDailyReport(@QueryParam("date") String date) {
        List<Entry> allEntries = entryService.findAll();
        
        LocalDate targetDate = date != null ? LocalDate.parse(date) : LocalDate.now();
        
        // Filtere nach Datum
        List<Entry> dailyEntries = allEntries.stream()
                .filter(e -> e.getCheckIn().toLocalDate().equals(targetDate))
                .toList();
        
        // Berechne Gesamtarbeitszeit
        long totalMinutes = calculateTotalMinutes(dailyEntries);
        
        Map<String, Object> report = new HashMap<>();
        report.put("date", targetDate.toString());
        report.put("totalEntries", dailyEntries.size());
        report.put("totalHours", totalMinutes / 60.0);
        report.put("entries", dailyEntries);
        
        return Response.ok(report).build();
    }

    /**
     * Hilfsmethode zur Berechnung der Gesamtarbeitszeit in Minuten.
     */
    private long calculateTotalMinutes(List<Entry> entries) {
        return entries.stream()
                .filter(e -> e.getCheckOut() != null)
                .mapToLong(e -> Duration.between(e.getCheckIn(), e.getCheckOut()).toMinutes())
                .sum();
    }
}

