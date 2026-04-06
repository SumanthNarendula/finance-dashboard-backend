package com.finance.dashboard.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class RecordDTO {

    @NotNull
    @Positive
    private Double amount;

    @NotBlank
    private String category;

    @NotNull
    private String type; // INCOME / EXPENSE

    @NotNull
    private LocalDate date;

    private String description;
}