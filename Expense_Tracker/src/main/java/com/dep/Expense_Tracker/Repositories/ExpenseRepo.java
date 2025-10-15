package com.dep.Expense_Tracker.Repositories;


import com.dep.Expense_Tracker.Entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepo extends JpaRepository<Expense,Integer> {

}
