package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.e0;
import androidx.core.view.t0;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5897b;
    public final float c;
    public final Paint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f5898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f5902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5903j;

    /* JADX WARN: Illegal instructions before constructor call */
    public ClockHandView(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.materialClockStyle;
        super(context, attributeSet, i9);
        this.f5896a = new ArrayList();
        Paint paint = new Paint();
        this.d = paint;
        this.f5898e = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockHandView, i9, R$style.Widget_MaterialComponents_TimePicker_Clock);
        this.f5903j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_materialCircleRadius, 0);
        this.f5897b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_selectorSize, 0);
        Resources resources = getResources();
        this.f5899f = resources.getDimensionPixelSize(R$dimen.material_clock_hand_stroke_width);
        this.c = resources.getDimensionPixelSize(R$dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        a(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = t0.f1408a;
        e0.s(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(float f3) {
        float f10 = f3 % 360.0f;
        this.f5900g = f10;
        this.f5902i = Math.toRadians(f10 - 90.0f);
        int height = getHeight() / 2;
        float fCos = (this.f5903j * ((float) Math.cos(this.f5902i))) + (getWidth() / 2);
        float fSin = (this.f5903j * ((float) Math.sin(this.f5902i))) + height;
        float f11 = this.f5897b;
        this.f5898e.set(fCos - f11, fSin - f11, fCos + f11, fSin + f11);
        Iterator it = this.f5896a.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((d) it.next());
            if (Math.abs(clockFaceView.f5894v - f10) > 0.001f) {
                clockFaceView.f5894v = f10;
                clockFaceView.f();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f3 = width;
        float fCos = (this.f5903j * ((float) Math.cos(this.f5902i))) + f3;
        float f10 = height;
        float fSin = (this.f5903j * ((float) Math.sin(this.f5902i))) + f10;
        Paint paint = this.d;
        paint.setStrokeWidth(0.0f);
        int i9 = this.f5897b;
        canvas.drawCircle(fCos, fSin, i9, paint);
        double dSin = Math.sin(this.f5902i);
        double dCos = Math.cos(this.f5902i);
        double d = this.f5903j - i9;
        paint.setStrokeWidth(this.f5899f);
        canvas.drawLine(f3, f10, width + ((int) (dCos * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f3, f10, this.c, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        a(this.f5900g);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        boolean z12 = false;
        if (actionMasked == 0) {
            this.f5901h = false;
            z10 = true;
            z11 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z11 = this.f5901h;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
        }
        boolean z13 = this.f5901h;
        int degrees = (int) Math.toDegrees(Math.atan2(y6 - (getHeight() / 2), x - (getWidth() / 2)));
        int i9 = degrees + 90;
        if (i9 < 0) {
            i9 = degrees + 450;
        }
        float f3 = i9;
        boolean z14 = this.f5900g != f3;
        if (z10 && z14) {
            z12 = true;
        } else if (z14 || z11) {
            a(f3);
            z12 = true;
        }
        this.f5901h = z13 | z12;
        return true;
    }
}
