package com.finance.dashboard.service;

import com.finance.dashboard.entity.FinancialRecord;
import java.util.List;

public interface RecordService {
    FinancialRecord create(FinancialRecord record);
    List<FinancialRecord> getAll();
    FinancialRecord update(Long id, FinancialRecord record);
    void delete(Long id);
}