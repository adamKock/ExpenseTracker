package com.moneytracker.moneytracker.Pojo;

import java.time.LocalDate;
import java.util.Date;

public class MoneyExpensePojo {

    private String category; 
    private int amount; 
    private LocalDate date; 
    private int id; 



    public String getCategory(){
        return category; 
    }

     public void setCategory(String category){
        this.category = category; 
    }

    public int getAmount(){
        return amount; 
    }

     public void setAmount(int amount){
        this.amount = amount; 
    }

      public LocalDate getDate(){
        return date; 
    }

     public void setDate(LocalDate date){
        this.date = date; 
    }

     public int getID(){
        return id; 
    }

     public void setID(int id){
        this.id = id; 
    }

    

    
}
