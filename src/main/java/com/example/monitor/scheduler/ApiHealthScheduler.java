package com.example.monitor.scheduler;

import com.example.monitor.service.ApiHealthService;
import com.example.monitor.service.ApiHealthAlertService;
import com.example.monitor.model.ApiHealthRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class ApiHealthScheduler {
    @Autowired
    private ApiHealthService healthService;
    @Autowired
    private ApiHealthAlertService alertService;

    // List of APIs to monitor
    private final List<String> apis = Arrays.asList("https://api.example.com/health");

    @Scheduled(fixedRate = 60000) // every 1 minute
    public void checkApis() {
        for (String api : apis) {
            // Simulate health check (replace with real HTTP call)
            boolean healthy = Math.random() > 0.1;
            int responseTime = (int)(Math.random() * 3000);
            String error = healthy ? null : "Simulated failure";
            healthService.recordHealth(api, healthy, responseTime, error);
            List<ApiHealthRecord> recent = healthService.getRecentRecords(api, 10);
            alertService.analyzeTrendsAndAlert(recent).ifPresent(System.out::println);
        }
    }
}
