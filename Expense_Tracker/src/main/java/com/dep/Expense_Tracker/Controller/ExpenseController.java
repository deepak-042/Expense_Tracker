package com.dep.Expense_Tracker.Controller;

import com.dep.Expense_Tracker.Dto.ExpenseDto;
import com.dep.Expense_Tracker.Entity.Expense;
import com.dep.Expense_Tracker.Service.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping("/add")
    public ResponseEntity<?>  insertEx(@RequestBody ExpenseDto expenseDto){
        if (expenseDto.getDescription() == null || expenseDto.getAmount() < 0){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Expense newExpense = expenseService.createExpense(expenseDto);
        ExpenseDto newExpenseDto = expenseService.convertDto(newExpense);
        return new ResponseEntity<>(newExpenseDto , HttpStatus.CREATED);
    }

    @GetMapping("/allExpense")
    public ResponseEntity<List<ExpenseDto>> getAllExpense(){
        return new ResponseEntity<>(expenseService.listAll() , HttpStatus.FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExpesne(@PathVariable Integer id){
        expenseService.deleteExpense(id);
        return  ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateExpense(@PathVariable Integer id , @RequestBody Expense expense){
        Expense updatedEx = expenseService.updateEx(id , expense);
        return ResponseEntity.ok(updatedEx);
    }
}
