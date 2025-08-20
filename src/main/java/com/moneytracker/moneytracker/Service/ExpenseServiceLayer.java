package com.moneytracker.moneytracker.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

import com.moneytracker.moneytracker.Pojo.MoneyExpensePojo;

public interface ExpenseServiceLayer {

    ArrayList<MoneyExpensePojo> getAllExpenses();
    MoneyExpensePojo getExpensePojoByIndex(int index);
    public void deleteExpense(MoneyExpensePojo expense);
    public void addExpense(MoneyExpensePojo expense);
    MoneyExpensePojo editExpense(int index, String newExpenseType, int newExpenseAmount, LocalDate newDate);



    
}
