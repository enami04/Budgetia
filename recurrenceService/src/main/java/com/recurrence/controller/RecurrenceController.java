package com.recurrence.controller;

import com.recurrence.model.*;
import com.recurrence.service.RecurrenceService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/recurrences")
public class RecurrenceController {

    private final RecurrenceService recurrenceService;

    public RecurrenceController(RecurrenceService recurrenceService) {
        this.recurrenceService = recurrenceService;
    }

    @PostMapping
    public Recurrence create(@RequestBody Recurrence recurrence) {
        return recurrenceService.save(recurrence);
    }

    @GetMapping("/active/{userId}")
    public List<Recurrence> getActive(@PathVariable String userId) {
        return recurrenceService.getActiveRecurrences(userId);
    }

    @GetMapping("/today/{userId}")
    public List<Recurrence> todayRecurrences(@PathVariable String userId) {
        LocalDate today = LocalDate.now();
        return recurrenceService.getActiveRecurrences(userId)
                .stream()
                .filter(r -> recurrenceService.shouldGenerateToday(r, today))
                .toList();
    }
}
