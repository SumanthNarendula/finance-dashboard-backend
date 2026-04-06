package com.finance.dashboard.controller;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;

import com.finance.dashboard.entity.FinancialRecord;
import com.finance.dashboard.service.RecordService;

@RestController
@RequestMapping("/records")
@RequiredArgsConstructor
public class RecordController {

    private final RecordService service;

    @PostMapping
    public FinancialRecord create(@RequestBody FinancialRecord r) {
        return service.create(r);
    }

    @GetMapping
    public List<FinancialRecord> getAll() {
        return service.getAll();
    }
}