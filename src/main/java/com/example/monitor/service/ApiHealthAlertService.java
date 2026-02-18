package com.example.monitor.service;

import com.example.monitor.model.ApiHealthRecord;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class ApiHealthAlertService {
    private final Map<String, LocalDateTime> lastAlerted = new HashMap<>();
    private static final int ALERT_SUPPRESSION_MINUTES = 30;

    public Optional<String> analyzeTrendsAndAlert(List<ApiHealthRecord> records) {
        if (records == null || records.size() < 5) return Optional.empty();
        String apiName = records.get(0).getApiName();
        long failures = records.stream().filter(r -> !r.isHealthy()).count();
        double avgResponse = records.stream().mapToInt(ApiHealthRecord::getResponseTimeMs).average().orElse(0);
        boolean warning = false;
        StringBuilder reason = new StringBuilder();
        if (failures > 2) {
            warning = true;
            reason.append("High failure rate. ");
        }
        if (avgResponse > 2000) {
            warning = true;
            reason.append("High average response time. ");
        }
        if (warning && shouldAlert(apiName)) {
            lastAlerted.put(apiName, java.time.LocalDateTime.now());
            return Optional.of("Early warning for " + apiName + ": " + reason);
        }
        return Optional.empty();
    }

    private boolean shouldAlert(String apiName) {
        java.time.LocalDateTime last = lastAlerted.get(apiName);
        return last == null || last.isBefore(java.time.LocalDateTime.now().minusMinutes(ALERT_SUPPRESSION_MINUTES));
    }
}
