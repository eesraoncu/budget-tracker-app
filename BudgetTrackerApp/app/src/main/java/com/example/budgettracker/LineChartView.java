package com.example.budgettracker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LineChartView extends View {
    private List<Double> data = new ArrayList<>();
    private Paint linePaint;
    private Paint pointPaint;
    private Paint textPaint;
    private Paint gridPaint;
    
    public LineChartView(Context context) {
        super(context);
        init();
    }
    
    public LineChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }
    
    private void init() {
        linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        linePaint.setColor(Color.parseColor("#2196F3"));
        linePaint.setStyle(Paint.Style.STROKE);
        linePaint.setStrokeWidth(4f);
        
        pointPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        pointPaint.setColor(Color.parseColor("#2196F3"));
        pointPaint.setStyle(Paint.Style.FILL);
        
        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(24f);
        
        gridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        gridPaint.setColor(Color.LTGRAY);
        gridPaint.setStyle(Paint.Style.STROKE);
        gridPaint.setStrokeWidth(1f);
    }
    
    public void setData(List<Double> data) {
        this.data = data;
        invalidate();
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
        int chartWidth = width - 2 * padding;
        int chartHeight = height - 2 * padding;
        
        double maxValue = Collections.max(data);
        if (maxValue == 0) maxValue = 100;
        
        int gridLines = 5;
        for (int i = 0; i <= gridLines; i++) {
            float y = padding + (chartHeight * i / gridLines);
            canvas.drawLine(padding, y, width - padding, y, gridPaint);
            
            double value = maxValue - (maxValue * i / gridLines);
            String label = String.format("%.0f", value);
            canvas.drawText(label, 10, y + 5, textPaint);
        }
        
        textPaint.setTextSize(20f);
        for (int i = 0; i < data.size(); i++) {
            float x = padding + (chartWidth * i / (data.size() - 1));
            String label = "G" + (i + 1);
            canvas.drawText(label, x - 10, height - padding + 30, textPaint);
        }
        
        if (data.size() > 1) {
            Path path = new Path();
            textPaint.setTextSize(24f);
            
            for (int i = 0; i < data.size(); i++) {
                float x = padding + (chartWidth * i / (data.size() - 1));
                float y = padding + chartHeight - (float)(chartHeight * data.get(i) / maxValue);
                
                if (i == 0) {
                    path.moveTo(x, y);
                } else {
                    path.lineTo(x, y);
                }
                
                canvas.drawCircle(x, y, 6, pointPaint);
            }
            
            canvas.drawPath(path, linePaint);
        }
    }
}

