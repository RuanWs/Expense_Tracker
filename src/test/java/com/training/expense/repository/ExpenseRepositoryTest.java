package com.training.expense.repository;

import com.training.expense.model.Expense;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class ExpenseRepositoryTest {

    @Autowired
    private ExpenseRepository expenseRepository;


    @Test
    void shouldSaveAndListExpense(){
        Expense expense= new Expense();
        expense.setName("PizzaTest");
        expense.setAmount(BigDecimal.valueOf(120));
        expense.setCategory("junk food");

        Expense savedExpense = expenseRepository.save(expense);

        Optional<Expense> result = expenseRepository.findById(savedExpense.getId());

        assertTrue(result.isPresent());
        assertEquals("PizzaTest", result.get().getName());
        assertEquals("junk food", result.get().getCategory());
    }

}