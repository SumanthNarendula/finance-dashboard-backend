package com.finance.dashboard.service;

import java.util.Map;

public interface DashboardService {
    Map<String, Object> getSummary();
    Map<String, Double> getCategorySummary();
}