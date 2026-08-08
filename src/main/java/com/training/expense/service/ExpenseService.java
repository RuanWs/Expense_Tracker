package com.training.expense.service;

import com.training.expense.dto.ExpenseRequestDto;
import com.training.expense.dto.ExpenseResponseDto;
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


    private ExpenseResponseDto mapToResponseDto(Expense expense){
        ExpenseResponseDto responseDto = new ExpenseResponseDto();
        responseDto.setId(expense.getId());
        responseDto.setName(expense.getName());
        responseDto.setCategory(expense.getCategory());
        responseDto.setAmount(expense.getAmount());
        responseDto.setLocalDate(expense.getLocalDate());
        return responseDto;
    }




    public List<ExpenseResponseDto> findAll(){
        return expenseRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    public ExpenseResponseDto createExpense(ExpenseRequestDto dto){
        Expense expense = new Expense();
        expense.setName(dto.getName());
        expense.setCategory(dto.getCategory());
        expense.setAmount(dto.getAmount());
        expense.setLocalDate(LocalDate.now());
        Expense savedExpense = expenseRepository.save(expense);
        return mapToResponseDto(savedExpense);
    }

    public ExpenseResponseDto findByID(Long id){
        Expense expense = expenseRepository.findById(id).orElseThrow(()->new IdNotFoundException("Id not found"));
        return mapToResponseDto(expense);
    }

    public void deleteById(Long id){
        Expense existingExpense = expenseRepository.findById(id).orElseThrow(()->new IdNotFoundException("Id Not Found"));
        expenseRepository.delete(existingExpense);
    }

    @Transactional
    public ExpenseResponseDto updateExpense(Long id, ExpenseRequestDto updatedExpense){
        Expense existingExpense = expenseRepository.findById(id).orElseThrow(()->new IdNotFoundException("Id Not found"));

        existingExpense.setName(updatedExpense.getName());
        existingExpense.setCategory(updatedExpense.getCategory());
        existingExpense.setAmount(updatedExpense.getAmount());



         return mapToResponseDto(expenseRepository.save(existingExpense));

    }
}
