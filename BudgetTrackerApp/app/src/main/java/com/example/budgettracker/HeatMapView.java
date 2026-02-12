package com.example.budgettracker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import java.util.Collections;
import java.util.Map;

public class HeatMapView extends View {
    private Map<Integer, Double> data = new java.util.HashMap<>();
    private Paint cellPaint;
    private Paint textPaint;
    private Paint borderPaint;
    
    public HeatMapView(Context context) {
        super(context);
        init();
    }
    
    public HeatMapView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }
    
    private void init() {
        cellPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        cellPaint.setStyle(Paint.Style.FILL);
        
        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(20f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        
        borderPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        borderPaint.setColor(Color.WHITE);
        borderPaint.setStyle(Paint.Style.STROKE);
        borderPaint.setStrokeWidth(2f);
    }
    
    public void setData(Map<Integer, Double> data) {
        this.data = data;
        invalidate();
    }
    
    private int getColorForValue(double value, double maxValue) {
        if (maxValue == 0) return Color.parseColor("#E3F2FD");
        
        double ratio = value / maxValue;
        
        if (ratio == 0) {
            return Color.parseColor("#E3F2FD");
        } else if (ratio < 0.25) {
            return Color.parseColor("#90CAF9");
        } else if (ratio < 0.5) {
            return Color.parseColor("#42A5F5");
        } else if (ratio < 0.75) {
            return Color.parseColor("#1E88E5");
        } else {
            return Color.parseColor("#1565C0");
        }
    }
    
    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        
        if (data == null || data.isEmpty()) {
            return;
        }
        
        int width = getWidth();
        int height = getHeight();
        int padding = 60;
        int cellSize = Math.min((width - 2 * padding) / 7, (height - 2 * padding) / 2);
        
        double maxValue = Collections.max(data.values());
        if (maxValue == 0) maxValue = 100;
        
        textPaint.setTextSize(24f);
        textPaint.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("14 Günlük Harcama Yoğunluğu", padding, padding - 20, textPaint);
        
        textPaint.setTextSize(18f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        
        String[] weekLabels = {"1. Hafta", "2. Hafta"};
        for (int week = 0; week < 2; week++) {
            float y = padding + week * (cellSize + 10) + cellSize / 2;
            canvas.drawText(weekLabels[week], padding - 50, y, textPaint);
        }
        
        String[] dayLabels = {"Pzt", "Sal", "Çar", "Per", "Cum", "Cmt", "Paz"};
        for (int day = 0; day < 7; day++) {
            float x = padding + day * (cellSize + 2) + cellSize / 2;
            canvas.drawText(dayLabels[day], x, padding - 10, textPaint);
        }
        
        for (int day = 0; day < 14; day++) {
            int week = day / 7;
            int dayOfWeek = day % 7;
            
            double value = data.getOrDefault(day, 0.0);
            int color = getColorForValue(value, maxValue);
            
            float left = padding + dayOfWeek * (cellSize + 2);
            float top = padding + week * (cellSize + 10);
            float right = left + cellSize;
            float bottom = top + cellSize;
            
            cellPaint.setColor(color);
            canvas.drawRect(left, top, right, bottom, cellPaint);
            canvas.drawRect(left, top, right, bottom, borderPaint);
            
            if (value > 0) {
                textPaint.setColor(value > maxValue * 0.5 ? Color.WHITE : Color.BLACK);
                String valueText = String.format("%.0f", value);
                canvas.drawText(valueText, left + cellSize / 2, top + cellSize / 2 + 7, textPaint);
            }
        }
        
        textPaint.setTextSize(16f);
        textPaint.setTextAlign(Paint.Align.LEFT);
        textPaint.setColor(Color.BLACK);
        canvas.drawText("Açıklama: Koyu renkler daha yüksek harcamayı gösterir", 
            padding, height - padding + 20, textPaint);
    }
}

