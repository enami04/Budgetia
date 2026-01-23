package com.recurrence.service;

import com.recurrence.model.Recurrence;
import com.recurrence.repository.RecurrenceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RecurrenceService {

    private final RecurrenceRepository recurrenceRepository;

    public RecurrenceService(RecurrenceRepository recurrenceRepository) {
        this.recurrenceRepository = recurrenceRepository;
    }

    public List<Recurrence> getActiveRecurrences(String userId) {
        return recurrenceRepository.findByUserIdAndActiveTrue(userId);
    }

    public boolean shouldGenerateToday(Recurrence r, LocalDate today) {

        if (!r.getActive()) return false;

        if (r.getStartDate().isAfter(today)) return false;

        if (r.getEndDate() != null && today.isAfter(r.getEndDate())) return false;

        return switch (r.getFrequency()) {
            case DAY -> true;
            case WEEK -> r.getDayOfWeek() != null &&
                    today.getDayOfWeek().name().equals(r.getDayOfWeek().name());
            case MONTH -> r.getDayOfMonth() != null &&
                    today.getDayOfMonth() == r.getDayOfMonth();
            case YEAR -> r.getStartDate().getDayOfYear() == today.getDayOfYear();
        };
    }

    public Recurrence save(Recurrence recurrence) {
        return recurrenceRepository.save(recurrence);
    }
}
