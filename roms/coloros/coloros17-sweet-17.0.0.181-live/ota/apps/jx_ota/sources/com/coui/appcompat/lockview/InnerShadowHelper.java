package com.coui.appcompat.lockview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class InnerShadowHelper {
    List<Paint> mShadowLayerPaints = new ArrayList();
    List<Path> mShadowLayerPaths = new ArrayList();
    int mViewHeight;
    int mViewWidth;

    public InnerShadowHelper(int i9, int i10) {
        this.mViewWidth = i9;
        this.mViewHeight = i10;
    }

    public void addInnerShadowLayer(float f3, float f10, float f11, int i9, int i10, float f12, Path path) {
        Paint paint = new Paint();
        paint.setColor(i10);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f12);
        paint.setShadowLayer(f3, f10, f11, i9);
        this.mShadowLayerPaints.add(paint);
        this.mShadowLayerPaths.add(path);
    }

    public Bitmap createInnerShadowBitmap() {
        int i9;
        int i10 = this.mViewWidth;
        if (i10 <= 0 || (i9 = this.mViewHeight) <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i9, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        for (int i11 = 0; i11 < this.mShadowLayerPaths.size(); i11++) {
            if (this.mShadowLayerPaths.get(i11) != null && this.mShadowLayerPaints.get(i11) != null) {
                canvas.clipPath(this.mShadowLayerPaths.get(i11));
                canvas.drawPath(this.mShadowLayerPaths.get(i11), this.mShadowLayerPaints.get(i11));
            }
        }
        canvas.restoreToCount(iSaveLayer);
        return bitmapCreateBitmap;
    }

    public void reset() {
        List<Paint> list = this.mShadowLayerPaints;
        if (list != null) {
            list.clear();
        }
        List<Path> list2 = this.mShadowLayerPaths;
        if (list2 != null) {
            list2.clear();
        }
    }

    public void setInnerShadowBitmapSize(int i9, int i10) {
        this.mViewWidth = i9;
        this.mViewHeight = i10;
    }
}
