package com.google.android.material.slider;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewOverlayImpl;
import com.google.android.material.internal.ViewUtils;
import i0.o0;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import w6.h;
import w6.l;
import w6.m;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends View {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int f4674c0 = R$style.Widget_MaterialComponents_Slider;
    public final int A;
    public float B;
    public MotionEvent C;
    public boolean D;
    public float E;
    public float F;
    public ArrayList G;
    public int H;
    public int I;
    public float J;
    public float[] K;
    public boolean L;
    public int M;
    public boolean N;
    public boolean O;
    public ColorStateList P;
    public ColorStateList Q;
    public ColorStateList R;
    public ColorStateList S;
    public ColorStateList T;
    public final h U;
    public Drawable V;
    public List W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4675a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f4676a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4677b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f4678b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f4679c;
    public final Paint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f4680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f4681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f4682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f4683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a8.c f4684i;
    public final a j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4685k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f4686l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f4687m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4688n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ValueAnimator f4689o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f4690p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4691q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4692r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4693s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4694t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4695u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4696v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4697w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f4698x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4699y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4700z;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context context, AttributeSet attributeSet, int i7) {
        int i10 = f4674c0;
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
        this.f4685k = new ArrayList();
        this.f4686l = new ArrayList();
        this.f4687m = new ArrayList();
        this.f4688n = false;
        this.D = false;
        this.G = new ArrayList();
        this.H = -1;
        this.I = -1;
        this.J = 0.0f;
        this.L = true;
        this.N = false;
        h hVar = new h();
        this.U = hVar;
        this.W = Collections.EMPTY_LIST;
        this.f4678b0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f4675a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = new Paint();
        this.f4677b = paint2;
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint(1);
        this.f4679c = paint3;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.d = paint4;
        paint4.setStyle(style2);
        Paint paint5 = new Paint();
        this.f4680e = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.f4681f = paint6;
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.f4694t = resources.getDimensionPixelSize(R$dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_slider_track_side_padding);
        this.f4692r = dimensionPixelOffset;
        this.f4697w = dimensionPixelOffset;
        this.f4693s = resources.getDimensionPixelSize(R$dimen.mtrl_slider_thumb_radius);
        this.f4698x = resources.getDimensionPixelOffset(R$dimen.mtrl_slider_track_top);
        this.A = resources.getDimensionPixelSize(R$dimen.mtrl_slider_label_padding);
        this.j = new a(this, attributeSet, i7);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.Slider, i7, i10, new int[0]);
        this.E = typedArrayObtainStyledAttributes.getFloat(R$styleable.Slider_android_valueFrom, 0.0f);
        this.F = typedArrayObtainStyledAttributes.getFloat(R$styleable.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.E));
        this.J = typedArrayObtainStyledAttributes.getFloat(R$styleable.Slider_android_stepSize, 0.0f);
        int i11 = R$styleable.Slider_trackColor;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i11);
        int i12 = zHasValue ? i11 : R$styleable.Slider_trackColorInactive;
        i11 = zHasValue ? i11 : R$styleable.Slider_trackColorActive;
        ColorStateList colorStateListE = z7.d.e(context2, typedArrayObtainStyledAttributes, i12);
        setTrackInactiveTintList(colorStateListE == null ? x1.d.q(context2, R$color.material_slider_inactive_track_color) : colorStateListE);
        ColorStateList colorStateListE2 = z7.d.e(context2, typedArrayObtainStyledAttributes, i11);
        setTrackActiveTintList(colorStateListE2 == null ? x1.d.q(context2, R$color.material_slider_active_track_color) : colorStateListE2);
        hVar.l(z7.d.e(context2, typedArrayObtainStyledAttributes, R$styleable.Slider_thumbColor));
        int i13 = R$styleable.Slider_thumbStrokeColor;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            setThumbStrokeColor(z7.d.e(context2, typedArrayObtainStyledAttributes, i13));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(R$styleable.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList colorStateListE3 = z7.d.e(context2, typedArrayObtainStyledAttributes, R$styleable.Slider_haloColor);
        setHaloTintList(colorStateListE3 == null ? x1.d.q(context2, R$color.material_slider_halo_color) : colorStateListE3);
        this.L = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Slider_tickVisible, true);
        int i14 = R$styleable.Slider_tickColor;
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(i14);
        int i15 = zHasValue2 ? i14 : R$styleable.Slider_tickColorInactive;
        i14 = zHasValue2 ? i14 : R$styleable.Slider_tickColorActive;
        ColorStateList colorStateListE4 = z7.d.e(context2, typedArrayObtainStyledAttributes, i15);
        setTickInactiveTintList(colorStateListE4 == null ? x1.d.q(context2, R$color.material_slider_inactive_tick_marks_color) : colorStateListE4);
        ColorStateList colorStateListE5 = z7.d.e(context2, typedArrayObtainStyledAttributes, i14);
        setTickActiveTintList(colorStateListE5 == null ? x1.d.q(context2, R$color.material_slider_active_tick_marks_color) : colorStateListE5);
        setThumbRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Slider_thumbRadius, 0));
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Slider_haloRadius, 0));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(R$styleable.Slider_thumbElevation, 0.0f));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.Slider_trackHeight, 0));
        setLabelBehavior(typedArrayObtainStyledAttributes.getInt(R$styleable.Slider_labelBehavior, 0));
        if (!typedArrayObtainStyledAttributes.getBoolean(R$styleable.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setClickable(true);
        hVar.p();
        this.f4691q = ViewConfiguration.get(context2).getScaledTouchSlop();
        b bVar = new b(this);
        this.f4682g = bVar;
        o0.j(this, bVar);
        this.f4683h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public final void a(Drawable drawable) {
        int i7 = this.f4699y * 2;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, i7, i7);
        } else {
            float fMax = i7 / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    public final int b() {
        int i7 = this.f4698x;
        int i10 = this.f4695u;
        return i7 + ((i10 == 1 || i10 == 3) ? ((b7.b) this.f4685k.get(0)).getIntrinsicHeight() : 0);
    }

    public final ValueAnimator c(boolean z10) {
        int i7 = 2;
        float fFloatValue = z10 ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z10 ? this.f4690p : this.f4689o;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z10 ? 1.0f : 0.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 83L : 117L);
        valueAnimatorOfFloat.setInterpolator(z10 ? c6.a.f2695e : c6.a.f2694c);
        valueAnimatorOfFloat.addUpdateListener(new c7.c(i7, this));
        return valueAnimatorOfFloat;
    }

    public final void d(Canvas canvas, int i7, int i10, float f2, Drawable drawable) {
        canvas.save();
        canvas.translate((this.f4697w + ((int) (n(f2) * i7))) - (drawable.getBounds().width() / 2.0f), i10 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f4682g.d(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.f4675a.setColor(g(this.T));
        this.f4677b.setColor(g(this.S));
        this.f4680e.setColor(g(this.R));
        this.f4681f.setColor(g(this.Q));
        ArrayList arrayList = this.f4685k;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            b7.b bVar = (b7.b) obj;
            if (bVar.isStateful()) {
                bVar.setState(getDrawableState());
            }
        }
        h hVar = this.U;
        if (hVar.isStateful()) {
            hVar.setState(getDrawableState());
        }
        Paint paint = this.d;
        paint.setColor(g(this.P));
        paint.setAlpha(63);
    }

    public final void e() {
        if (this.f4688n) {
            this.f4688n = false;
            ValueAnimator valueAnimatorC = c(false);
            this.f4690p = valueAnimatorC;
            this.f4689o = null;
            valueAnimatorC.addListener(new androidx.appcompat.widget.d(4, this));
            this.f4690p.start();
        }
    }

    public final float[] f() {
        float fFloatValue = ((Float) Collections.max(getValues())).floatValue();
        float fFloatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.G.size() == 1) {
            fFloatValue2 = this.E;
        }
        float fN = n(fFloatValue2);
        float fN2 = n(fFloatValue);
        return j() ? new float[]{fN2, fN} : new float[]{fN, fN2};
    }

    public final int g(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f4682g.f7447h;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public abstract float getValueFrom();

    public abstract float getValueTo();

    public List<Float> getValues() {
        return new ArrayList(this.G);
    }

    public final boolean h() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    public final boolean i(float f2) {
        double dDoubleValue = new BigDecimal(Float.toString(f2)).divide(new BigDecimal(Float.toString(this.J)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final boolean j() {
        WeakHashMap weakHashMap = o0.f6329a;
        return getLayoutDirection() == 1;
    }

    public final void k() {
        if (this.J <= 0.0f) {
            return;
        }
        w();
        int iMin = Math.min((int) (((this.F - this.E) / this.J) + 1.0f), (this.M / (this.f4696v * 2)) + 1);
        float[] fArr = this.K;
        if (fArr == null || fArr.length != iMin * 2) {
            this.K = new float[iMin * 2];
        }
        float f2 = this.M / (iMin - 1);
        for (int i7 = 0; i7 < iMin * 2; i7 += 2) {
            float[] fArr2 = this.K;
            fArr2[i7] = ((i7 / 2) * f2) + this.f4697w;
            fArr2[i7 + 1] = b();
        }
    }

    public final boolean l(int i7) {
        int i10 = this.I;
        long j = ((long) i10) + ((long) i7);
        long size = this.G.size() - 1;
        if (j < 0) {
            j = 0;
        } else if (j > size) {
            j = size;
        }
        int i11 = (int) j;
        this.I = i11;
        if (i11 == i10) {
            return false;
        }
        if (this.H != -1) {
            this.H = i11;
        }
        v();
        postInvalidate();
        return true;
    }

    public final void m(int i7) {
        if (j()) {
            i7 = i7 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i7;
        }
        l(i7);
    }

    public final float n(float f2) {
        float f10 = this.E;
        float f11 = (f2 - f10) / (this.F - f10);
        return j() ? 1.0f - f11 : f11;
    }

    public final void o() {
        Iterator it = this.f4687m.iterator();
        if (it.hasNext()) {
            throw okio.a.e(it);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ArrayList arrayList = this.f4685k;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            b7.b bVar = (b7.b) obj;
            ViewGroup contentView = ViewUtils.getContentView(this);
            if (contentView == null) {
                bVar.getClass();
            } else {
                bVar.getClass();
                int[] iArr = new int[2];
                contentView.getLocationOnScreen(iArr);
                bVar.J = iArr[0];
                contentView.getWindowVisibleDisplayFrame(bVar.D);
                contentView.addOnLayoutChangeListener(bVar.C);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        a8.c cVar = this.f4684i;
        if (cVar != null) {
            removeCallbacks(cVar);
        }
        int i7 = 0;
        this.f4688n = false;
        ArrayList arrayList = this.f4685k;
        int size = arrayList.size();
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            b7.b bVar = (b7.b) obj;
            ViewOverlayImpl contentViewOverlay = ViewUtils.getContentViewOverlay(this);
            if (contentViewOverlay != null) {
                contentViewOverlay.remove(bVar);
                ViewGroup contentView = ViewUtils.getContentView(this);
                if (contentView == null) {
                    bVar.getClass();
                } else {
                    contentView.removeOnLayoutChangeListener(bVar.C);
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i7;
        if (this.O) {
            w();
            k();
        }
        super.onDraw(canvas);
        int iB = b();
        int i10 = this.M;
        float[] fArrF = f();
        int i11 = this.f4697w;
        float f2 = i10;
        float f10 = (fArrF[1] * f2) + i11;
        float f11 = i11 + i10;
        Paint paint = this.f4675a;
        if (f10 < f11) {
            float f12 = iB;
            canvas.drawLine(f10, f12, f11, f12, paint);
        }
        float f13 = this.f4697w;
        int i12 = 0;
        float f14 = (fArrF[0] * f2) + f13;
        if (f14 > f13) {
            float f15 = iB;
            canvas.drawLine(f13, f15, f14, f15, paint);
        }
        if (((Float) Collections.max(getValues())).floatValue() > this.E) {
            int i13 = this.M;
            float[] fArrF2 = f();
            float f16 = this.f4697w;
            float f17 = i13;
            float f18 = (fArrF2[1] * f17) + f16;
            float f19 = (fArrF2[0] * f17) + f16;
            float f20 = iB;
            canvas.drawLine(f19, f20, f18, f20, this.f4677b);
        }
        if (this.L && this.J > 0.0f) {
            float[] fArrF3 = f();
            int iRound = Math.round(fArrF3[0] * ((this.K.length / 2) - 1));
            int iRound2 = Math.round(fArrF3[1] * ((this.K.length / 2) - 1));
            float[] fArr = this.K;
            int i14 = iRound * 2;
            Paint paint2 = this.f4680e;
            canvas.drawPoints(fArr, 0, i14, paint2);
            int i15 = iRound2 * 2;
            canvas.drawPoints(this.K, i14, i15 - i14, this.f4681f);
            float[] fArr2 = this.K;
            canvas.drawPoints(fArr2, i15, fArr2.length - i15, paint2);
        }
        if ((this.D || isFocused() || this.f4695u == 3) && isEnabled()) {
            int i16 = this.M;
            if (!(getBackground() instanceof RippleDrawable)) {
                canvas.drawCircle((int) ((n(((Float) this.G.get(this.I)).floatValue()) * i16) + this.f4697w), iB, this.f4700z, this.d);
            }
            if (this.H == -1 && this.f4695u != 3) {
                e();
            } else if (this.f4695u != 2) {
                if (!this.f4688n) {
                    this.f4688n = true;
                    ValueAnimator valueAnimatorC = c(true);
                    this.f4689o = valueAnimatorC;
                    this.f4690p = null;
                    valueAnimatorC.start();
                }
                ArrayList arrayList = this.f4685k;
                Iterator it = arrayList.iterator();
                for (int i17 = 0; i17 < this.G.size() && it.hasNext(); i17++) {
                    if (i17 != this.I) {
                        q((b7.b) it.next(), ((Float) this.G.get(i17)).floatValue());
                    }
                }
                if (!it.hasNext()) {
                    throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.G.size())));
                }
                q((b7.b) it.next(), ((Float) this.G.get(this.I)).floatValue());
            }
        } else {
            e();
        }
        int i18 = this.M;
        while (i12 < this.G.size()) {
            float fFloatValue = ((Float) this.G.get(i12)).floatValue();
            Drawable drawable = this.V;
            if (drawable != null) {
                i7 = iB;
                d(canvas, i18, i7, fFloatValue, drawable);
            } else {
                i7 = iB;
                if (i12 < this.W.size()) {
                    d(canvas, i18, i7, fFloatValue, (Drawable) this.W.get(i12));
                } else {
                    if (!isEnabled()) {
                        canvas.drawCircle((n(fFloatValue) * i18) + this.f4697w, i7, this.f4699y, this.f4679c);
                    }
                    d(canvas, i18, i7, fFloatValue, this.U);
                }
            }
            i12++;
            iB = i7;
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z10, int i7, Rect rect) {
        super.onFocusChanged(z10, i7, rect);
        b bVar = this.f4682g;
        if (!z10) {
            this.H = -1;
            bVar.a(this.I);
            return;
        }
        if (i7 == 1) {
            l(Integer.MAX_VALUE);
        } else if (i7 == 2) {
            l(Integer.MIN_VALUE);
        } else if (i7 == 17) {
            m(Integer.MAX_VALUE);
        } else if (i7 == 66) {
            m(Integer.MIN_VALUE);
        }
        bVar.o(this.I);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i7, keyEvent);
        }
        if (this.G.size() == 1) {
            this.H = 0;
        }
        Float fValueOf = null;
        Boolean boolValueOf = null;
        if (this.H == -1) {
            if (i7 != 61) {
                if (i7 == 66) {
                    this.H = this.I;
                    postInvalidate();
                    boolValueOf = Boolean.TRUE;
                } else if (i7 == 81) {
                    l(1);
                    boolValueOf = Boolean.TRUE;
                } else if (i7 == 69) {
                    l(-1);
                    boolValueOf = Boolean.TRUE;
                } else if (i7 != 70) {
                    switch (i7) {
                        case 21:
                            m(-1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 22:
                            m(1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 23:
                            this.H = this.I;
                            postInvalidate();
                            boolValueOf = Boolean.TRUE;
                            break;
                    }
                } else {
                    l(1);
                    boolValueOf = Boolean.TRUE;
                }
            } else if (keyEvent.hasNoModifiers()) {
                boolValueOf = Boolean.valueOf(l(1));
            } else {
                boolValueOf = keyEvent.isShiftPressed() ? Boolean.valueOf(l(-1)) : Boolean.FALSE;
            }
            return boolValueOf != null ? boolValueOf.booleanValue() : super.onKeyDown(i7, keyEvent);
        }
        boolean zIsLongPress = this.N | keyEvent.isLongPress();
        this.N = zIsLongPress;
        float fRound = 1.0f;
        if (zIsLongPress) {
            float f2 = this.J;
            fRound = f2 != 0.0f ? f2 : 1.0f;
            float f10 = (this.F - this.E) / fRound;
            float f11 = 20;
            if (f10 > f11) {
                fRound *= Math.round(f10 / f11);
            }
        } else {
            float f12 = this.J;
            if (f12 != 0.0f) {
                fRound = f12;
            }
        }
        if (i7 == 21) {
            if (!j()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i7 == 22) {
            if (j()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i7 == 69) {
            fValueOf = Float.valueOf(-fRound);
        } else if (i7 == 70 || i7 == 81) {
            fValueOf = Float.valueOf(fRound);
        }
        if (fValueOf != null) {
            if (s(fValueOf.floatValue() + ((Float) this.G.get(this.H)).floatValue(), this.H)) {
                v();
                postInvalidate();
            }
            return true;
        }
        if (i7 != 23) {
            if (i7 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return l(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return l(-1);
                }
                return false;
            }
            if (i7 != 66) {
                return super.onKeyDown(i7, keyEvent);
            }
        }
        this.H = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i7, KeyEvent keyEvent) {
        this.N = false;
        return super.onKeyUp(i7, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        int i11 = this.f4694t;
        int i12 = this.f4695u;
        super.onMeasure(i7, View.MeasureSpec.makeMeasureSpec(i11 + ((i12 == 1 || i12 == 3) ? ((b7.b) this.f4685k.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        BaseSlider$SliderState baseSlider$SliderState = (BaseSlider$SliderState) parcelable;
        super.onRestoreInstanceState(baseSlider$SliderState.getSuperState());
        this.E = baseSlider$SliderState.f4661a;
        this.F = baseSlider$SliderState.f4662b;
        r(baseSlider$SliderState.f4663c);
        this.J = baseSlider$SliderState.d;
        if (baseSlider$SliderState.f4664e) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        BaseSlider$SliderState baseSlider$SliderState = new BaseSlider$SliderState(super.onSaveInstanceState());
        baseSlider$SliderState.f4661a = this.E;
        baseSlider$SliderState.f4662b = this.F;
        baseSlider$SliderState.f4663c = new ArrayList(this.G);
        baseSlider$SliderState.d = this.J;
        baseSlider$SliderState.f4664e = hasFocus();
        return baseSlider$SliderState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        this.M = Math.max(i7 - (this.f4697w * 2), 0);
        k();
        v();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            float x5 = motionEvent.getX();
            float f2 = (x5 - this.f4697w) / this.M;
            this.f4676a0 = f2;
            float fMax = Math.max(0.0f, f2);
            this.f4676a0 = fMax;
            this.f4676a0 = Math.min(1.0f, fMax);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                int i7 = this.f4691q;
                if (actionMasked == 1) {
                    this.D = false;
                    MotionEvent motionEvent2 = this.C;
                    if (motionEvent2 != null && motionEvent2.getActionMasked() == 0) {
                        float f10 = i7;
                        if (Math.abs(this.C.getX() - motionEvent.getX()) <= f10 && Math.abs(this.C.getY() - motionEvent.getY()) <= f10 && p()) {
                            o();
                        }
                    }
                    if (this.H != -1) {
                        t();
                        this.H = -1;
                        Iterator it = this.f4687m.iterator();
                        if (it.hasNext()) {
                            throw okio.a.e(it);
                        }
                    }
                    invalidate();
                } else if (actionMasked == 2) {
                    if (!this.D) {
                        if (!h() || Math.abs(x5 - this.B) >= i7) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            o();
                        }
                    }
                    if (p()) {
                        this.D = true;
                        t();
                        v();
                        invalidate();
                    }
                }
            } else {
                this.B = x5;
                if (!h()) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    if (p()) {
                        requestFocus();
                        this.D = true;
                        t();
                        v();
                        invalidate();
                        o();
                    }
                }
            }
            setPressed(this.D);
            this.C = MotionEvent.obtain(motionEvent);
            return true;
        }
        return false;
    }

    public boolean p() {
        if (this.H == -1) {
            float f2 = this.f4676a0;
            if (j()) {
                f2 = 1.0f - f2;
            }
            float f10 = this.F;
            float f11 = this.E;
            float fC = okio.a.c(f10, f11, f2, f11);
            float fN = (n(fC) * this.M) + this.f4697w;
            this.H = 0;
            float fAbs = Math.abs(((Float) this.G.get(0)).floatValue() - fC);
            for (int i7 = 1; i7 < this.G.size(); i7++) {
                float fAbs2 = Math.abs(((Float) this.G.get(i7)).floatValue() - fC);
                float fN2 = (n(((Float) this.G.get(i7)).floatValue()) * this.M) + this.f4697w;
                if (Float.compare(fAbs2, fAbs) > 1) {
                    break;
                }
                boolean z10 = !j() ? fN2 - fN >= 0.0f : fN2 - fN <= 0.0f;
                if (Float.compare(fAbs2, fAbs) < 0) {
                    this.H = i7;
                } else {
                    if (Float.compare(fAbs2, fAbs) != 0) {
                        continue;
                    } else {
                        if (Math.abs(fN2 - fN) < this.f4691q) {
                            this.H = -1;
                            return false;
                        }
                        if (z10) {
                            this.H = i7;
                        }
                    }
                }
                fAbs = fAbs2;
            }
            if (this.H == -1) {
                return false;
            }
        }
        return true;
    }

    public final void q(b7.b bVar, float f2) {
        String str = String.format(((float) ((int) f2)) == f2 ? "%.0f" : "%.2f", Float.valueOf(f2));
        if (!TextUtils.equals(bVar.f2632y, str)) {
            bVar.f2632y = str;
            bVar.B.setTextWidthDirty(true);
            bVar.invalidateSelf();
        }
        int iN = (this.f4697w + ((int) (n(f2) * this.M))) - (bVar.getIntrinsicWidth() / 2);
        int iB = b() - (this.A + this.f4699y);
        bVar.setBounds(iN, iB - bVar.getIntrinsicHeight(), bVar.getIntrinsicWidth() + iN, iB);
        Rect rect = new Rect(bVar.getBounds());
        DescendantOffsetUtils.offsetDescendantRect(ViewUtils.getContentView(this), this, rect);
        bVar.setBounds(rect);
        ViewUtils.getContentViewOverlay(this).add(bVar);
    }

    public final void r(ArrayList arrayList) {
        ViewGroup contentView;
        int resourceId;
        ViewOverlayImpl contentViewOverlay;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.G.size() == arrayList.size() && this.G.equals(arrayList)) {
            return;
        }
        this.G = arrayList;
        this.O = true;
        int i7 = 0;
        this.I = 0;
        v();
        ArrayList arrayList2 = this.f4685k;
        if (arrayList2.size() > this.G.size()) {
            List<b7.b> listSubList = arrayList2.subList(this.G.size(), arrayList2.size());
            for (b7.b bVar : listSubList) {
                WeakHashMap weakHashMap = o0.f6329a;
                if (isAttachedToWindow() && (contentViewOverlay = ViewUtils.getContentViewOverlay(this)) != null) {
                    contentViewOverlay.remove(bVar);
                    ViewGroup contentView2 = ViewUtils.getContentView(this);
                    if (contentView2 == null) {
                        bVar.getClass();
                    } else {
                        contentView2.removeOnLayoutChangeListener(bVar.C);
                    }
                }
            }
            listSubList.clear();
        }
        while (true) {
            t6.e eVar = null;
            if (arrayList2.size() >= this.G.size()) {
                break;
            }
            a aVar = this.j;
            d dVar = (d) aVar.f4670c;
            TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(dVar.getContext(), (AttributeSet) aVar.f4669b, R$styleable.Slider, aVar.f4668a, f4674c0, new int[0]);
            Context context = dVar.getContext();
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Slider_labelStyle, R$style.Widget_MaterialComponents_Tooltip);
            b7.b bVar2 = new b7.b(context, resourceId2);
            TypedArray typedArrayObtainStyledAttributes2 = ThemeEnforcement.obtainStyledAttributes(bVar2.f2633z, null, R$styleable.Tooltip, 0, resourceId2, new int[0]);
            Context context2 = bVar2.f2633z;
            bVar2.I = context2.getResources().getDimensionPixelSize(R$dimen.mtrl_tooltip_arrowSize);
            l lVarF = bVar2.f10065a.f10048a.f();
            lVarF.f10096k = bVar2.v();
            bVar2.setShapeAppearanceModel(lVarF.a());
            CharSequence text = typedArrayObtainStyledAttributes2.getText(R$styleable.Tooltip_android_text);
            boolean zEquals = TextUtils.equals(bVar2.f2632y, text);
            TextDrawableHelper textDrawableHelper = bVar2.B;
            if (!zEquals) {
                bVar2.f2632y = text;
                textDrawableHelper.setTextWidthDirty(true);
                bVar2.invalidateSelf();
            }
            int i10 = R$styleable.Tooltip_android_textAppearance;
            if (typedArrayObtainStyledAttributes2.hasValue(i10) && (resourceId = typedArrayObtainStyledAttributes2.getResourceId(i10, 0)) != 0) {
                eVar = new t6.e(context2, resourceId);
            }
            if (eVar != null) {
                int i11 = R$styleable.Tooltip_android_textColor;
                if (typedArrayObtainStyledAttributes2.hasValue(i11)) {
                    eVar.j = z7.d.e(context2, typedArrayObtainStyledAttributes2, i11);
                }
            }
            textDrawableHelper.setTextAppearance(eVar, context2);
            bVar2.l(ColorStateList.valueOf(typedArrayObtainStyledAttributes2.getColor(R$styleable.Tooltip_backgroundTint, a0.d.c(a0.d.f(b0.A(R$attr.colorOnBackground, context2, b7.b.class.getCanonicalName()), 153), a0.d.f(b0.A(R.attr.colorBackground, context2, b7.b.class.getCanonicalName()), 229)))));
            bVar2.q(ColorStateList.valueOf(b0.A(R$attr.colorSurface, context2, b7.b.class.getCanonicalName())));
            bVar2.E = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.Tooltip_android_padding, 0);
            bVar2.F = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.Tooltip_android_minWidth, 0);
            bVar2.G = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.Tooltip_android_minHeight, 0);
            bVar2.H = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.Tooltip_android_layout_margin, 0);
            typedArrayObtainStyledAttributes2.recycle();
            typedArrayObtainStyledAttributes.recycle();
            arrayList2.add(bVar2);
            WeakHashMap weakHashMap2 = o0.f6329a;
            if (isAttachedToWindow() && (contentView = ViewUtils.getContentView(this)) != null) {
                int[] iArr = new int[2];
                contentView.getLocationOnScreen(iArr);
                bVar2.J = iArr[0];
                contentView.getWindowVisibleDisplayFrame(bVar2.D);
                contentView.addOnLayoutChangeListener(bVar2.C);
            }
        }
        int i12 = arrayList2.size() == 1 ? 0 : 1;
        int size = arrayList2.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList2.get(i13);
            i13++;
            b7.b bVar3 = (b7.b) obj;
            bVar3.f10065a.j = i12;
            bVar3.invalidateSelf();
        }
        ArrayList arrayList3 = this.f4686l;
        int size2 = arrayList3.size();
        while (i7 < size2) {
            Object obj2 = arrayList3.get(i7);
            i7++;
            if (obj2 != null) {
                throw new ClassCastException();
            }
            Iterator it = this.G.iterator();
            if (it.hasNext()) {
                ((Float) it.next()).getClass();
                throw null;
            }
        }
        postInvalidate();
    }

    public final boolean s(float f2, int i7) {
        this.I = i7;
        if (Math.abs(f2 - ((Float) this.G.get(i7)).floatValue()) < 1.0E-4d) {
            return false;
        }
        float minSeparation = getMinSeparation();
        if (this.f4678b0 == 0) {
            if (minSeparation == 0.0f) {
                minSeparation = 0.0f;
            } else {
                float f10 = (minSeparation - this.f4697w) / this.M;
                float f11 = this.E;
                minSeparation = okio.a.c(f11, this.F, f10, f11);
            }
        }
        if (j()) {
            minSeparation = -minSeparation;
        }
        int i10 = i7 + 1;
        int i11 = i7 - 1;
        this.G.set(i7, Float.valueOf(t2.d.e(f2, i11 < 0 ? this.E : minSeparation + ((Float) this.G.get(i11)).floatValue(), i10 >= this.G.size() ? this.F : ((Float) this.G.get(i10)).floatValue() - minSeparation)));
        Iterator it = this.f4686l.iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            ((Float) this.G.get(i7)).getClass();
            throw null;
        }
        AccessibilityManager accessibilityManager = this.f4683h;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return true;
        }
        Runnable runnable = this.f4684i;
        if (runnable == null) {
            this.f4684i = new a8.c(this);
        } else {
            removeCallbacks(runnable);
        }
        a8.c cVar = this.f4684i;
        cVar.f135b = i7;
        postDelayed(cVar, 200L);
        return true;
    }

    public void setActiveThumbIndex(int i7) {
        this.H = i7;
    }

    public void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i7 = 0; i7 < iArr.length; i7++) {
            drawableArr[i7] = getResources().getDrawable(iArr[i7]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setLayerType(z10 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i7) {
        if (i7 < 0 || i7 >= this.G.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.I = i7;
        this.f4682g.o(i7);
        postInvalidate();
    }

    public void setHaloRadius(int i7) {
        if (i7 == this.f4700z) {
            return;
        }
        this.f4700z = i7;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setRadius(this.f4700z);
        } else {
            postInvalidate();
        }
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.P)) {
            return;
        }
        this.P = colorStateList;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        Paint paint = this.d;
        paint.setColor(g(colorStateList));
        paint.setAlpha(63);
        invalidate();
    }

    public abstract void setLabelBehavior(int i7);

    public void setSeparationUnit(int i7) {
        this.f4678b0 = i7;
        this.O = true;
        postInvalidate();
    }

    public void setStepSize(float f2) {
        if (f2 >= 0.0f) {
            if (this.J != f2) {
                this.J = f2;
                this.O = true;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The stepSize(" + f2 + ") must be 0, or a factor of the valueFrom(" + this.E + ")-valueTo(" + this.F + ") range");
    }

    public abstract void setThumbElevation(float f2);

    public void setThumbRadius(int i7) {
        int i10 = 0;
        if (i7 == this.f4699y) {
            return;
        }
        this.f4699y = i7;
        this.f4697w = this.f4692r + Math.max(i7 - this.f4693s, 0);
        WeakHashMap weakHashMap = o0.f6329a;
        if (isLaidOut()) {
            this.M = Math.max(getWidth() - (this.f4697w * 2), 0);
            k();
        }
        h hVar = this.U;
        w6.e eVar = new w6.e(i10);
        w6.e eVar2 = new w6.e(i10);
        w6.e eVar3 = new w6.e(i10);
        w6.e eVar4 = new w6.e(i10);
        float f2 = this.f4699y;
        pa.e eVarH = t2.d.h(0);
        l.b(eVarH);
        l.b(eVarH);
        l.b(eVarH);
        l.b(eVarH);
        w6.a aVar = new w6.a(f2);
        w6.a aVar2 = new w6.a(f2);
        w6.a aVar3 = new w6.a(f2);
        w6.a aVar4 = new w6.a(f2);
        m mVar = new m();
        mVar.f10099a = eVarH;
        mVar.f10100b = eVarH;
        mVar.f10101c = eVarH;
        mVar.d = eVarH;
        mVar.f10102e = aVar;
        mVar.f10103f = aVar2;
        mVar.f10104g = aVar3;
        mVar.f10105h = aVar4;
        mVar.f10106i = eVar;
        mVar.j = eVar2;
        mVar.f10107k = eVar3;
        mVar.f10108l = eVar4;
        hVar.setShapeAppearanceModel(mVar);
        int i11 = this.f4699y * 2;
        hVar.setBounds(0, 0, i11, i11);
        Drawable drawable = this.V;
        if (drawable != null) {
            a(drawable);
        }
        Iterator it = this.W.iterator();
        while (it.hasNext()) {
            a((Drawable) it.next());
        }
        postInvalidate();
    }

    public abstract void setThumbStrokeColor(ColorStateList colorStateList);

    public abstract void setThumbStrokeWidth(float f2);

    public abstract void setTickActiveTintList(ColorStateList colorStateList);

    public abstract void setTickInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackActiveTintList(ColorStateList colorStateList);

    public void setTrackHeight(int i7) {
        if (this.f4696v != i7) {
            this.f4696v = i7;
            this.f4675a.setStrokeWidth(i7);
            this.f4677b.setStrokeWidth(this.f4696v);
            this.f4680e.setStrokeWidth(this.f4696v / 2.0f);
            this.f4681f.setStrokeWidth(this.f4696v / 2.0f);
            postInvalidate();
        }
    }

    public abstract void setTrackInactiveTintList(ColorStateList colorStateList);

    public void setValues(Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        r(arrayList);
    }

    public final void t() {
        double dRound;
        float f2 = this.f4676a0;
        float f10 = this.J;
        if (f10 > 0.0f) {
            int i7 = (int) ((this.F - this.E) / f10);
            dRound = ((double) Math.round(f2 * i7)) / ((double) i7);
        } else {
            dRound = f2;
        }
        if (j()) {
            dRound = 1.0d - dRound;
        }
        float f11 = this.F;
        float f12 = this.E;
        s((float) ((dRound * ((double) (f11 - f12))) + ((double) f12)), this.H);
    }

    public final void u(int i7, Rect rect) {
        int iN = this.f4697w + ((int) (n(getValues().get(i7).floatValue()) * this.M));
        int iB = b();
        int i10 = this.f4699y;
        rect.set(iN - i10, iB - i10, iN + i10, iB + i10);
    }

    public final void v() {
        if (!(getBackground() instanceof RippleDrawable) || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iN = (int) ((n(((Float) this.G.get(this.I)).floatValue()) * this.M) + this.f4697w);
            int iB = b();
            int i7 = this.f4700z;
            b0.a.f(background, iN - i7, iB - i7, iN + i7, iB + i7);
        }
    }

    public final void w() {
        if (this.O) {
            float f2 = this.E;
            float f10 = this.F;
            if (f2 >= f10) {
                throw new IllegalStateException("valueFrom(" + this.E + ") must be smaller than valueTo(" + this.F + ")");
            }
            if (f10 <= f2) {
                throw new IllegalStateException("valueTo(" + this.F + ") must be greater than valueFrom(" + this.E + ")");
            }
            if (this.J > 0.0f && !i(f10 - f2)) {
                throw new IllegalStateException("The stepSize(" + this.J + ") must be 0, or a factor of the valueFrom(" + this.E + ")-valueTo(" + this.F + ") range");
            }
            ArrayList arrayList = this.G;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                Float f11 = (Float) obj;
                if (f11.floatValue() < this.E || f11.floatValue() > this.F) {
                    throw new IllegalStateException("Slider value(" + f11 + ") must be greater or equal to valueFrom(" + this.E + "), and lower or equal to valueTo(" + this.F + ")");
                }
                if (this.J > 0.0f && !i(f11.floatValue() - this.E)) {
                    float f12 = this.E;
                    float f13 = this.J;
                    throw new IllegalStateException("Value(" + f11 + ") must be equal to valueFrom(" + f12 + ") plus a multiple of stepSize(" + f13 + ") when using stepSize(" + f13 + ")");
                }
            }
            float minSeparation = getMinSeparation();
            if (minSeparation < 0.0f) {
                throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal to 0");
            }
            float f14 = this.J;
            if (f14 > 0.0f && minSeparation > 0.0f) {
                if (this.f4678b0 != 1) {
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") cannot be set as a dimension when using stepSize(" + this.J + ")");
                }
                if (minSeparation < f14 || !i(minSeparation)) {
                    float f15 = this.J;
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal and a multiple of stepSize(" + f15 + ") when using stepSize(" + f15 + ")");
                }
            }
            float f16 = this.J;
            if (f16 != 0.0f) {
                if (((int) f16) != f16) {
                    Log.w("d", "Floating point value used for stepSize(" + f16 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f17 = this.E;
                if (((int) f17) != f17) {
                    Log.w("d", "Floating point value used for valueFrom(" + f17 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f18 = this.F;
                if (((int) f18) != f18) {
                    Log.w("d", "Floating point value used for valueTo(" + f18 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
            }
            this.O = false;
        }
    }

    public void setValues(List<Float> list) {
        r(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.V = null;
        this.W = new ArrayList();
        for (Drawable drawable : drawableArr) {
            List list = this.W;
            Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
            a(drawableNewDrawable);
            list.add(drawableNewDrawable);
        }
        postInvalidate();
    }
}
