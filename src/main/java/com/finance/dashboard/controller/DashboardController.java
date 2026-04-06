package com.finance.dashboard.controller;
import org.springframework.security.access.prepost.PreAuthorize;
import com.finance.dashboard.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping("/summary")
    public Map<String, Object> summary() {
        return service.getSummary();
    }
    @GetMapping("/category-summary")
    public Map<String, Double> categorySummary() {
        return service.getCategorySummary();
    }
}