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
import com.support.progressbar.R$attr;
import com.support.progressbar.R$dimen;
import com.support.progressbar.R$string;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;
import i0.o0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class COUILoadingView extends View {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f3619s = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3622c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Paint f3625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f3626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3627i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3628k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f3629l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3630m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3631n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f3632o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RectF f3633p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3634q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3635r;

    public COUILoadingView(Context context) {
        this(context, null);
    }

    public final void a() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3626h = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(480L);
        this.f3626h.setInterpolator(new x3.c());
        ValueAnimator valueAnimator = this.f3626h;
        c7.c cVar = new c7.c();
        cVar.f2712b = new WeakReference(this);
        valueAnimator.addUpdateListener(cVar);
        this.f3626h.setRepeatMode(1);
        this.f3626h.setRepeatCount(-1);
        this.f3626h.setInterpolator(new x3.c());
    }

    public final void b() {
        this.f3630m = this.f3624f / 2.0f;
        this.f3631n = getWidth() / 2;
        this.f3632o = getHeight() / 2;
        this.f3634q = this.f3631n - this.f3630m;
        float f2 = this.f3631n;
        float f10 = this.f3634q;
        this.f3633p = new RectF(f2 - f10, f2 - f10, f2 + f10, f2 + f10);
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f3625g = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f3625g.setColor(this.f3620a);
        this.f3625g.setStrokeWidth(this.f3624f);
        this.f3625g.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void d() {
        ValueAnimator valueAnimator = this.f3626h;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                this.f3626h.cancel();
            }
            this.f3626h.start();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.j) {
            a();
            this.j = true;
        }
        if (this.f3628k || getVisibility() != 0) {
            return;
        }
        d();
        this.f3628k = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f3626h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f3626h.removeAllListeners();
            this.f3626h.removeAllUpdateListeners();
            this.f3626h = null;
        }
        this.j = false;
        this.f3628k = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.f3635r = ((SystemClock.uptimeMillis() % 1000) * 360) / 1000.0f;
        float f2 = this.f3631n;
        canvas.drawCircle(f2, f2, this.f3634q, this.f3629l);
        canvas.save();
        canvas.rotate(-90.0f, this.f3631n, this.f3632o);
        if (this.f3633p == null) {
            b();
        }
        RectF rectF = this.f3633p;
        float f10 = this.f3635r;
        canvas.drawArc(rectF, f10 - 30.0f, (2.0f - Math.abs((180.0f - f10) / 180.0f)) * 60.0f, false, this.f3625g);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        if (this.f3633p == null) {
            b();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        setMeasuredDimension(this.f3622c, this.d);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        b();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (getVisibility() != 0 || !isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.f3626h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.f3628k = false;
            return;
        }
        if (!this.j) {
            a();
            this.j = true;
        }
        if (this.f3628k) {
            return;
        }
        d();
        this.f3628k = true;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        if (i7 == 0 && isAttachedToWindow() && getVisibility() == 0 && getWindowVisibility() == 0) {
            d();
            return;
        }
        ValueAnimator valueAnimator = this.f3626h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void setHeight(int i7) {
        this.d = i7;
    }

    public void setLoadingType(int i7) {
        this.f3623e = i7;
    }

    public void setLoadingViewBgCircleColor(int i7) {
        this.f3621b = i7;
        Paint paint = new Paint(1);
        this.f3629l = paint;
        paint.setColor(this.f3621b);
        this.f3629l.setStyle(Paint.Style.STROKE);
        this.f3629l.setStrokeWidth(this.f3624f);
    }

    public void setLoadingViewColor(int i7) {
        this.f3620a = i7;
        c();
    }

    public void setWidth(int i7) {
        this.f3622c = i7;
    }

    public COUILoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiLoadingViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUILoadingView(Context context, AttributeSet attributeSet, int i7) {
        int i10 = R$attr.couiLoadingViewStyle;
        int i11 = R$style.Widget_COUI_COUILoadingView;
        super(context, attributeSet, i10, i11);
        this.f3622c = 0;
        this.d = 0;
        this.f3623e = 1;
        this.f3627i = null;
        this.j = false;
        this.f3628k = false;
        q qVar = new q(0, this);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadingView, i10, i11);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_loading_view_default_length);
        this.f3622c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUILoadingView_couiLoadingViewWidth, dimensionPixelSize);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUILoadingView_couiLoadingViewHeight, dimensionPixelSize);
        this.f3623e = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUILoadingView_couiLoadingViewType, 1);
        this.f3620a = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadingView_couiLoadingViewColor, 0);
        this.f3621b = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadingView_couiLoadingViewBgCircleColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_strokewidth);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_medium_strokewidth);
        int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R$dimen.coui_circle_loading_large_strokewidth);
        this.f3624f = dimensionPixelSize2;
        int i12 = this.f3623e;
        if (1 == i12) {
            this.f3624f = dimensionPixelSize3;
        } else if (2 == i12) {
            this.f3624f = dimensionPixelSize4;
        }
        com.google.android.material.slider.b bVar = new com.google.android.material.slider.b(this);
        bVar.f4673p = qVar;
        o0.j(this, bVar);
        setImportantForAccessibility(1);
        this.f3627i = context.getString(R$string.coui_loading_view_access_string);
        c();
        Paint paint = new Paint(1);
        this.f3629l = paint;
        paint.setColor(this.f3621b);
        this.f3629l.setStyle(Paint.Style.STROKE);
        this.f3629l.setStrokeWidth(this.f3624f);
    }
}
