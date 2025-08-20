package com.moneytracker.moneytracker.Repo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

import org.springframework.stereotype.Repository;

import com.moneytracker.moneytracker.Pojo.MoneyExpensePojo;

@Repository
public class ExpenseRepo {

    // Fake Repo
    ArrayList<MoneyExpensePojo> expensesList = new ArrayList<MoneyExpensePojo>();

    public void addExpense(MoneyExpensePojo expense) {
        expensesList.add(expense);
    }

    public ArrayList<MoneyExpensePojo> getAllExpenses() {
        return new ArrayList<>(expensesList);
    }

    public MoneyExpensePojo getExpensePojoByIndex(int index) {
        if (index < 0 || index >= expensesList.size()) {
            System.out.println("Out of bounds");
            return null;
        }
        MoneyExpensePojo expense = expensesList.get(index); 
        return expense; 
    }

    public MoneyExpensePojo editExpense(int index, String newExpenseType, int newExpenseAmount, LocalDate newDate) {
        if (index < 0 || index >= expensesList.size()) {
            System.out.println("Out of bounds");
        }
        MoneyExpensePojo expense = expensesList.get(index);

        if (newExpenseType != null && !newExpenseType.trim().isEmpty()) {
            expense.setCategory(newExpenseType);
        }
        if (newExpenseAmount != 0) {
            expense.setAmount(newExpenseAmount);
        }

        if (newDate != null) {
            expense.setDate(newDate);
        }
        return expense;
    }

    public void deleteExpense(MoneyExpensePojo expense) {
        for(int i=0; i<expensesList.size(); i++){
          MoneyExpensePojo expensePojo = expensesList.get(i); 
          if(expensePojo.getAmount()==expense.getAmount() && expensePojo.getDate().equals(expense.getDate()) && expensePojo.getCategory().equals(expense.getCategory()) ){
            expensesList.remove(i); 
          }
            
        }
    }

  
}
