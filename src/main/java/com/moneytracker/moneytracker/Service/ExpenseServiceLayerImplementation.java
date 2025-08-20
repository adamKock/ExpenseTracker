package com.moneytracker.moneytracker.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.moneytracker.moneytracker.Pojo.MoneyExpensePojo;
import com.moneytracker.moneytracker.Repo.ExpenseRepo;


@Service
public class ExpenseServiceLayerImplementation implements ExpenseServiceLayer {

    @Autowired
    private ExpenseRepo repo;

    @Override
    public void addExpense(MoneyExpensePojo expense) {
        repo.addExpense(expense);
    }

    @Override
    public ArrayList<MoneyExpensePojo> getAllExpenses() {
        return repo.getAllExpenses();
    }

    @Override
    public MoneyExpensePojo getExpensePojoByIndex(int index) {
        return repo.getExpensePojoByIndex(index);
    }

    @Override
    public MoneyExpensePojo editExpense(int index, String newExpenseType, int newExpenseAmount, LocalDate newDate) {
        return repo.editExpense(index, newExpenseType, newExpenseAmount, newDate);
    }

    @Override
    public void deleteExpense(MoneyExpensePojo expense) {
        repo.deleteExpense(expense);
    }

}
