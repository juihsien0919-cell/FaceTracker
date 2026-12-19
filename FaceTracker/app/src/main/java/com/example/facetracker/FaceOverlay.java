package com.example.facetracker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

public class FaceOverlay extends View {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private List<Rect> faces = new ArrayList<>();
    private int imageWidth = 640, imageHeight = 480;
    public FaceOverlay(Context context) {
        super(context);
        paint.setColor(0xff00e676); paint.setStyle(Paint.Style.STROKE); paint.setStrokeWidth(5f);
    }
    public void setFaces(List<Rect> boxes, int width, int height) {
        faces = boxes; imageWidth = Math.max(1, width); imageHeight = Math.max(1, height); invalidate();
    }
    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float scale = Math.max(getWidth() / (float) imageWidth, getHeight() / (float) imageHeight);
        float dx = (getWidth() - imageWidth * scale) / 2f;
        float dy = (getHeight() - imageHeight * scale) / 2f;
        for (Rect r : faces) {
            // Front camera preview is mirrored; mirror the detector coordinates to match it.
            float left = getWidth() - (r.right * scale + dx);
            float right = getWidth() - (r.left * scale + dx);
            float top = r.top * scale + dy;
            float bottom = r.bottom * scale + dy;
            canvas.drawRoundRect(left, top, right, bottom, 18f, 18f, paint);
        }
    }
}
