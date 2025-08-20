package com.moneytracker.moneytracker.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.moneytracker.moneytracker.Pojo.MoneyExpensePojo;
import com.moneytracker.moneytracker.Service.ExpenseServiceLayer;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@CrossOrigin(origins = "http://localhost:5173", 
             allowedHeaders = "*",
             methods = {RequestMethod.GET,RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE},
             allowCredentials = "true")

@RestController
@RequestMapping("/expense") 
public class ExpenseController {

    @Autowired
    ExpenseServiceLayer expenseService;
    
    @GetMapping("/getAllExpenses")
    public ArrayList<MoneyExpensePojo> getAllExpenses() {
        return expenseService.getAllExpenses(); 
    }

    @PostMapping("/create")
    public ResponseEntity<Map<String, String>> postMethodName(@RequestBody MoneyExpensePojo expense) {
        expenseService.addExpense(expense);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Expense Saved");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete")
    public String deleteExpense(@RequestBody MoneyExpensePojo expense){
        MoneyExpensePojo expenseObj = expenseService.getExpensePojoByIndex(expense.getID());
        expenseService.deleteExpense(expenseObj);
        return "Expense Deleted"; 
    }
    

}
    
	

