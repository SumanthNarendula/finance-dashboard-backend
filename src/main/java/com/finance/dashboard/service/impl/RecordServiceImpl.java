package com.finance.dashboard.service.impl;

import com.finance.dashboard.entity.FinancialRecord;
import com.finance.dashboard.repository.RecordRepository;
import com.finance.dashboard.service.RecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecordServiceImpl implements RecordService {

    private final RecordRepository repo;

    public FinancialRecord create(FinancialRecord record) {
        return repo.save(record);
    }

    public List<FinancialRecord> getAll() {
        return repo.findAll();
    }

    public FinancialRecord update(Long id, FinancialRecord record) {
        record.setId(id);
        return repo.save(record);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}