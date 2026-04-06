package com.finance.dashboard.service.impl;

import com.finance.dashboard.repository.RecordRepository;
import com.finance.dashboard.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final RecordRepository repo;

    public Map<String, Object> getSummary() {
        Double income = repo.totalIncome();
        Double expense = repo.totalExpense();

        double balance = (income != null ? income : 0) -
                         (expense != null ? expense : 0);

        return Map.of(
                "totalIncome", income,
                "totalExpense", expense,
                "balance", balance
      
     
        );
    }
    @override
    public Map<String, Double> getCategorySummary() {

        List<Object[]> results = repo.getCategorySummary();

        Map<String, Double> summary = new HashMap<>();

        for (Object[] row : results) {
            String category = (String) row[0];
            Double total = (Double) row[1];

            summary.put(category, total);
        }

        return summary;
    }
}