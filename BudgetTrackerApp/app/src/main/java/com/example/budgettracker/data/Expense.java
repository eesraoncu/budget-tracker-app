package com.example.budgettracker.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.util.Date;

@Entity(tableName = "expenses")
public class Expense {
    @PrimaryKey(autoGenerate = true)
    public long id;
    
    public double amount; // Nicel ölçüm: Günlük harcama miktarı (TL)
    public int budgetScore; // Nitel ölçüm: Bütçe kontrolü puanı (1-5)
    public String category; // Bağlamsal: Harcama kategorisi
    public String location; // Bağlamsal: Harcama yeri
    public Date date; // Tarih
    public String note; // Yansıma: Günlük kısa not
    
    public Expense() {
        this.date = new Date();
    }
    
    public Expense(double amount, int budgetScore, String category, String location, String note) {
        this.amount = amount;
        this.budgetScore = budgetScore;
        this.category = category;
        this.location = location;
        this.note = note;
        this.date = new Date();
    }
}

