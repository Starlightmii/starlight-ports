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
    public int f4344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4345b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f4351j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a2.k f4352p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AccessibilityManager f4353r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Paint f4354s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f4355t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Paint f4356u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4357v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4358w;
    public RectF x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f4359y;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4360a;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("COUICircleProgressBar.SavedState { ");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" mProgress = ");
            return dc.a.h(sb2, this.f4360a, " }");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeValue(Integer.valueOf(this.f4360a));
        }
    }

    public COUICircleProgressBar(Context context) {
        this(context, null);
    }

    public final void a() {
        Paint paint = new Paint(1);
        this.f4354s = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f4354s.setColor(this.f4344a);
        this.f4354s.setStyle(Paint.Style.STROKE);
        this.f4354s.setStrokeWidth(this.f4347f);
        this.f4354s.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void b() {
        int i9 = this.f4348g;
        if (i9 > 0) {
            int i10 = (int) (this.f4349h / (i9 / 360.0f));
            this.f4350i = i10;
            if (360 - i10 < 2) {
                this.f4350i = 360;
            }
        } else {
            this.f4350i = 0;
        }
        invalidate();
    }

    public int getMax() {
        return this.f4348g;
    }

    public int getProgress() {
        return this.f4349h;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        a2.k kVar = this.f4352p;
        if (kVar != null) {
            removeCallbacks(kVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.f4356u.setStrokeWidth(this.f4347f);
        float f3 = this.f4358w;
        canvas.drawCircle(f3, f3, this.f4359y, this.f4356u);
        canvas.save();
        int i9 = this.f4358w;
        canvas.rotate(-90.0f, i9, i9);
        canvas.drawArc(this.x, 0.0f, this.f4350i, false, this.f4354s);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        setMeasuredDimension(this.c, this.d);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setProgress(savedState.f4360a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4360a = this.f4349h;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        this.f4357v = this.f4347f / 2;
        int width = getWidth() / 2;
        this.f4358w = width;
        this.f4359y = width - this.f4357v;
        int i13 = this.f4358w;
        float f3 = this.f4359y;
        this.x = new RectF(i13 - f3, i13 - f3, i13 + f3, i13 + f3);
    }

    public void setHeight(int i9) {
        this.d = i9;
    }

    public void setMax(int i9) {
        if (i9 < 0) {
            i9 = 0;
        }
        if (i9 != this.f4348g) {
            this.f4348g = i9;
            if (this.f4349h > i9) {
                this.f4349h = i9;
            }
        }
        b();
    }

    public void setProgress(int i9) {
        Log.i("COUICircleProgressBar", "setProgress: " + i9);
        if (i9 < 0) {
            i9 = 0;
        }
        int i10 = this.f4348g;
        if (i9 > i10) {
            i9 = i10;
        }
        if (i9 != this.f4349h) {
            this.f4349h = i9;
        }
        b();
        AccessibilityManager accessibilityManager = this.f4353r;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && this.f4353r.isTouchExplorationEnabled()) {
            a2.k kVar = this.f4352p;
            if (kVar == null) {
                this.f4352p = new a2.k(this, 15);
            } else {
                removeCallbacks(kVar);
            }
            postDelayed(this.f4352p, 10L);
        }
    }

    public void setProgressBarBgCircleColor(int i9) {
        this.f4345b = i9;
        Paint paint = new Paint(1);
        this.f4356u = paint;
        paint.setColor(this.f4345b);
        this.f4356u.setStyle(Paint.Style.STROKE);
    }

    public void setProgressBarColor(int i9) {
        this.f4344a = i9;
        a();
    }

    public void setProgressBarType(int i9) {
        this.f4346e = i9;
    }

    public void setWidth(int i9) {
        this.c = i9;
    }

    public COUICircleProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiCircleProgressBarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUICircleProgressBar(Context context, AttributeSet attributeSet, int i9) {
        int i10 = R$style.Widget_COUI_COUICircleProgressBar;
        super(context, attributeSet, i9, i10);
        this.c = 0;
        this.d = 0;
        this.f4346e = 0;
        this.f4347f = 0;
        this.f4348g = 100;
        this.f4349h = 0;
        this.f4350i = 0;
        this.f4355t = new ArrayList();
        setForceDarkAllowed(false);
        this.f4351j = context;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        this.f4351j = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICircleProgressBar, i9, i10);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_loading_view_default_length);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICircleProgressBar_couiCircleProgressBarWidth, dimensionPixelSize);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICircleProgressBar_couiCircleProgressBarHeight, dimensionPixelSize);
        this.f4346e = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircleProgressBar_couiCircleProgressBarType, 0);
        this.f4344a = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircleProgressBar_couiCircleProgressBarColor, 0);
        this.f4345b = typedArrayObtainStyledAttributes.getColor(R$styleable.COUICircleProgressBar_couiCircleProgressBarBgCircleColor, 0);
        this.f4349h = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircleProgressBar_couiCircleProgress, this.f4349h);
        this.f4348g = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICircleProgressBar_couiCircleMax, this.f4348g);
        typedArrayObtainStyledAttributes.recycle();
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_strokewidth);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_medium_strokewidth);
        int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_large_strokewidth);
        this.f4347f = dimensionPixelSize2;
        int i11 = this.f4346e;
        if (1 == i11) {
            this.f4347f = dimensionPixelSize3;
        } else if (2 == i11) {
            this.f4347f = dimensionPixelSize4;
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        for (int i12 = 0; i12 < 360; i12++) {
            this.f4355t.add(new i6.e(5));
        }
        Paint paint = new Paint(1);
        this.f4356u = paint;
        paint.setColor(this.f4345b);
        this.f4356u.setStyle(Paint.Style.STROKE);
        a();
        setProgress(this.f4349h);
        setMax(this.f4348g);
        this.f4353r = (AccessibilityManager) this.f4351j.getSystemService("accessibility");
    }
}
