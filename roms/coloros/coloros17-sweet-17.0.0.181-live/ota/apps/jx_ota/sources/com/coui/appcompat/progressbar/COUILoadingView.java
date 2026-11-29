package com.coui.appcompat.progressbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.e0;
import androidx.core.view.t0;
import com.support.progressbar.R$attr;
import com.support.progressbar.R$dimen;
import com.support.progressbar.R$string;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class COUILoadingView extends View {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f4441y = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4443b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Paint f4446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f4447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4449j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4450p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Paint f4451r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f4452s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f4453t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f4454u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RectF f4455v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f4456w;
    public float x;

    public COUILoadingView(Context context) {
        this(context, null);
    }

    public final void a() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4447h = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(480L);
        this.f4447h.setInterpolator(new com.coui.appcompat.animation.c());
        ValueAnimator valueAnimator = this.f4447h;
        a2.d dVar = new a2.d();
        dVar.f50b = new WeakReference(this);
        valueAnimator.addUpdateListener(dVar);
        this.f4447h.setRepeatMode(1);
        this.f4447h.setRepeatCount(-1);
        this.f4447h.setInterpolator(new com.coui.appcompat.animation.c());
    }

    public final void b() {
        this.f4452s = this.f4445f / 2.0f;
        this.f4453t = getWidth() / 2;
        this.f4454u = getHeight() / 2;
        this.f4456w = this.f4453t - this.f4452s;
        float f3 = this.f4453t;
        float f10 = this.f4456w;
        this.f4455v = new RectF(f3 - f10, f3 - f10, f3 + f10, f3 + f10);
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f4446g = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f4446g.setColor(this.f4442a);
        this.f4446g.setStrokeWidth(this.f4445f);
        this.f4446g.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void d() {
        ValueAnimator valueAnimator = this.f4447h;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                this.f4447h.cancel();
            }
            this.f4447h.start();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f4449j) {
            a();
            this.f4449j = true;
        }
        if (this.f4450p || getVisibility() != 0) {
            return;
        }
        d();
        this.f4450p = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f4447h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f4447h.removeAllListeners();
            this.f4447h.removeAllUpdateListeners();
            this.f4447h = null;
        }
        this.f4449j = false;
        this.f4450p = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.x = ((SystemClock.uptimeMillis() % 1000) * 360) / 1000.0f;
        float f3 = this.f4453t;
        canvas.drawCircle(f3, f3, this.f4456w, this.f4451r);
        canvas.save();
        canvas.rotate(-90.0f, this.f4453t, this.f4454u);
        if (this.f4455v == null) {
            b();
        }
        RectF rectF = this.f4455v;
        float f10 = this.x;
        canvas.drawArc(rectF, f10 - 30.0f, (2.0f - Math.abs((180.0f - f10) / 180.0f)) * 60.0f, false, this.f4446g);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        if (this.f4455v == null) {
            b();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        setMeasuredDimension(this.c, this.d);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        b();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        super.onVisibilityChanged(view, i9);
        if (getVisibility() != 0 || !isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.f4447h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.f4450p = false;
            return;
        }
        if (!this.f4449j) {
            a();
            this.f4449j = true;
        }
        if (this.f4450p) {
            return;
        }
        d();
        this.f4450p = true;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        if (i9 == 0 && isAttachedToWindow() && getVisibility() == 0 && getWindowVisibility() == 0) {
            d();
            return;
        }
        ValueAnimator valueAnimator = this.f4447h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void setHeight(int i9) {
        this.d = i9;
    }

    public void setLoadingType(int i9) {
        this.f4444e = i9;
    }

    public void setLoadingViewBgCircleColor(int i9) {
        this.f4443b = i9;
        Paint paint = new Paint(1);
        this.f4451r = paint;
        paint.setColor(this.f4443b);
        this.f4451r.setStyle(Paint.Style.STROKE);
        this.f4451r.setStrokeWidth(this.f4445f);
    }

    public void setLoadingViewColor(int i9) {
        this.f4442a = i9;
        c();
    }

    public void setWidth(int i9) {
        this.c = i9;
    }

    public COUILoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiLoadingViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUILoadingView(Context context, AttributeSet attributeSet, int i9) {
        int i10 = R$attr.couiLoadingViewStyle;
        int i11 = R$style.Widget_COUI_COUILoadingView;
        super(context, attributeSet, i10, i11);
        this.c = 0;
        this.d = 0;
        this.f4444e = 1;
        this.f4448i = null;
        this.f4449j = false;
        this.f4450p = false;
        o oVar = new o(this, 0);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadingView, i10, i11);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_loading_view_default_length);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUILoadingView_couiLoadingViewWidth, dimensionPixelSize);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUILoadingView_couiLoadingViewHeight, dimensionPixelSize);
        this.f4444e = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUILoadingView_couiLoadingViewType, 1);
        this.f4442a = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadingView_couiLoadingViewColor, 0);
        this.f4443b = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadingView_couiLoadingViewBgCircleColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_strokewidth);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_medium_strokewidth);
        int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_large_strokewidth);
        this.f4445f = dimensionPixelSize2;
        int i12 = this.f4444e;
        if (1 == i12) {
            this.f4445f = dimensionPixelSize3;
        } else if (2 == i12) {
            this.f4445f = dimensionPixelSize4;
        }
        a3.a aVar = new a3.a(this);
        aVar.c = oVar;
        t0.j(this, aVar);
        e0.s(this, 1);
        this.f4448i = context.getString(R$string.coui_loading_view_access_string);
        c();
        Paint paint = new Paint(1);
        this.f4451r = paint;
        paint.setColor(this.f4443b);
        this.f4451r.setStyle(Paint.Style.STROKE);
        this.f4451r.setStrokeWidth(this.f4445f);
    }
}
