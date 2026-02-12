package com.example.budgettracker.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;
import java.util.List;
import java.util.Date;

@Dao
public interface ExpenseDao {
    @Insert
    long insertExpense(Expense expense);
    
    @Query("SELECT * FROM expenses ORDER BY date DESC")
    List<Expense> getAllExpenses();
    
    @Query("SELECT * FROM expenses WHERE date BETWEEN :startDate AND :endDate ORDER BY date ASC")
    List<Expense> getExpensesBetweenDates(Date startDate, Date endDate);
    
    @Query("SELECT * FROM expenses WHERE date = :date LIMIT 1")
    Expense getExpenseByDate(Date date);
    
    @Query("SELECT SUM(amount) FROM expenses WHERE date BETWEEN :startDate AND :endDate")
    double getTotalExpenseBetweenDates(Date startDate, Date endDate);
    
    @Query("SELECT AVG(amount) FROM expenses WHERE date BETWEEN :startDate AND :endDate")
    double getAverageExpense(Date startDate, Date endDate);
    
    @Query("SELECT AVG(budgetScore) FROM expenses WHERE date BETWEEN :startDate AND :endDate")
    double getAverageBudgetScore(Date startDate, Date endDate);
    
    @Update
    void updateExpense(Expense expense);
    
    @Delete
    void deleteExpense(Expense expense);
}

