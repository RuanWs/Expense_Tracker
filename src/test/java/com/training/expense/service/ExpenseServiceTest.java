package com.training.expense.service;

import com.training.expense.dto.ExpenseRequestDto;
import com.training.expense.dto.ExpenseResponseDto;
import com.training.expense.model.Expense;
import com.training.expense.repository.ExpenseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository repository;

    @InjectMocks
    private ExpenseService expenseService
            ;
    @Test
    void findAll() {
    }

    @Test
    void shouldCreateExpenseSucessfully() {
        ExpenseRequestDto dto = new ExpenseRequestDto();
        dto.setName("Pizza");
        dto.setCategory("Food");
        dto.setAmount(new BigDecimal("30.00"));


        Expense savedExpense = new Expense();

        savedExpense.setId(333L);
        savedExpense.setName("Pizza");
        savedExpense.setLocalDate(LocalDate.now());
        savedExpense.setCategory("Food");
        savedExpense.setAmount(new BigDecimal("30.00"));

        when(repository.save(any(Expense.class))).thenReturn(savedExpense);

        ExpenseResponseDto result = expenseService.createExpense(dto);

        assertEquals(333L,result.getId());
        assertEquals(new BigDecimal("30.00"),result.getAmount());
        assertEquals("Food",result.getCategory());
        assertEquals("Pizza",result.getName());


        ;
    }

    @Test
    void findByID() {
    }

    @Test
    void deleteById() {
    }

    @Test
    void updateExpense() {
    }
}