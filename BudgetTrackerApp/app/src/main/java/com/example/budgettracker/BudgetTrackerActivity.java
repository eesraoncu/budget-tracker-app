package com.example.budgettracker;

import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.budgettracker.data.AppDatabase;
import com.example.budgettracker.data.Expense;
import com.example.budgettracker.data.ExpenseDao;
import com.example.budgettracker.databinding.ActivityBudgetTrackerBinding;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class BudgetTrackerActivity extends AppCompatActivity {
    private ActivityBudgetTrackerBinding binding;
    private AppDatabase database;
    private ExpenseDao expenseDao;
    private RadioButton[] scoreButtons;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBudgetTrackerBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        Toolbar toolbar = binding.toolbar;
        toolbar.setTitle("Bütçe Takip Uygulaması");
        toolbar.setSubtitle("14 Günlük Kişisel Takip");
        setSupportActionBar(toolbar);
        
        database = AppDatabase.getDatabase(this);
        expenseDao = database.expenseDao();
        
        // Kategori önerileri
        String[] categories = {"Yemek", "Ulaşım", "Eğlence", "Eğitim", "Giyim", "Sağlık", "Diğer"};
        android.widget.ArrayAdapter<String> categoryAdapter = new android.widget.ArrayAdapter<>(
            this, android.R.layout.simple_dropdown_item_1line, categories);
        binding.actvCategory.setAdapter(categoryAdapter);
        
        // Bütçe puanı radio butonları
        scoreButtons = new RadioButton[]{
            binding.rbScore1, binding.rbScore2, binding.rbScore3,
            binding.rbScore4, binding.rbScore5
        };
        
        binding.btnSave.setOnClickListener(v -> saveExpense());
        binding.btnViewData.setOnClickListener(v -> {
            startActivity(new android.content.Intent(this, ExpenseListActivity.class));
        });
        binding.btnViewCharts.setOnClickListener(v -> {
            startActivity(new android.content.Intent(this, ChartsActivity.class));
        });
        
        updateStatistics();
    }
    
    private void saveExpense() {
        String amountStr = binding.etAmount.getText().toString().trim();
        String category = binding.actvCategory.getText().toString().trim();
        String location = binding.etLocation.getText().toString().trim();
        String note = binding.etNote.getText().toString().trim();
        
        if (amountStr.isEmpty()) {
            Toast.makeText(this, "Lütfen harcama miktarını giriniz", Toast.LENGTH_SHORT).show();
            return;
        }
        
        double amount;
        try {
            amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                Toast.makeText(this, "Harcama miktarı pozitif olmalıdır", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Geçersiz harcama miktarı", Toast.LENGTH_SHORT).show();
            return;
        }
        
        int budgetScore = getSelectedScore();
        if (budgetScore == 0) {
            Toast.makeText(this, "Lütfen bütçe kontrolü puanını seçiniz", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Final değişkenler oluştur (lambda için gerekli)
        final String finalCategory = category.isEmpty() ? "Diğer" : category;
        final String finalLocation = location.isEmpty() ? "Belirtilmemiş" : location;
        final String finalNote = note;
        final double finalAmount = amount;
        final int finalBudgetScore = budgetScore;
        
        // Bugün için kayıt var mı kontrol et
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        final Date today = cal.getTime();
        
        new Thread(() -> {
            Expense existingExpense = expenseDao.getExpenseByDate(today);
            
            if (existingExpense != null) {
                // Mevcut kaydı güncelle
                existingExpense.amount = finalAmount;
                existingExpense.budgetScore = finalBudgetScore;
                existingExpense.category = finalCategory;
                existingExpense.location = finalLocation;
                existingExpense.note = finalNote;
                expenseDao.updateExpense(existingExpense);
                
                runOnUiThread(() -> {
                    Toast.makeText(this, "Harcama kaydı güncellendi", Toast.LENGTH_SHORT).show();
                    clearForm();
                    updateStatistics();
                });
            } else {
                // Yeni kayıt oluştur
                Expense expense = new Expense(finalAmount, finalBudgetScore, finalCategory, finalLocation, finalNote);
                expense.date = today;
                expenseDao.insertExpense(expense);
                
                runOnUiThread(() -> {
                    Toast.makeText(this, "Harcama kaydedildi", Toast.LENGTH_SHORT).show();
                    clearForm();
                    updateStatistics();
                });
            }
        }).start();
    }
    
    private int getSelectedScore() {
        for (int i = 0; i < scoreButtons.length; i++) {
            if (scoreButtons[i].isChecked()) {
                return i + 1;
            }
        }
        return 0;
    }
    
    private void clearForm() {
        binding.etAmount.setText("");
        binding.actvCategory.setText("");
        binding.etLocation.setText("");
        binding.etNote.setText("");
        for (RadioButton rb : scoreButtons) {
            rb.setChecked(false);
        }
    }
    
    private void updateStatistics() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        final Date endDate = cal.getTime();
        
        cal.add(Calendar.DAY_OF_MONTH, -13);
        final Date startDate = cal.getTime();
        
        new Thread(() -> {
            double totalExpense = expenseDao.getTotalExpenseBetweenDates(startDate, endDate);
            double avgExpense = expenseDao.getAverageExpense(startDate, endDate);
            double avgScore = expenseDao.getAverageBudgetScore(startDate, endDate);
            
            runOnUiThread(() -> {
                binding.tvTotalExpense.setText(String.format(Locale.getDefault(), "%.2f TL", totalExpense));
                binding.tvAverageExpense.setText(String.format(Locale.getDefault(), "%.2f TL", avgExpense));
                binding.tvAverageScore.setText(String.format(Locale.getDefault(), "%.1f", avgScore));
            });
        }).start();
    }
}

