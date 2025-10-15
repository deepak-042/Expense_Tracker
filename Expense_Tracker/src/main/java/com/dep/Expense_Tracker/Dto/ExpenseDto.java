package com.dep.Expense_Tracker.Dto;

import java.time.LocalDateTime;

public class ExpenseDto {

    private Integer amount;
    private String description;
    private LocalDateTime date;

    public ExpenseDto() {
    }

    public ExpenseDto(Integer amount, String description, LocalDateTime date) {
        this.amount = amount;
        this.description = description;
        this.date = date;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
