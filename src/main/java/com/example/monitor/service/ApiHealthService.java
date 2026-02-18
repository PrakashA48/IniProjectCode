package com.example.monitor.service;

import com.example.monitor.model.ApiHealthRecord;
import com.example.monitor.repository.ApiHealthRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApiHealthService {
    @Autowired
    private ApiHealthRecordRepository repository;

    public void recordHealth(String apiName, boolean healthy, int responseTimeMs, String errorMessage) {
        ApiHealthRecord record = new ApiHealthRecord();
        record.setApiName(apiName);
        record.setHealthy(healthy);
        record.setResponseTimeMs(responseTimeMs);
        record.setErrorMessage(errorMessage);
        record.setCheckedAt(LocalDateTime.now());
        repository.save(record);
    }

    public List<ApiHealthRecord> getRecentRecords(String apiName, int minutes) {
        return repository.findByApiNameAndCheckedAtAfter(apiName, LocalDateTime.now().minusMinutes(minutes));
    }

    public List<ApiHealthRecord> getAllRecentRecords(int minutes) {
        return repository.findByCheckedAtAfter(LocalDateTime.now().minusMinutes(minutes));
    }
}
