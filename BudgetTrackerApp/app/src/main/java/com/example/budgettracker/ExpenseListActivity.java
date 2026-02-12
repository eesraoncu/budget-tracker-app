package com.example.budgettracker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.budgettracker.data.AppDatabase;
import com.example.budgettracker.data.Expense;
import com.example.budgettracker.data.ExpenseDao;
import com.example.budgettracker.databinding.ActivityExpenseListBinding;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ExpenseListActivity extends AppCompatActivity {
    private ActivityExpenseListBinding binding;
    private AppDatabase database;
    private ExpenseDao expenseDao;
    private ExpenseAdapter adapter;
    private List<Expense> expenseList;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityExpenseListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        Toolbar toolbar = binding.toolbar;
        toolbar.setTitle("14 Günlük Harcama Verileri");
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        
        database = AppDatabase.getDatabase(this);
        expenseDao = database.expenseDao();
        
        expenseList = new ArrayList<>();
        adapter = new ExpenseAdapter(expenseList);
        
        binding.rvExpenses.setLayoutManager(new LinearLayoutManager(this));
        binding.rvExpenses.setAdapter(adapter);
        
        binding.fabAdd.setOnClickListener(v -> finish());
        
        loadExpenses();
    }
    
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
    
    private void loadExpenses() {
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
            runOnUiThread(() -> {
                expenseList.clear();
                expenseList.addAll(expenses);
                adapter.notifyDataSetChanged();
            });
        }).start();
    }
    
    private class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {
        private List<Expense> expenses;
        private SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMMM yyyy", Locale.getDefault());
        
        public ExpenseAdapter(List<Expense> expenses) {
            this.expenses = expenses;
        }
        
        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_expense, parent, false);
            return new ViewHolder(view);
        }
        
        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Expense expense = expenses.get(position);
            holder.tvDate.setText(dateFormat.format(expense.date));
            holder.tvAmount.setText(String.format(Locale.getDefault(), "%.2f TL", expense.amount));
            if (holder.chipCategory != null) {
                holder.chipCategory.setText(expense.category);
            }
            holder.tvLocation.setText(expense.location);
            holder.tvBudgetScore.setText(String.valueOf(expense.budgetScore));
            
            if (expense.note != null && !expense.note.isEmpty()) {
                holder.tvNote.setText(expense.note);
                holder.llNote.setVisibility(View.VISIBLE);
            } else {
                holder.llNote.setVisibility(View.GONE);
            }
        }
        
        @Override
        public int getItemCount() {
            return expenses.size();
        }
        
        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvDate, tvAmount, tvLocation, tvBudgetScore, tvNote;
            com.google.android.material.chip.Chip chipCategory;
            LinearLayout llNote;
            
            public ViewHolder(View itemView) {
                super(itemView);
                tvDate = itemView.findViewById(R.id.tvDate);
                tvAmount = itemView.findViewById(R.id.tvAmount);
                chipCategory = itemView.findViewById(R.id.chipCategory);
                tvLocation = itemView.findViewById(R.id.tvLocation);
                tvBudgetScore = itemView.findViewById(R.id.tvBudgetScore);
                tvNote = itemView.findViewById(R.id.tvNote);
                llNote = itemView.findViewById(R.id.llNote);
            }
        }
    }
}

