package com.google.android.material.slider;

import a2.y;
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
import androidx.core.view.f0;
import androidx.core.view.h0;
import androidx.core.view.t0;
import c2.e;
import com.allawn.cryptography.util.cbor.CborTagType;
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
import i6.h;
import i6.l;
import i6.m;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import r.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int f5689i0 = R$style.Widget_MaterialComponents_Slider;
    public int A;
    public int B;
    public int C;
    public final int D;
    public int E;
    public int F;
    public final int G;
    public float H;
    public MotionEvent I;
    public boolean J;
    public float K;
    public float L;
    public ArrayList M;
    public int N;
    public int O;
    public float P;
    public float[] Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public ColorStateList V;
    public ColorStateList W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f5690a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f5691a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f5692b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ColorStateList f5693b0;
    public final Paint c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ColorStateList f5694c0;
    public final Paint d;
    public final h d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f5695e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Drawable f5696e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f5697f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public List f5698f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a3.a f5699g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f5700g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f5701h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f5702h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.emoji2.text.h f5703i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f5704j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f5705p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f5706r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f5707s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5708t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ValueAnimator f5709u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ValueAnimator f5710v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f5711w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f5712y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f5713z;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, AttributeSet attributeSet, int i9) {
        int i10 = f5689i0;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        this.f5705p = new ArrayList();
        this.f5706r = new ArrayList();
        this.f5707s = new ArrayList();
        this.f5708t = false;
        this.J = false;
        this.M = new ArrayList();
        this.N = -1;
        this.O = -1;
        this.P = 0.0f;
        this.R = true;
        this.T = false;
        h hVar = new h();
        this.d0 = hVar;
        this.f5698f0 = Collections.emptyList();
        this.f5702h0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f5690a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = new Paint();
        this.f5692b = paint2;
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint(1);
        this.c = paint3;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.d = paint4;
        paint4.setStyle(style2);
        Paint paint5 = new Paint();
        this.f5695e = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.f5697f = paint6;
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.f5713z = resources.getDimensionPixelSize(R$dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_slider_track_side_padding);
        this.x = dimensionPixelOffset;
        this.C = dimensionPixelOffset;
        this.f5712y = resources.getDimensionPixelSize(R$dimen.mtrl_slider_thumb_radius);
        this.D = resources.getDimensionPixelOffset(R$dimen.mtrl_slider_track_top);
        this.G = resources.getDimensionPixelSize(R$dimen.mtrl_slider_label_padding);
        this.f5704j = new e(this, attributeSet, i9);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.Slider, i9, i10, new int[0]);
        this.K = typedArrayObtainStyledAttributes.getFloat(R$styleable.Slider_android_valueFrom, 0.0f);
        this.L = typedArrayObtainStyledAttributes.getFloat(R$styleable.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.K));
        this.P = typedArrayObtainStyledAttributes.getFloat(R$styleable.Slider_android_stepSize, 0.0f);
        int i11 = R$styleable.Slider_trackColor;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i11);
        int i12 = zHasValue ? i11 : R$styleable.Slider_trackColorInactive;
        i11 = zHasValue ? i11 : R$styleable.Slider_trackColorActive;
        ColorStateList colorStateListP = hg.c.p(context2, typedArrayObtainStyledAttributes, i12);
        setTrackInactiveTintList(colorStateListP == null ? g.c(R$color.material_slider_inactive_track_color, context2) : colorStateListP);
        ColorStateList colorStateListP2 = hg.c.p(context2, typedArrayObtainStyledAttributes, i11);
        setTrackActiveTintList(colorStateListP2 == null ? g.c(R$color.material_slider_active_track_color, context2) : colorStateListP2);
        hVar.m(hg.c.p(context2, typedArrayObtainStyledAttributes, R$styleable.Slider_thumbColor));
        int i13 = R$styleable.Slider_thumbStrokeColor;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            setThumbStrokeColor(hg.c.p(context2, typedArrayObtainStyledAttributes, i13));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(R$styleable.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList colorStateListP3 = hg.c.p(context2, typedArrayObtainStyledAttributes, R$styleable.Slider_haloColor);
        setHaloTintList(colorStateListP3 == null ? g.c(R$color.material_slider_halo_color, context2) : colorStateListP3);
        this.R = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Slider_tickVisible, true);
        int i14 = R$styleable.Slider_tickColor;
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(i14);
        int i15 = zHasValue2 ? i14 : R$styleable.Slider_tickColorInactive;
        i14 = zHasValue2 ? i14 : R$styleable.Slider_tickColorActive;
        ColorStateList colorStateListP4 = hg.c.p(context2, typedArrayObtainStyledAttributes, i15);
        setTickInactiveTintList(colorStateListP4 == null ? g.c(R$color.material_slider_inactive_tick_marks_color, context2) : colorStateListP4);
        ColorStateList colorStateListP5 = hg.c.p(context2, typedArrayObtainStyledAttributes, i14);
        setTickActiveTintList(colorStateListP5 == null ? g.c(R$color.material_slider_active_tick_marks_color, context2) : colorStateListP5);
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
        hVar.q();
        this.f5711w = ViewConfiguration.get(context2).getScaledTouchSlop();
        a3.a aVar = new a3.a(this);
        this.f5699g = aVar;
        t0.j(this, aVar);
        this.f5701h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public final void a(Drawable drawable) {
        int i9 = this.E * 2;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, i9, i9);
        } else {
            float fMax = i9 / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    public final int b() {
        int i9 = this.D;
        int i10 = this.A;
        return i9 + ((i10 == 1 || i10 == 3) ? ((n6.a) this.f5705p.get(0)).getIntrinsicHeight() : 0);
    }

    public final ValueAnimator c(boolean z10) {
        int i9 = 2;
        float fFloatValue = z10 ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z10 ? this.f5710v : this.f5709u;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z10 ? 1.0f : 0.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 83L : 117L);
        valueAnimatorOfFloat.setInterpolator(z10 ? n5.a.f11832e : n5.a.c);
        valueAnimatorOfFloat.addUpdateListener(new a2.d(this, i9));
        return valueAnimatorOfFloat;
    }

    public final void d(Canvas canvas, int i9, int i10, float f3, Drawable drawable) {
        canvas.save();
        canvas.translate((this.C + ((int) (n(f3) * i9))) - (drawable.getBounds().width() / 2.0f), i10 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f5699g.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.f5690a.setColor(g(this.f5694c0));
        this.f5692b.setColor(g(this.f5693b0));
        this.f5695e.setColor(g(this.f5691a0));
        this.f5697f.setColor(g(this.W));
        for (n6.a aVar : this.f5705p) {
            if (aVar.isStateful()) {
                aVar.setState(getDrawableState());
            }
        }
        h hVar = this.d0;
        if (hVar.isStateful()) {
            hVar.setState(getDrawableState());
        }
        Paint paint = this.d;
        paint.setColor(g(this.V));
        paint.setAlpha(63);
    }

    public final void e() {
        if (this.f5708t) {
            this.f5708t = false;
            ValueAnimator valueAnimatorC = c(false);
            this.f5710v = valueAnimatorC;
            this.f5709u = null;
            valueAnimatorC.addListener(new y(this, 4));
            this.f5710v.start();
        }
    }

    public final float[] f() {
        float fFloatValue = ((Float) Collections.max(getValues())).floatValue();
        float fFloatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.M.size() == 1) {
            fFloatValue2 = this.K;
        }
        float fN = n(fFloatValue2);
        float fN2 = n(fFloatValue);
        return j() ? new float[]{fN2, fN} : new float[]{fN, fN2};
    }

    public final int g(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f5699g.getAccessibilityFocusedVirtualViewId();
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public abstract float getValueFrom();

    public abstract float getValueTo();

    public List<Float> getValues() {
        return new ArrayList(this.M);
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

    public final boolean i(float f3) {
        double dDoubleValue = new BigDecimal(Float.toString(f3)).divide(new BigDecimal(Float.toString(this.P)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final boolean j() {
        WeakHashMap weakHashMap = t0.f1408a;
        return f0.d(this) == 1;
    }

    public final void k() {
        if (this.P <= 0.0f) {
            return;
        }
        w();
        int iMin = Math.min((int) (((this.L - this.K) / this.P) + 1.0f), (this.S / (this.B * 2)) + 1);
        float[] fArr = this.Q;
        if (fArr == null || fArr.length != iMin * 2) {
            this.Q = new float[iMin * 2];
        }
        float f3 = this.S / (iMin - 1);
        for (int i9 = 0; i9 < iMin * 2; i9 += 2) {
            float[] fArr2 = this.Q;
            fArr2[i9] = ((i9 / 2) * f3) + this.C;
            fArr2[i9 + 1] = b();
        }
    }

    public final boolean l(int i9) {
        int i10 = this.O;
        long j2 = ((long) i10) + ((long) i9);
        long size = this.M.size() - 1;
        if (j2 < 0) {
            j2 = 0;
        } else if (j2 > size) {
            j2 = size;
        }
        int i11 = (int) j2;
        this.O = i11;
        if (i11 == i10) {
            return false;
        }
        if (this.N != -1) {
            this.N = i11;
        }
        v();
        postInvalidate();
        return true;
    }

    public final void m(int i9) {
        if (j()) {
            i9 = i9 == Integer.MIN_VALUE ? CborTagType.MAX_VALUE : -i9;
        }
        l(i9);
    }

    public final float n(float f3) {
        float f10 = this.K;
        float f11 = (f3 - f10) / (this.L - f10);
        return j() ? 1.0f - f11 : f11;
    }

    public final void o() {
        Iterator it = this.f5707s.iterator();
        if (it.hasNext()) {
            throw androidx.view.e.e(it);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (n6.a aVar : this.f5705p) {
            ViewGroup contentView = ViewUtils.getContentView(this);
            if (contentView == null) {
                aVar.getClass();
            } else {
                aVar.getClass();
                int[] iArr = new int[2];
                contentView.getLocationOnScreen(iArr);
                aVar.P = iArr[0];
                contentView.getWindowVisibleDisplayFrame(aVar.J);
                contentView.addOnLayoutChangeListener(aVar.I);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        androidx.emoji2.text.h hVar = this.f5703i;
        if (hVar != null) {
            removeCallbacks(hVar);
        }
        this.f5708t = false;
        for (n6.a aVar : this.f5705p) {
            ViewOverlayImpl contentViewOverlay = ViewUtils.getContentViewOverlay(this);
            if (contentViewOverlay != null) {
                contentViewOverlay.remove(aVar);
                ViewGroup contentView = ViewUtils.getContentView(this);
                if (contentView == null) {
                    aVar.getClass();
                } else {
                    contentView.removeOnLayoutChangeListener(aVar.I);
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.U) {
            w();
            k();
        }
        super.onDraw(canvas);
        int iB = b();
        int i9 = this.S;
        float[] fArrF = f();
        int i10 = this.C;
        float f3 = i9;
        float f10 = i10 + (fArrF[1] * f3);
        float f11 = i10 + i9;
        Paint paint = this.f5690a;
        if (f10 < f11) {
            float f12 = iB;
            canvas.drawLine(f10, f12, f11, f12, paint);
        }
        float f13 = this.C;
        float f14 = (fArrF[0] * f3) + f13;
        if (f14 > f13) {
            float f15 = iB;
            canvas.drawLine(f13, f15, f14, f15, paint);
        }
        if (((Float) Collections.max(getValues())).floatValue() > this.K) {
            int i11 = this.S;
            float[] fArrF2 = f();
            float f16 = this.C;
            float f17 = i11;
            float f18 = iB;
            canvas.drawLine((fArrF2[0] * f17) + f16, f18, (fArrF2[1] * f17) + f16, f18, this.f5692b);
        }
        if (this.R && this.P > 0.0f) {
            float[] fArrF3 = f();
            int iRound = Math.round(fArrF3[0] * ((this.Q.length / 2) - 1));
            int iRound2 = Math.round(fArrF3[1] * ((this.Q.length / 2) - 1));
            float[] fArr = this.Q;
            int i12 = iRound * 2;
            Paint paint2 = this.f5695e;
            canvas.drawPoints(fArr, 0, i12, paint2);
            int i13 = iRound2 * 2;
            canvas.drawPoints(this.Q, i12, i13 - i12, this.f5697f);
            float[] fArr2 = this.Q;
            canvas.drawPoints(fArr2, i13, fArr2.length - i13, paint2);
        }
        if ((this.J || isFocused() || this.A == 3) && isEnabled()) {
            int i14 = this.S;
            if (!(getBackground() instanceof RippleDrawable)) {
                canvas.drawCircle((int) ((n(((Float) this.M.get(this.O)).floatValue()) * i14) + this.C), iB, this.F, this.d);
            }
            if (this.N == -1 && this.A != 3) {
                e();
            } else if (this.A != 2) {
                if (!this.f5708t) {
                    this.f5708t = true;
                    ValueAnimator valueAnimatorC = c(true);
                    this.f5709u = valueAnimatorC;
                    this.f5710v = null;
                    valueAnimatorC.start();
                }
                ArrayList arrayList = this.f5705p;
                Iterator it = arrayList.iterator();
                for (int i15 = 0; i15 < this.M.size() && it.hasNext(); i15++) {
                    if (i15 != this.O) {
                        q((n6.a) it.next(), ((Float) this.M.get(i15)).floatValue());
                    }
                }
                if (!it.hasNext()) {
                    throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.M.size())));
                }
                q((n6.a) it.next(), ((Float) this.M.get(this.O)).floatValue());
            }
        } else {
            e();
        }
        int i16 = this.S;
        for (int i17 = 0; i17 < this.M.size(); i17++) {
            float fFloatValue = ((Float) this.M.get(i17)).floatValue();
            Drawable drawable = this.f5696e0;
            if (drawable != null) {
                d(canvas, i16, iB, fFloatValue, drawable);
            } else if (i17 < this.f5698f0.size()) {
                d(canvas, i16, iB, fFloatValue, (Drawable) this.f5698f0.get(i17));
            } else {
                if (!isEnabled()) {
                    canvas.drawCircle((n(fFloatValue) * i16) + this.C, iB, this.E, this.c);
                }
                d(canvas, i16, iB, fFloatValue, this.d0);
            }
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z10, int i9, Rect rect) {
        super.onFocusChanged(z10, i9, rect);
        a3.a aVar = this.f5699g;
        if (!z10) {
            this.N = -1;
            aVar.clearKeyboardFocusForVirtualView(this.O);
            return;
        }
        if (i9 == 1) {
            l(CborTagType.MAX_VALUE);
        } else if (i9 == 2) {
            l(Integer.MIN_VALUE);
        } else if (i9 == 17) {
            m(CborTagType.MAX_VALUE);
        } else if (i9 == 66) {
            m(Integer.MIN_VALUE);
        }
        aVar.requestKeyboardFocusForVirtualView(this.O);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i9, keyEvent);
        }
        if (this.M.size() == 1) {
            this.N = 0;
        }
        Float fValueOf = null;
        Boolean boolValueOf = null;
        if (this.N == -1) {
            if (i9 != 61) {
                if (i9 == 66) {
                    this.N = this.O;
                    postInvalidate();
                    boolValueOf = Boolean.TRUE;
                } else if (i9 == 81) {
                    l(1);
                    boolValueOf = Boolean.TRUE;
                } else if (i9 == 69) {
                    l(-1);
                    boolValueOf = Boolean.TRUE;
                } else if (i9 != 70) {
                    switch (i9) {
                        case 21:
                            m(-1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 22:
                            m(1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 23:
                            this.N = this.O;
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
            return boolValueOf != null ? boolValueOf.booleanValue() : super.onKeyDown(i9, keyEvent);
        }
        boolean zIsLongPress = this.T | keyEvent.isLongPress();
        this.T = zIsLongPress;
        float fRound = 1.0f;
        if (zIsLongPress) {
            float f3 = this.P;
            fRound = f3 != 0.0f ? f3 : 1.0f;
            float f10 = (this.L - this.K) / fRound;
            float f11 = 20;
            if (f10 > f11) {
                fRound *= Math.round(f10 / f11);
            }
        } else {
            float f12 = this.P;
            if (f12 != 0.0f) {
                fRound = f12;
            }
        }
        if (i9 == 21) {
            if (!j()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i9 == 22) {
            if (j()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i9 == 69) {
            fValueOf = Float.valueOf(-fRound);
        } else if (i9 == 70 || i9 == 81) {
            fValueOf = Float.valueOf(fRound);
        }
        if (fValueOf != null) {
            if (s(fValueOf.floatValue() + ((Float) this.M.get(this.N)).floatValue(), this.N)) {
                v();
                postInvalidate();
            }
            return true;
        }
        if (i9 != 23) {
            if (i9 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return l(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return l(-1);
                }
                return false;
            }
            if (i9 != 66) {
                return super.onKeyDown(i9, keyEvent);
            }
        }
        this.N = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i9, KeyEvent keyEvent) {
        this.T = false;
        return super.onKeyUp(i9, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        int i11 = this.f5713z;
        int i12 = this.A;
        super.onMeasure(i9, View.MeasureSpec.makeMeasureSpec(i11 + ((i12 == 1 || i12 == 3) ? ((n6.a) this.f5705p.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        BaseSlider$SliderState baseSlider$SliderState = (BaseSlider$SliderState) parcelable;
        super.onRestoreInstanceState(baseSlider$SliderState.getSuperState());
        this.K = baseSlider$SliderState.f5682a;
        this.L = baseSlider$SliderState.f5683b;
        r(baseSlider$SliderState.c);
        this.P = baseSlider$SliderState.d;
        if (baseSlider$SliderState.f5684e) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        BaseSlider$SliderState baseSlider$SliderState = new BaseSlider$SliderState(super.onSaveInstanceState());
        baseSlider$SliderState.f5682a = this.K;
        baseSlider$SliderState.f5683b = this.L;
        baseSlider$SliderState.c = new ArrayList(this.M);
        baseSlider$SliderState.d = this.P;
        baseSlider$SliderState.f5684e = hasFocus();
        return baseSlider$SliderState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        this.S = Math.max(i9 - (this.C * 2), 0);
        k();
        v();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float f3 = (x - this.C) / this.S;
        this.f5700g0 = f3;
        float fMax = Math.max(0.0f, f3);
        this.f5700g0 = fMax;
        this.f5700g0 = Math.min(1.0f, fMax);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            int i9 = this.f5711w;
            if (actionMasked == 1) {
                this.J = false;
                MotionEvent motionEvent2 = this.I;
                if (motionEvent2 != null && motionEvent2.getActionMasked() == 0) {
                    float f10 = i9;
                    if (Math.abs(this.I.getX() - motionEvent.getX()) <= f10 && Math.abs(this.I.getY() - motionEvent.getY()) <= f10 && p()) {
                        o();
                    }
                }
                if (this.N != -1) {
                    t();
                    this.N = -1;
                    Iterator it = this.f5707s.iterator();
                    if (it.hasNext()) {
                        throw androidx.view.e.e(it);
                    }
                }
                invalidate();
            } else if (actionMasked == 2) {
                if (!this.J) {
                    if (h() && Math.abs(x - this.H) < i9) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    o();
                }
                if (p()) {
                    this.J = true;
                    t();
                    v();
                    invalidate();
                }
            }
        } else {
            this.H = x;
            if (!h()) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (p()) {
                    requestFocus();
                    this.J = true;
                    t();
                    v();
                    invalidate();
                    o();
                }
            }
        }
        setPressed(this.J);
        this.I = MotionEvent.obtain(motionEvent);
        return true;
    }

    public boolean p() {
        if (this.N != -1) {
            return true;
        }
        float f3 = this.f5700g0;
        if (j()) {
            f3 = 1.0f - f3;
        }
        float f10 = this.L;
        float f11 = this.K;
        float fA = androidx.view.e.a(f10, f11, f3, f11);
        float fN = (n(fA) * this.S) + this.C;
        this.N = 0;
        float fAbs = Math.abs(((Float) this.M.get(0)).floatValue() - fA);
        for (int i9 = 1; i9 < this.M.size(); i9++) {
            float fAbs2 = Math.abs(((Float) this.M.get(i9)).floatValue() - fA);
            float fN2 = (n(((Float) this.M.get(i9)).floatValue()) * this.S) + this.C;
            if (Float.compare(fAbs2, fAbs) > 1) {
                break;
            }
            boolean z10 = !j() ? fN2 - fN >= 0.0f : fN2 - fN <= 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.N = i9;
            } else {
                if (Float.compare(fAbs2, fAbs) != 0) {
                    continue;
                } else {
                    if (Math.abs(fN2 - fN) < this.f5711w) {
                        this.N = -1;
                        return false;
                    }
                    if (z10) {
                        this.N = i9;
                    }
                }
            }
            fAbs = fAbs2;
        }
        return this.N != -1;
    }

    public final void q(n6.a aVar, float f3) {
        String str = String.format(((float) ((int) f3)) == f3 ? "%.0f" : "%.2f", Float.valueOf(f3));
        if (!TextUtils.equals(aVar.E, str)) {
            aVar.E = str;
            aVar.H.setTextWidthDirty(true);
            aVar.invalidateSelf();
        }
        int iN = (this.C + ((int) (n(f3) * this.S))) - (aVar.getIntrinsicWidth() / 2);
        int iB = b() - (this.G + this.E);
        aVar.setBounds(iN, iB - aVar.getIntrinsicHeight(), aVar.getIntrinsicWidth() + iN, iB);
        Rect rect = new Rect(aVar.getBounds());
        DescendantOffsetUtils.offsetDescendantRect(ViewUtils.getContentView(this), this, rect);
        aVar.setBounds(rect);
        ViewUtils.getContentViewOverlay(this).add(aVar);
    }

    public final void r(ArrayList arrayList) {
        ViewGroup contentView;
        int resourceId;
        ViewOverlayImpl contentViewOverlay;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.M.size() == arrayList.size() && this.M.equals(arrayList)) {
            return;
        }
        this.M = arrayList;
        this.U = true;
        this.O = 0;
        v();
        ArrayList<n6.a> arrayList2 = this.f5705p;
        if (arrayList2.size() > this.M.size()) {
            List<n6.a> listSubList = arrayList2.subList(this.M.size(), arrayList2.size());
            for (n6.a aVar : listSubList) {
                WeakHashMap weakHashMap = t0.f1408a;
                if (h0.b(this) && (contentViewOverlay = ViewUtils.getContentViewOverlay(this)) != null) {
                    contentViewOverlay.remove(aVar);
                    ViewGroup contentView2 = ViewUtils.getContentView(this);
                    if (contentView2 == null) {
                        aVar.getClass();
                    } else {
                        contentView2.removeOnLayoutChangeListener(aVar.I);
                    }
                }
            }
            listSubList.clear();
        }
        while (true) {
            f6.e eVar = null;
            if (arrayList2.size() >= this.M.size()) {
                break;
            }
            e eVar2 = this.f5704j;
            b bVar = (b) eVar2.d;
            TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(bVar.getContext(), (AttributeSet) eVar2.c, R$styleable.Slider, eVar2.f2714b, f5689i0, new int[0]);
            Context context = bVar.getContext();
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.Slider_labelStyle, R$style.Widget_MaterialComponents_Tooltip);
            n6.a aVar2 = new n6.a(context, resourceId2);
            TypedArray typedArrayObtainStyledAttributes2 = ThemeEnforcement.obtainStyledAttributes(aVar2.F, null, R$styleable.Tooltip, 0, resourceId2, new int[0]);
            Context context2 = aVar2.F;
            aVar2.O = context2.getResources().getDimensionPixelSize(R$dimen.mtrl_tooltip_arrowSize);
            l lVarF = aVar2.f9808a.f9792a.f();
            lVarF.f9836k = aVar2.w();
            aVar2.setShapeAppearanceModel(lVarF.a());
            CharSequence text = typedArrayObtainStyledAttributes2.getText(R$styleable.Tooltip_android_text);
            boolean zEquals = TextUtils.equals(aVar2.E, text);
            TextDrawableHelper textDrawableHelper = aVar2.H;
            if (!zEquals) {
                aVar2.E = text;
                textDrawableHelper.setTextWidthDirty(true);
                aVar2.invalidateSelf();
            }
            int i9 = R$styleable.Tooltip_android_textAppearance;
            if (typedArrayObtainStyledAttributes2.hasValue(i9) && (resourceId = typedArrayObtainStyledAttributes2.getResourceId(i9, 0)) != 0) {
                eVar = new f6.e(context2, resourceId);
            }
            if (eVar != null) {
                int i10 = R$styleable.Tooltip_android_textColor;
                if (typedArrayObtainStyledAttributes2.hasValue(i10)) {
                    eVar.f8854j = hg.c.p(context2, typedArrayObtainStyledAttributes2, i10);
                }
            }
            textDrawableHelper.setTextAppearance(eVar, context2);
            aVar2.m(ColorStateList.valueOf(typedArrayObtainStyledAttributes2.getColor(R$styleable.Tooltip_backgroundTint, u.a.c(u.a.f(e9.a.V(context2, R$attr.colorOnBackground, n6.a.class.getCanonicalName()), 153), u.a.f(e9.a.V(context2, R.attr.colorBackground, n6.a.class.getCanonicalName()), 229)))));
            aVar2.r(ColorStateList.valueOf(e9.a.V(context2, R$attr.colorSurface, n6.a.class.getCanonicalName())));
            aVar2.K = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.Tooltip_android_padding, 0);
            aVar2.L = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.Tooltip_android_minWidth, 0);
            aVar2.M = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.Tooltip_android_minHeight, 0);
            aVar2.N = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.Tooltip_android_layout_margin, 0);
            typedArrayObtainStyledAttributes2.recycle();
            typedArrayObtainStyledAttributes.recycle();
            arrayList2.add(aVar2);
            WeakHashMap weakHashMap2 = t0.f1408a;
            if (h0.b(this) && (contentView = ViewUtils.getContentView(this)) != null) {
                int[] iArr = new int[2];
                contentView.getLocationOnScreen(iArr);
                aVar2.P = iArr[0];
                contentView.getWindowVisibleDisplayFrame(aVar2.J);
                contentView.addOnLayoutChangeListener(aVar2.I);
            }
        }
        int i11 = arrayList2.size() == 1 ? 0 : 1;
        for (n6.a aVar3 : arrayList2) {
            aVar3.f9808a.f9799j = i11;
            aVar3.invalidateSelf();
        }
        Iterator it = this.f5706r.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            Iterator it2 = this.M.iterator();
            if (it2.hasNext()) {
                ((Float) it2.next()).getClass();
                throw null;
            }
        }
        postInvalidate();
    }

    public final boolean s(float f3, int i9) {
        this.O = i9;
        if (Math.abs(f3 - ((Float) this.M.get(i9)).floatValue()) < 1.0E-4d) {
            return false;
        }
        float minSeparation = getMinSeparation();
        if (this.f5702h0 == 0) {
            if (minSeparation == 0.0f) {
                minSeparation = 0.0f;
            } else {
                float f10 = (minSeparation - this.C) / this.S;
                float f11 = this.K;
                minSeparation = androidx.view.e.a(f11, this.L, f10, f11);
            }
        }
        if (j()) {
            minSeparation = -minSeparation;
        }
        int i10 = i9 + 1;
        int i11 = i9 - 1;
        this.M.set(i9, Float.valueOf(o9.e.h(f3, i11 < 0 ? this.K : minSeparation + ((Float) this.M.get(i11)).floatValue(), i10 >= this.M.size() ? this.L : ((Float) this.M.get(i10)).floatValue() - minSeparation)));
        Iterator it = this.f5706r.iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            ((Float) this.M.get(i9)).getClass();
            throw null;
        }
        AccessibilityManager accessibilityManager = this.f5701h;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return true;
        }
        Runnable runnable = this.f5703i;
        if (runnable == null) {
            this.f5703i = new androidx.emoji2.text.h(this);
        } else {
            removeCallbacks(runnable);
        }
        androidx.emoji2.text.h hVar = this.f5703i;
        hVar.f1556b = i9;
        postDelayed(hVar, 200L);
        return true;
    }

    public void setActiveThumbIndex(int i9) {
        this.N = i9;
    }

    public void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i9 = 0; i9 < iArr.length; i9++) {
            drawableArr[i9] = getResources().getDrawable(iArr[i9]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setLayerType(z10 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i9) {
        if (i9 < 0 || i9 >= this.M.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.O = i9;
        this.f5699g.requestKeyboardFocusForVirtualView(i9);
        postInvalidate();
    }

    public void setHaloRadius(int i9) {
        if (i9 == this.F) {
            return;
        }
        this.F = i9;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setRadius(this.F);
        } else {
            postInvalidate();
        }
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.V)) {
            return;
        }
        this.V = colorStateList;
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

    public abstract void setLabelBehavior(int i9);

    public void setSeparationUnit(int i9) {
        this.f5702h0 = i9;
        this.U = true;
        postInvalidate();
    }

    public void setStepSize(float f3) {
        if (f3 >= 0.0f) {
            if (this.P != f3) {
                this.P = f3;
                this.U = true;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The stepSize(" + f3 + ") must be 0, or a factor of the valueFrom(" + this.K + ")-valueTo(" + this.L + ") range");
    }

    public abstract void setThumbElevation(float f3);

    public void setThumbRadius(int i9) {
        int i10 = 0;
        if (i9 == this.E) {
            return;
        }
        this.E = i9;
        this.C = this.x + Math.max(i9 - this.f5712y, 0);
        WeakHashMap weakHashMap = t0.f1408a;
        if (h0.c(this)) {
            this.S = Math.max(getWidth() - (this.C * 2), 0);
            k();
        }
        h hVar = this.d0;
        i6.e eVar = new i6.e(i10);
        i6.e eVar2 = new i6.e(i10);
        i6.e eVar3 = new i6.e(i10);
        i6.e eVar4 = new i6.e(i10);
        float f3 = this.E;
        v6.a aVarN = a.a.n(0);
        l.b(aVarN);
        l.b(aVarN);
        l.b(aVarN);
        l.b(aVarN);
        i6.a aVar = new i6.a(f3);
        i6.a aVar2 = new i6.a(f3);
        i6.a aVar3 = new i6.a(f3);
        i6.a aVar4 = new i6.a(f3);
        m mVar = new m();
        mVar.f9839a = aVarN;
        mVar.f9840b = aVarN;
        mVar.c = aVarN;
        mVar.d = aVarN;
        mVar.f9841e = aVar;
        mVar.f9842f = aVar2;
        mVar.f9843g = aVar3;
        mVar.f9844h = aVar4;
        mVar.f9845i = eVar;
        mVar.f9846j = eVar2;
        mVar.f9847k = eVar3;
        mVar.f9848l = eVar4;
        hVar.setShapeAppearanceModel(mVar);
        int i11 = this.E * 2;
        hVar.setBounds(0, 0, i11, i11);
        Drawable drawable = this.f5696e0;
        if (drawable != null) {
            a(drawable);
        }
        Iterator it = this.f5698f0.iterator();
        while (it.hasNext()) {
            a((Drawable) it.next());
        }
        postInvalidate();
    }

    public abstract void setThumbStrokeColor(ColorStateList colorStateList);

    public abstract void setThumbStrokeWidth(float f3);

    public abstract void setTickActiveTintList(ColorStateList colorStateList);

    public abstract void setTickInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackActiveTintList(ColorStateList colorStateList);

    public void setTrackHeight(int i9) {
        if (this.B != i9) {
            this.B = i9;
            this.f5690a.setStrokeWidth(i9);
            this.f5692b.setStrokeWidth(this.B);
            this.f5695e.setStrokeWidth(this.B / 2.0f);
            this.f5697f.setStrokeWidth(this.B / 2.0f);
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
        float f3 = this.f5700g0;
        float f10 = this.P;
        if (f10 > 0.0f) {
            int i9 = (int) ((this.L - this.K) / f10);
            dRound = ((double) Math.round(f3 * i9)) / ((double) i9);
        } else {
            dRound = f3;
        }
        if (j()) {
            dRound = 1.0d - dRound;
        }
        float f11 = this.L;
        float f12 = this.K;
        s((float) ((dRound * ((double) (f11 - f12))) + ((double) f12)), this.N);
    }

    public final void u(int i9, Rect rect) {
        int iN = this.C + ((int) (n(getValues().get(i9).floatValue()) * this.S));
        int iB = b();
        int i10 = this.E;
        rect.set(iN - i10, iB - i10, iN + i10, iB + i10);
    }

    public final void v() {
        if (!(getBackground() instanceof RippleDrawable) || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iN = (int) ((n(((Float) this.M.get(this.O)).floatValue()) * this.S) + this.C);
            int iB = b();
            int i9 = this.F;
            v.b.f(background, iN - i9, iB - i9, iN + i9, iB + i9);
        }
    }

    public final void w() {
        if (this.U) {
            float f3 = this.K;
            float f10 = this.L;
            if (f3 >= f10) {
                throw new IllegalStateException("valueFrom(" + this.K + ") must be smaller than valueTo(" + this.L + ")");
            }
            if (f10 <= f3) {
                throw new IllegalStateException("valueTo(" + this.L + ") must be greater than valueFrom(" + this.K + ")");
            }
            if (this.P > 0.0f && !i(f10 - f3)) {
                throw new IllegalStateException("The stepSize(" + this.P + ") must be 0, or a factor of the valueFrom(" + this.K + ")-valueTo(" + this.L + ") range");
            }
            for (Float f11 : this.M) {
                if (f11.floatValue() < this.K || f11.floatValue() > this.L) {
                    throw new IllegalStateException("Slider value(" + f11 + ") must be greater or equal to valueFrom(" + this.K + "), and lower or equal to valueTo(" + this.L + ")");
                }
                if (this.P > 0.0f && !i(f11.floatValue() - this.K)) {
                    float f12 = this.K;
                    float f13 = this.P;
                    throw new IllegalStateException("Value(" + f11 + ") must be equal to valueFrom(" + f12 + ") plus a multiple of stepSize(" + f13 + ") when using stepSize(" + f13 + ")");
                }
            }
            float minSeparation = getMinSeparation();
            if (minSeparation < 0.0f) {
                throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal to 0");
            }
            float f14 = this.P;
            if (f14 > 0.0f && minSeparation > 0.0f) {
                if (this.f5702h0 != 1) {
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") cannot be set as a dimension when using stepSize(" + this.P + ")");
                }
                if (minSeparation < f14 || !i(minSeparation)) {
                    float f15 = this.P;
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal and a multiple of stepSize(" + f15 + ") when using stepSize(" + f15 + ")");
                }
            }
            float f16 = this.P;
            if (f16 != 0.0f) {
                if (((int) f16) != f16) {
                    Log.w("b", "Floating point value used for stepSize(" + f16 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f17 = this.K;
                if (((int) f17) != f17) {
                    Log.w("b", "Floating point value used for valueFrom(" + f17 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f18 = this.L;
                if (((int) f18) != f18) {
                    Log.w("b", "Floating point value used for valueTo(" + f18 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
            }
            this.U = false;
        }
    }

    public void setValues(List<Float> list) {
        r(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.f5696e0 = null;
        this.f5698f0 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            List list = this.f5698f0;
            Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
            a(drawableNewDrawable);
            list.add(drawableNewDrawable);
        }
        postInvalidate();
    }
}
