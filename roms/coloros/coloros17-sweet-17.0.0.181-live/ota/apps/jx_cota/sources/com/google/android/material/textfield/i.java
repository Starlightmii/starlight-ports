package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class i extends w6.h {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f4837y;

    public i(w6.m mVar) {
        super(mVar == null ? new w6.m() : mVar);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f4837y = new RectF();
    }

    @Override // w6.h
    public final void e(Canvas canvas) {
        RectF rectF = this.f4837y;
        if (rectF.isEmpty()) {
            super.e(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(rectF);
        super.e(canvas);
        canvas.restore();
    }

    public final void u(float f2, float f10, float f11, float f12) {
        RectF rectF = this.f4837y;
        if (f2 == rectF.left && f10 == rectF.top && f11 == rectF.right && f12 == rectF.bottom) {
            return;
        }
        rectF.set(f2, f10, f11, f12);
        invalidateSelf();
    }
}
