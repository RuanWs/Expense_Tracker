package com.training.expense.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class ExpenseResponseDto {
    private Long id;
    private String name;
    private String category;
    private BigDecimal amount;
    private LocalDate localDate;
}
