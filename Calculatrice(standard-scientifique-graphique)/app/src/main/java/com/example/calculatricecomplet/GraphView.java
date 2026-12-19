package com.example.calculatricecomplet;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class GraphView extends View {
    private Paint axisPaint;
    private Paint gridPaint;
    private Paint curvePaint;
    private int functionType = 1;

    public GraphView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        axisPaint = new Paint();
        axisPaint.setColor(Color.BLACK);
        axisPaint.setStrokeWidth(4f);
        axisPaint.setAntiAlias(true);

        gridPaint = new Paint();
        gridPaint.setColor(Color.LTGRAY);
        gridPaint.setStrokeWidth(1f);
        gridPaint.setAntiAlias(true);

        curvePaint = new Paint();
        curvePaint.setColor(Color.parseColor("#1976D2"));
        curvePaint.setStrokeWidth(6f);
        curvePaint.setAntiAlias(true);
    }

    public void setFunctionType(int type) {
        this.functionType = type;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0) return;

        int centerX = width / 2;
        int centerY = height / 2;

        int step = 60;
        for (int x = centerX; x < width; x += step) {
            canvas.drawLine(x, 0, x, height, gridPaint);
            canvas.drawLine(centerX - (x - centerX), 0, centerX - (x - centerX), height, gridPaint);
        }
        for (int y = centerY; y < height; y += step) {
            canvas.drawLine(0, y, width, y, gridPaint);
            canvas.drawLine(0, centerY - (y - centerY), width, centerY - (y - centerY), gridPaint);
        }

        canvas.drawLine(0, centerY, width, centerY, axisPaint);
        canvas.drawLine(centerX, 0, centerX, height, axisPaint);

        drawFunctionCurve(canvas, centerX, centerY);
    }

    private void drawFunctionCurve(Canvas canvas, int cx, int cy) {
        float prevX = -1;
        float prevY = -1;
        boolean isFirstPoint = true;

        for (int screenX = 0; screenX < getWidth(); screenX += 2) {
            double x = screenX - cx;
            double scaledX = x / 30.0;
            double y = 0;

            if (functionType == 1) {
                y = Math.pow(scaledX, 2);
            } else if (functionType == 2) {
                y = Math.sin(scaledX) * 3;
            } else if (functionType == 3) {
                y = Math.cos(scaledX) * 3;
            }

            float screenY = (float) (cy - (y * 30.0));

            if (!isFirstPoint) {
                canvas.drawLine(prevX, prevY, screenX, screenY, curvePaint);
            }

            prevX = screenX;
            prevY = screenY;
            isFirstPoint = false;
        }
    }
}