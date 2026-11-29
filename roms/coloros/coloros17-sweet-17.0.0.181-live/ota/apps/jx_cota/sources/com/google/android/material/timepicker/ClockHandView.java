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
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import i0.o0;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4913c;
    public final Paint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f4914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4916g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f4918i;
    public int j;

    /* JADX WARN: Illegal instructions before constructor call */
    public ClockHandView(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.materialClockStyle;
        super(context, attributeSet, i7);
        this.f4911a = new ArrayList();
        Paint paint = new Paint();
        this.d = paint;
        this.f4914e = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockHandView, i7, R$style.Widget_MaterialComponents_TimePicker_Clock);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_materialCircleRadius, 0);
        this.f4912b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_selectorSize, 0);
        Resources resources = getResources();
        this.f4915f = resources.getDimensionPixelSize(R$dimen.material_clock_hand_stroke_width);
        this.f4913c = resources.getDimensionPixelSize(R$dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        a(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = o0.f6329a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(float f2) {
        float f10 = f2 % 360.0f;
        this.f4916g = f10;
        this.f4918i = Math.toRadians(f10 - 90.0f);
        int height = getHeight() / 2;
        float fCos = (this.j * ((float) Math.cos(this.f4918i))) + (getWidth() / 2);
        float fSin = (this.j * ((float) Math.sin(this.f4918i))) + height;
        float f11 = this.f4912b;
        this.f4914e.set(fCos - f11, fSin - f11, fCos + f11, fSin + f11);
        ArrayList arrayList = this.f4911a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ClockFaceView clockFaceView = (ClockFaceView) ((d) obj);
            if (Math.abs(clockFaceView.f4909p - f10) > 0.001f) {
                clockFaceView.f4909p = f10;
                clockFaceView.h();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f2 = width;
        float fCos = (this.j * ((float) Math.cos(this.f4918i))) + f2;
        float f10 = height;
        float fSin = (this.j * ((float) Math.sin(this.f4918i))) + f10;
        Paint paint = this.d;
        paint.setStrokeWidth(0.0f);
        int i7 = this.f4912b;
        canvas.drawCircle(fCos, fSin, i7, paint);
        double dSin = Math.sin(this.f4918i);
        double dCos = Math.cos(this.f4918i);
        double d = this.j - i7;
        paint.setStrokeWidth(this.f4915f);
        canvas.drawLine(f2, f10, width + ((int) (dCos * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f2, f10, this.f4913c, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        a(this.f4916g);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        int actionMasked = motionEvent.getActionMasked();
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        boolean z12 = false;
        if (actionMasked == 0) {
            this.f4917h = false;
            z10 = true;
            z11 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z11 = this.f4917h;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
        }
        boolean z13 = this.f4917h;
        int degrees = (int) Math.toDegrees(Math.atan2(y5 - (getHeight() / 2), x5 - (getWidth() / 2)));
        int i7 = degrees + 90;
        if (i7 < 0) {
            i7 = degrees + 450;
        }
        float f2 = i7;
        boolean z14 = this.f4916g != f2;
        if (z10 && z14) {
            z12 = true;
        } else if (z14 || z11) {
            a(f2);
            z12 = true;
        }
        this.f4917h = z13 | z12;
        return true;
    }
}
