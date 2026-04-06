package com.finance.dashboard.repository;

import com.finance.dashboard.entity.*;
import org.springframework.data.jpa.repository.*;
import java.util.List;

public interface RecordRepository extends JpaRepository<FinancialRecord, Long> {

    List<FinancialRecord> findByType(Type type);

    @Query("SELECT SUM(r.amount) FROM FinancialRecord r WHERE r.type='INCOME'")
    Double totalIncome();

    @Query("SELECT SUM(r.amount) FROM FinancialRecord r WHERE r.type='EXPENSE'")
    Double totalExpense();
    
    @Query("SELECT r.category, SUM(r.amount) FROM FinancialRecord r GROUP BY r.category")
    List<Object[]> getCategorySummary();
}