package com.coui.appcompat.progressbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.support.progressbar.R$attr;
import com.support.progressbar.R$dimen;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class COUICircleProgressBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3508c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3513i;
    public final Context j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a8.m f3514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AccessibilityManager f3515l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Paint f3516m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f3517n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Paint f3518o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3519p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3520q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RectF f3521r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f3522s;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3523a;

        public final String toString() {
            StringBuilder sb = new StringBuilder("COUICircleProgressBar.SavedState { ");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" mProgress = ");
            return okio.a.l(sb, this.f3523a, " }");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeValue(Integer.valueOf(this.f3523a));
        }
    }

    public COUICircleProgressBar(Context context) {
        this(context, null);
    }

    public final void a() {
        Paint paint = new Paint(1);
        this.f3516m = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f3516m.setColor(this.f3506a);
        this.f3516m.setStyle(Paint.Style.STROKE);
        this.f3516m.setStrokeWidth(this.f3510f);
        this.f3516m.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void b() {
        int i7 = this.f3511g;
        if (i7 > 0) {
            int i10 = (int) (this.f3512h / (i7 / 360.0f));
            this.f3513i = i10;
            if (360 - i10 < 2) {
                this.f3513i = 360;
            }
        } else {
            this.f3513i = 0;
        }
        invalidate();
    }

    public int getMax() {
        return this.f3511g;
    }

    public int getProgress() {
        return this.f3512h;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        a8.m mVar = this.f3514k;
        if (mVar != null) {
            removeCallbacks(mVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.f3518o.setStrokeWidth(this.f3510f);
        float f2 = this.f3520q;
        canvas.drawCircle(f2, f2, this.f3522s, this.f3518o);
        canvas.save();
        int i7 = this.f3520q;
        canvas.rotate(-90.0f, i7, i7);
        canvas.drawArc(this.f3521r, 0.0f, this.f3513i, false, this.f3516m);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        setMeasuredDimension(this.f3508c, this.d);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setProgress(savedState.f3523a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3523a = this.f3512h;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        this.f3519p = this.f3510f / 2;
        int width = getWidth() / 2;
        this.f3520q = width;
        this.f3522s = width - this.f3519p;
        int i13 = this.f3520q;
        float f2 = this.f3522s;
        this.f3521r = new RectF(i13 - f2, i13 - f2, i13 + f2, i13 + f2);
    }

    public void setHeight(int i7) {
        this.d = i7;
    }

    public void setMax(int i7) {
        if (i7 < 0) {
            i7 = 0;
        }
        if (i7 != this.f3511g) {
            this.f3511g = i7;
            if (this.f3512h > i7) {
                this.f3512h = i7;
            }
        }
        b();
    }

    public void setProgress(int i7) {
        Log.i("COUICircleProgressBar", "setProgress: " + i7);
        if (i7 < 0) {
            i7 = 0;
        }
        int i10 = this.f3511g;
        if (i7 > i10) {
            i7 = i10;
        }
        if (i7 != this.f3512h) {
            this.f3512h = i7;
        }
        b();
        AccessibilityManager accessibilityManager = this.f3515l;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && this.f3515l.isTouchExplorationEnabled()) {
            a8.m mVar = this.f3514k;
            if (mVar == null) {
                this.f3514k = new a8.m(5, this);
            } else {
                removeCallbacks(mVar);
            }
            postDelayed(this.f3514k, 10L);
        }
    }

    public void setProgressBarBgCircleColor(int i7) {
        this.f3507b = i7;
        Paint paint = new Paint(1);
        this.f3518o = paint;
        paint.setColor(this.f3507b);
        this.f3518o.setStyle(Paint.Style.STROKE);
    }

    public void setProgressBarColor(int i7) {
        this.f3506a = i7;
        a();
    }

    public void setProgressBarType(int i7) {
        this.f3509e = i7;
    }

    public void setWidth(int i7) {
        this.f3508c = i7;
    }

    public COUICircleProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiCircleProgressBarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUICircleProgressBar(Context context, AttributeSet attributeSet, int i7) {
        int i10 = R$style.Widget_COUI_COUICircleProgressBar;
        super(context, attributeSet, i7, i10);
        this.f3508c = 0;
        this.d = 0;
        this.f3509e = 0;
        this.f3510f = 0;
        this.f3511g = 100;
        this.f3512h = 0;
        this.f3513i = 0;
        this.f3517n = new ArrayList();
        setForceDarkAllowed(false);
        this.j = context;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        this.j = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICircleProgressBar, i7, i10);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_loading_view_default_length);
        this.f3508c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICircleProgressBar_couiCircleProgressBarWidth, dimensionPixelSize);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICircleProgressBar_couiCircleProgressBarHeight, dimensionPixelSize);
        this.f3509e = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircleProgressBar_couiCircleProgressBarType, 0);
        this.f3506a = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircleProgressBar_couiCircleProgressBarColor, 0);
        this.f3507b = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircleProgressBar_couiCircleProgressBarBgCircleColor, 0);
        this.f3512h = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircleProgressBar_couiCircleProgress, this.f3512h);
        this.f3511g = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircleProgressBar_couiCircleMax, this.f3511g);
        typedArrayObtainStyledAttributes.recycle();
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_strokewidth);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_medium_strokewidth);
        int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_large_strokewidth);
        this.f3510f = dimensionPixelSize2;
        int i11 = this.f3509e;
        if (1 == i11) {
            this.f3510f = dimensionPixelSize3;
        } else if (2 == i11) {
            this.f3510f = dimensionPixelSize4;
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        for (int i12 = 0; i12 < 360; i12++) {
            this.f3517n.add(new r2.b(13));
        }
        Paint paint = new Paint(1);
        this.f3518o = paint;
        paint.setColor(this.f3507b);
        this.f3518o.setStyle(Paint.Style.STROKE);
        a();
        setProgress(this.f3512h);
        setMax(this.f3511g);
        this.f3515l = (AccessibilityManager) this.j.getSystemService("accessibility");
    }
}
