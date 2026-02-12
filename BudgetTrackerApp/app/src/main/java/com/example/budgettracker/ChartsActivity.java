package com.example.budgettracker;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.budgettracker.data.AppDatabase;
import com.example.budgettracker.data.Expense;
import com.example.budgettracker.data.ExpenseDao;
import com.example.budgettracker.databinding.ActivityChartsBinding;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class ChartsActivity extends AppCompatActivity {
    private ActivityChartsBinding binding;
    private AppDatabase database;
    private ExpenseDao expenseDao;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityChartsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        Toolbar toolbar = binding.toolbar;
        toolbar.setTitle("Veri Görselleştirmeleri");
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        
        database = AppDatabase.getDatabase(this);
        expenseDao = database.expenseDao();
        
        loadChartData();
    }
    
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
    
    private void loadChartData() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        Date endDate = cal.getTime();
        
        cal.add(Calendar.DAY_OF_MONTH, -13);
        Date startDate = cal.getTime();
        
        new Thread(() -> {
            List<Expense> expenses = expenseDao.getExpensesBetweenDates(startDate, endDate);
            
            Map<Integer, Double> dailyAmounts = new HashMap<>();
            for (int i = 0; i < 14; i++) {
                dailyAmounts.put(i, 0.0);
            }
            
            for (Expense expense : expenses) {
                int dayIndex = (int) ((expense.date.getTime() - startDate.getTime()) / (1000 * 60 * 60 * 24));
                if (dayIndex >= 0 && dayIndex < 14) {
                    dailyAmounts.put(dayIndex, dailyAmounts.get(dayIndex) + expense.amount);
                }
            }
            
            List<Double> lineChartData = new ArrayList<>();
            for (int i = 0; i < 14; i++) {
                lineChartData.add(dailyAmounts.get(i));
            }
            
            Map<String, Double> categoryTotals = new HashMap<>();
            for (Expense expense : expenses) {
                categoryTotals.put(expense.category,
                    categoryTotals.getOrDefault(expense.category, 0.0) + expense.amount);
            }
            
            Map<Integer, Double> heatMapData = new HashMap<>(dailyAmounts);
            
            double totalExpense = expenseDao.getTotalExpenseBetweenDates(startDate, endDate);
            double avgExpense = expenseDao.getAverageExpense(startDate, endDate);
            double avgScore = expenseDao.getAverageBudgetScore(startDate, endDate);
            
            String maxCategory = "";
            double maxCategoryAmount = 0;
            for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
                if (entry.getValue() > maxCategoryAmount) {
                    maxCategoryAmount = entry.getValue();
                    maxCategory = entry.getKey();
                }
            }
            
            String insights = generateInsights(totalExpense, avgExpense, avgScore, maxCategory, maxCategoryAmount, categoryTotals);
            
            runOnUiThread(() -> {
                binding.lineChart.setData(lineChartData);
                binding.barChart.setCategoryData(categoryTotals);
                binding.heatMap.setData(heatMapData);
                binding.tvInsights.setText(insights);
            });
        }).start();
    }
    
    private String generateInsights(double totalExpense, double avgExpense, double avgScore,
                                   String maxCategory, double maxCategoryAmount,
                                   Map<String, Double> categoryTotals) {
        StringBuilder sb = new StringBuilder();
        
        sb.append("• 14 günlük toplam harcama: ").append(String.format(Locale.getDefault(), "%.2f TL", totalExpense)).append("\n\n");
        sb.append("• Ortalama günlük harcama: ").append(String.format(Locale.getDefault(), "%.2f TL", avgExpense)).append("\n\n");
        sb.append("• Ortalama bütçe kontrolü puanı: ").append(String.format(Locale.getDefault(), "%.1f/5", avgScore)).append("\n\n");
        
        if (!maxCategory.isEmpty()) {
            double percentage = (maxCategoryAmount / totalExpense) * 100;
            sb.append("• En çok harcama yapılan kategori: ").append(maxCategory)
              .append(" (").append(String.format(Locale.getDefault(), "%.1f%%", percentage)).append(")\n\n");
        }
        
        sb.append("Deney Hipotezi Değerlendirmesi:\n");
        sb.append("\"Eğer harcamaları kategorilere göre takip edersem, gereksiz harcamaları azaltarak günlük ortalama harcamamı %20 düşürebilirim.\"\n\n");
        
        if (avgScore >= 3.5) {
            sb.append("✓ Bütçe kontrolü puanı yüksek (≥3.5), takip sistemi etkili görünüyor.\n");
        } else {
            sb.append("⚠ Bütçe kontrolü puanı düşük (<3.5), harcama alışkanlıklarını gözden geçirmek gerekebilir.\n");
        }
        
        return sb.toString();
    }
}

