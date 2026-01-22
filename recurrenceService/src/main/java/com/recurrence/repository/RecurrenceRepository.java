package com.recurrence.repository;

import com.recurrence.model.Recurrence;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RecurrenceRepository extends MongoRepository<Recurrence, String> {

    List<Recurrence> findByUserIdAndActiveTrue(String userId);
}
