package com.training.expense.service;

import com.training.expense.exception.IdNotFoundException;
import com.training.expense.model.Expense;
import com.training.expense.repository.ExpenseRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }


    public List<Expense> findAll(){
        return expenseRepository.findAll();
    }

    public Expense createExpense(Expense expense){
        expense.setLocalDate(LocalDate.now());
        return expenseRepository.save(expense);
    }

    public Expense findByID(Long id){
        return expenseRepository.findById(id).orElseThrow(()->new IdNotFoundException("Id not found"));
    }

    public void deleteById(Long id){
        Expense existingExpense = expenseRepository.findById(id).orElseThrow(()->new IdNotFoundException("Id Not Found"));
        expenseRepository.delete(existingExpense);
    }

    @Transactional
    public Expense updateExpense(Long id,Expense updatedExpense){
        Expense existingExpense = expenseRepository.findById(id).orElseThrow(()->new IdNotFoundException("Id Not found"));

        existingExpense.setName(updatedExpense.getName());
        existingExpense.setCategory(updatedExpense.getCategory());
        existingExpense.setAmount(updatedExpense.getAmount());



         return expenseRepository.save(existingExpense);

    }
}
