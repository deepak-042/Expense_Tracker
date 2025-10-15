package com.dep.Expense_Tracker.Service;

import com.dep.Expense_Tracker.Dto.ExpenseDto;
import com.dep.Expense_Tracker.Entity.Expense;
import com.dep.Expense_Tracker.Repositories.ExpenseRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ExpenseService {
    private final ExpenseRepo expenseRepo;

    public ExpenseService(ExpenseRepo expenseRepo) {
        this.expenseRepo = expenseRepo;
    }

    public Expense convert(ExpenseDto expenseDto){
        Expense expense = new Expense();
        expense.setDescription(expenseDto.getDescription());
        expense.setAmount(expenseDto.getAmount());
        expense.setDate(expenseDto.getDate());
        return expense;
    }

    public  ExpenseDto convertDto(Expense expense){
        ExpenseDto expenseDto = new ExpenseDto();
        expenseDto.setAmount(expense.getAmount());
        expenseDto.setDescription(expense.getDescription());
        expenseDto.setDate(expense.getDate());
        return expenseDto;
    }

    public Expense createExpense(ExpenseDto expenseDto){
        Expense expense = convert(expenseDto);
        return expenseRepo.save(expense);
    }

    public List<ExpenseDto> listAll(){
        return expenseRepo.findAll()
                .stream()
                .map(this::convertDto)
                .collect(Collectors.toList());

    }
    public Optional<Expense> findExpense(int id){
        return  expenseRepo.findById(id);
    }

    public void deleteExpense(Integer id){
        expenseRepo.deleteById(id);
    }

    public Expense updateEx(@PathVariable Integer id , @RequestBody Expense expense){
        Expense existingExpense = expenseRepo.findById(id).orElseThrow(()
                ->  new RuntimeException("expense not found"));
        if(expense.getDescription() != null){
            existingExpense.setDescription(expense.getDescription());
        }
        if (expense.getAmount() >= 0){
            existingExpense.setAmount(expense.getAmount());
        }
        if(expense.getDate() != null){
            existingExpense.setDate(expense.getDate());
        }
        return expenseRepo.save(existingExpense);
    }
}
