package com.example.monitor.controller;

import com.example.monitor.model.ApiHealthRecord;
import com.example.monitor.repository.ApiHealthRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/health-records")
public class ApiHealthRecordController {
    private final ApiHealthRecordRepository repository;

    @Autowired
    public ApiHealthRecordController(ApiHealthRecordRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ApiHealthRecord create(@RequestBody ApiHealthRecord record) {
        if (record.getCheckedAt() == null) {
            record.setCheckedAt(LocalDateTime.now());
        }
        return repository.save(record);
    }
}
