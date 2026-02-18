package com.example.monitor.controller;

import com.example.monitor.model.ApiHealthRecord;
import com.example.monitor.service.ApiHealthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {
    @Autowired
    private ApiHealthService healthService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<ApiHealthRecord> records = healthService.getAllRecentRecords(60);
        model.addAttribute("records", records);
        return "dashboard";
    }

}
