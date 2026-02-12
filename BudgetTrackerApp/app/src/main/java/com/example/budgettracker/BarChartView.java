package com.example.budgettracker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class BarChartView extends View {
    private Map<String, Double> categoryData = new java.util.HashMap<>();
    private Paint barPaint;
    private Paint textPaint;
    private Paint gridPaint;
    private int[] colors = {
        Color.parseColor("#2196F3"),
        Color.parseColor("#4CAF50"),
        Color.parseColor("#FF9800"),
        Color.parseColor("#F44336"),
        Color.parseColor("#9C27B0"),
        Color.parseColor("#00BCD4"),
        Color.parseColor("#FFEB3B")
    };
    
    public BarChartView(Context context) {
        super(context);
        init();
    }
    
    public BarChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }
    
    private void init() {
        barPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        barPaint.setStyle(Paint.Style.FILL);
        
        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(24f);
        
        gridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        gridPaint.setColor(Color.LTGRAY);
        gridPaint.setStyle(Paint.Style.STROKE);
        gridPaint.setStrokeWidth(1f);
    }
    
    public void setCategoryData(Map<String, Double> categoryData) {
        this.categoryData = categoryData;
        invalidate();
    }
    
    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        
        if (categoryData == null || categoryData.isEmpty()) {
            return;
        }
        
        int width = getWidth();
        int height = getHeight();
        int padding = 80;
        int chartWidth = width - 2 * padding;
        int chartHeight = height - 2 * padding;
        
        List<Map.Entry<String, Double>> entries = new ArrayList<>(categoryData.entrySet());
        double maxValue = entries.isEmpty() ? 100 : Collections.max(categoryData.values());
        if (maxValue == 0) maxValue = 100;
        
        int gridLines = 5;
        for (int i = 0; i <= gridLines; i++) {
            float y = padding + (chartHeight * i / gridLines);
            canvas.drawLine(padding, y, width - padding, y, gridPaint);
            
            double value = maxValue - (maxValue * i / gridLines);
            String label = String.format("%.0f", value);
            canvas.drawText(label, 10, y + 5, textPaint);
        }
        
        int barCount = entries.size();
        if (barCount == 0) return;
        
        float barWidth = (float) chartWidth / barCount - 20;
        float spacing = 20;
        
        textPaint.setTextSize(20f);
        for (int i = 0; i < barCount; i++) {
            Map.Entry<String, Double> entry = entries.get(i);
            double value = entry.getValue();
            
            float barHeight = (float)(chartHeight * value / maxValue);
            float left = padding + i * (barWidth + spacing) + spacing / 2;
            float top = padding + chartHeight - barHeight;
            float right = left + barWidth;
            float bottom = padding + chartHeight;
            
            barPaint.setColor(colors[i % colors.length]);
            canvas.drawRect(left, top, right, bottom, barPaint);
            
            String category = entry.getKey();
            if (category.length() > 8) {
                category = category.substring(0, 8) + "...";
            }
            canvas.drawText(category, left + barWidth / 2 - 30, bottom + 30, textPaint);
            
            textPaint.setTextSize(18f);
            String valueLabel = String.format("%.0f", value);
            canvas.drawText(valueLabel, left + barWidth / 2 - 20, top - 10, textPaint);
        }
    }
}

