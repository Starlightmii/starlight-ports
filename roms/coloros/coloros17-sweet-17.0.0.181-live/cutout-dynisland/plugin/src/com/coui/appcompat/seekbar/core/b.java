package com.coui.appcompat.seekbar.core;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.widget.AbsSeekBar;
import com.coui.appcompat.seekbar.effect.DrawPhase;
import com.oplus.graphics.OplusCanvas;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0108d;
import com.oplus.systemui.plugins.r8.C0241hl;
import com.oplus.systemui.plugins.r8.C0253i5;
import com.oplus.systemui.plugins.r8.C0521rn;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.D4;
import com.oplus.systemui.plugins.r8.D8;
import com.oplus.systemui.plugins.r8.Dm;
import com.oplus.systemui.plugins.r8.Em;
import com.oplus.systemui.plugins.r8.G0;
import com.oplus.systemui.plugins.r8.InterfaceC0121dc;
import com.oplus.systemui.plugins.r8.InterfaceC0371mc;
import com.oplus.systemui.plugins.r8.InterfaceC0455pc;
import com.oplus.systemui.plugins.r8.InterfaceC0515rh;
import com.oplus.systemui.plugins.r8.InterfaceC0566tc;
import com.oplus.systemui.plugins.r8.Ja;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.r8.Q4;
import com.oplus.systemui.plugins.r8.R7;
import com.oplus.systemui.plugins.r8.Sc;
import com.oplus.systemui.plugins.r8.T4;
import com.oplus.systemui.plugins.r8.U4;
import com.oplus.systemui.plugins.r8.V4;
import com.oplus.systemui.plugins.r8.W4;
import com.oplus.systemui.plugins.r8.X4;
import com.oplus.systemui.plugins.r8.Xi;
import com.oplus.systemui.plugins.r8.Y3;
import com.oplus.systemui.plugins.r8.Yp;
import com.oplus.systemui.plugins.r8.fr;
import com.oplus.systemui.plugins.shared.template.section.media.m1;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends AbsSeekBar {
    public float A;
    public float B;
    public int C;
    public int D;
    public final Integer E;
    public final C0521rn F;
    public int G;
    public boolean H;
    public final x I;
    public float J;
    public int K;
    public boolean L;
    public InterfaceC0455pc b;
    public InterfaceC0566tc c;
    public InterfaceC0371mc d;
    public InterfaceC0121dc e;
    public final G0 f;
    public C0241hl g;
    public float h;
    public Paint i;
    public RectF j;
    public final RectF k;
    public OplusCanvas l;
    public Canvas m;
    public final Path n;
    public final W4 o;
    public Path p;
    public W4 q;
    public int r;
    public float s;
    public boolean t;
    public U4 u;
    public C0086c5 v;
    public float w;
    public NumberFormat x;
    public Locale y;
    public final String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, R.attr.couiIntentSeekBarStyle, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new C0241hl();
        this.i = new Paint(1);
        this.j = new RectF();
        this.k = new RectF();
        Path path = new Path();
        this.n = path;
        this.p = new Path();
        this.G = 1;
        if (this.g == null) {
            this.g = new C0241hl();
        }
        this.g.c = super.getMin();
        this.g.b = super.getMax();
        this.g.a = super.getProgress();
        this.i = new Paint(1);
        this.o = new W4(path);
        this.q = new W4(this.p);
        this.d = new C0730z8(9);
        this.b = new Sc((com.coui.appcompat.seekbar.a) this);
        this.c = new C0108d(3);
        a mSeekBar = (a) this;
        Intrinsics.checkNotNullParameter(mSeekBar, "mSeekBar");
        R7 r7 = new R7();
        r7.a = mSeekBar;
        this.e = r7;
        this.f = new G0();
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArray = null;
        try {
            try {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Xi.b, R.attr.couiIntentSeekBarStyle, i);
                try {
                    this.g.g = typedArrayObtainStyledAttributes.getColorStateList(2);
                    this.g.f = typedArrayObtainStyledAttributes.getColorStateList(14);
                    if (this.g.f == null) {
                        int iS = fr.s(context, R.attr.couiColorContainerTheme);
                        this.g.f = new ColorStateList(new int[][]{new int[]{-16842910}, AbstractC0324kl.d}, new int[]{fr.r(getContext(), R.attr.couiColorDisable), iS});
                    }
                    this.g.h = typedArrayObtainStyledAttributes.getColorStateList(32);
                    C0241hl c0241hl = this.g;
                    c0241hl.j = h(this, c0241hl.g, context.getColor(R.color.coui_seekbar_background_selector));
                    int color = context.getColor(R.color.coui_seekbar_progress_selector);
                    C0241hl c0241hl2 = this.g;
                    c0241hl2.i = h(this, c0241hl2.f, color);
                    C0241hl c0241hl3 = this.g;
                    c0241hl3.k = h(this, c0241hl3.h, context.getColor(R.color.coui_seekbar_thumb_selector));
                    this.g.m = typedArrayObtainStyledAttributes.getColor(34, context.getColor(R.color.coui_seekbar_thumb_shadow_color));
                    this.g.q = typedArrayObtainStyledAttributes.getDimension(19, context.getResources().getDimension(R.dimen.coui_seekbar_progress_radius));
                    this.g.s = context.getResources().getDimension(R.dimen.coui_seekbar_thumb_radius);
                    this.g.u = context.getResources().getDimension(R.dimen.coui_seekbar_thumb_max_radius);
                    C0241hl c0241hl4 = this.g;
                    typedArrayObtainStyledAttributes.getDimension(5, context.getResources().getDimension(R.dimen.coui_seekbar_background_radius));
                    c0241hl4.getClass();
                    this.g.r = typedArrayObtainStyledAttributes.getDimension(17, context.getResources().getDimension(R.dimen.coui_seekbar_progress_height));
                    this.g.y = typedArrayObtainStyledAttributes.getDimension(3, context.getResources().getDimension(R.dimen.coui_seekbar_background_height));
                    this.g.J = typedArrayObtainStyledAttributes.getBoolean(25, true);
                    this.g.K = typedArrayObtainStyledAttributes.getBoolean(27, true);
                    this.g.A = typedArrayObtainStyledAttributes.getFloat(1, getDefaultBackgroundEnlargeScale());
                    this.g.M = typedArrayObtainStyledAttributes.getBoolean(7, true);
                    this.E = typedArrayObtainStyledAttributes.hasValue(10) ? Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(10, 0)) : null;
                    this.g.C = typedArrayObtainStyledAttributes.getFloat(6, 0.0f);
                    this.g.D = typedArrayObtainStyledAttributes.getFloat(20, 0.0f);
                    this.g.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(35, 0);
                    this.g.w = context.getResources().getDimension(R.dimen.coui_seekbar_shadow_offset_y);
                    typedArrayObtainStyledAttributes.recycle();
                    C0241hl c0241hl5 = this.g;
                    float f = c0241hl5.q;
                    float f2 = c0241hl5.r;
                    c0241hl5.t = c0241hl5.s;
                    float f3 = c0241hl5.y;
                    c0241hl5.z = f3;
                    c0241hl5.v = f2 / 2.0f;
                    c0241hl5.E = (f3 * c0241hl5.A) / 2.0f;
                    c0241hl5.b = getMax();
                    this.g.c = getMin();
                    this.g.a = getProgress();
                    int i2 = this.g.a;
                    Integer num = this.E;
                    if (num != null) {
                        setInteractionMin(num.intValue());
                        this.E = null;
                    }
                    C();
                    InterfaceC0455pc interfaceC0455pc = this.b;
                    if (interfaceC0455pc != null) {
                        interfaceC0455pc.b(this.g.i);
                    }
                    InterfaceC0566tc interfaceC0566tc = this.c;
                    if (interfaceC0566tc != null) {
                        int i3 = this.g.k;
                        C0108d c0108d = (C0108d) interfaceC0566tc;
                        c0108d.b = i3;
                        ((Paint) c0108d.c).setColor(i3);
                    }
                    setClickable(true);
                    setFocusable(true);
                    this.g.U = this;
                    this.r = ViewConfiguration.get(context).getScaledTouchSlop();
                    C0241hl c0241hl6 = this.g;
                    this.w = c0241hl6.y * c0241hl6.A;
                    l();
                    C0521rn c0521rn = new C0521rn(new RectShape());
                    c0521rn.c = "";
                    c0521rn.a = context;
                    c0521rn.f = context.getResources().getDimensionPixelOffset(R.dimen.coui_seekbar_popup_text_size_small);
                    c0521rn.d = context.getResources().getDimensionPixelOffset(R.dimen.coui_seekbar_popup_text_height);
                    c0521rn.e = context.getResources().getDimensionPixelOffset(R.dimen.coui_seekbar_popup_text_margin_bottom);
                    c0521rn.g = context.getResources().getDimensionPixelOffset(R.dimen.coui_seekbar_popup_text_padding_end);
                    Paint paint = new Paint();
                    c0521rn.b = paint;
                    paint.setColor(fr.s(context, R.attr.couiColorPrimaryNeutral));
                    paint.setAntiAlias(true);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setTypeface(Typeface.create("sans-serif-medium", 0));
                    if (c0521rn.a.getResources().getConfiguration().getLayoutDirection() == 1) {
                        paint.setTextAlign(Paint.Align.LEFT);
                    } else {
                        paint.setTextAlign(Paint.Align.RIGHT);
                    }
                    paint.setStrokeWidth(0.0f);
                    c0521rn.getPaint().setColor(0);
                    this.F = c0521rn;
                    this.z = context.getString(R.string.coui_seek_bar_role_description);
                    Yp.e(this, new X4(mSeekBar));
                    setForceDarkAllowed(false);
                    this.I = new x(6, mSeekBar);
                    this.K = Integer.MIN_VALUE;
                } catch (Exception e) {
                } catch (Throwable th) {
                    th = th;
                    typedArray = typedArrayObtainStyledAttributes;
                    if (typedArray != null) {
                        typedArray.recycle();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                throw e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final String c(a aVar, int i) {
        String str;
        Locale locale = aVar.getResources().getConfiguration().getLocales().get(0);
        if (locale != null && !Intrinsics.areEqual(locale, aVar.y)) {
            aVar.y = locale;
            aVar.x = NumberFormat.getPercentInstance(locale);
        }
        NumberFormat numberFormat = aVar.x;
        if (numberFormat != null) {
            float max = aVar.getMax();
            float min = aVar.getMin();
            float f = max - min;
            str = numberFormat.format(Float.valueOf(f > 0.0f ? AbstractC0594uc.d((i - min) / f, 0.0f, 1.0f) : 0.0f));
        } else {
            str = null;
        }
        return str == null ? String.valueOf(i) : str;
    }

    public static int h(View view, ColorStateList colorStateList, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        return colorStateList == null ? i : colorStateList.getColorForState(view.getDrawableState(), i);
    }

    public void A(MotionEvent event) {
        float fP;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(event, "event");
        float x = event.getX();
        float seekBarLength = getSeekBarLength();
        if (seekBarLength <= 0.0f) {
            return;
        }
        C0241hl c0241hl = this.g;
        int i = c0241hl.b - c0241hl.c;
        if (c0241hl.T == 2) {
            float f = x - this.A;
            if (c0241hl.H) {
                f = -f;
            }
            fP = (((getMoveDamping() == 0.0f ? 1.0f : getMoveDamping()) * f) / seekBarLength) + this.g.a(this.C);
        } else {
            fP = p(x, seekBarLength);
        }
        t(fP);
        C0241hl c0241hl2 = this.g;
        int i2 = i(AbstractC0594uc.z((c0241hl2.n * i) + c0241hl2.c));
        int i3 = this.C;
        C0241hl c0241hl3 = this.g;
        int i4 = c0241hl3.a;
        this.C = i2;
        c0241hl3.a = AbstractC0594uc.e(i2, c0241hl3.d, c0241hl3.b);
        super.setProgress(this.g.a);
        if (i3 != this.C) {
            this.A = x;
            int i5 = this.g.a;
            if (i4 != i5) {
                U4 u4 = this.u;
                if (u4 != null) {
                    ((m1) u4).a(this, i5);
                }
                ((a) this).G();
            }
        }
    }

    public void B(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(event, "event");
        int iZ = AbstractC0594uc.z(((getMoveDamping() == 0.0f ? 1.0f : getMoveDamping()) * (event.getX() - this.A)) + this.A);
        float seekBarLength = getSeekBarLength();
        if (seekBarLength <= 0.0f) {
            return;
        }
        float f = iZ;
        t(p(f, seekBarLength));
        C0241hl c0241hl = this.g;
        int i = c0241hl.b;
        int i2 = c0241hl.c;
        int i3 = i(AbstractC0594uc.z((c0241hl.n * (i - i2)) + i2));
        int i4 = this.C;
        C0241hl c0241hl2 = this.g;
        int i5 = c0241hl2.a;
        this.C = i3;
        c0241hl2.a = AbstractC0594uc.e(i3, c0241hl2.d, c0241hl2.b);
        super.setProgress(this.g.a);
        if (i4 != this.C) {
            this.A = f;
            int i6 = this.g.a;
            if (i5 != i6) {
                U4 u4 = this.u;
                if (u4 != null) {
                    ((m1) u4).a(this, i6);
                }
                ((a) this).G();
            }
        }
    }

    public abstract void C();

    public final void D() {
        if (this.d == null) {
            return;
        }
        this.g.H = getLayoutDirection() == 1;
        this.g.getClass();
        getSeekBarCenterX();
        this.g.F = getSeekBarCenterY();
        C0241hl c0241hl = this.g;
        InterfaceC0371mc interfaceC0371mc = this.d;
        if (interfaceC0371mc != null) {
            ((C0730z8) interfaceC0371mc).p(this);
        }
        c0241hl.getClass();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return super.dispatchTouchEvent(event);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        G0 g0 = this.f;
        if (g0 != null) {
            g0.d(canvas, this.g, e(), DrawPhase.d);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C();
    }

    public final float e() {
        if (this.d == null) {
            return 0.0f;
        }
        Intrinsics.checkNotNullParameter(this, "seekBar");
        float seekBarWidth = getSeekBarWidth();
        C0241hl c0241hl = this.g;
        int i = c0241hl.b;
        int i2 = c0241hl.c;
        int i3 = i - i2;
        float f = (i3 > 0 ? (c0241hl.a - i2) / i3 : 0.0f) * seekBarWidth;
        return c0241hl.H ? seekBarWidth - f : f;
    }

    public abstract void f(Canvas canvas);

    public abstract void g(Canvas canvas);

    public final float getBackgroundDrawRadius() {
        return getBackgroundRadiusForDraw();
    }

    public float getBackgroundRadiusForDraw() {
        return this.g.z / 2.0f;
    }

    public final RectF getBackgroundRect() {
        return this.j;
    }

    public float getDefaultBackgroundEnlargeScale() {
        return 1.4f;
    }

    public int getEnd() {
        return getPaddingEnd();
    }

    public final float getEnlargeFraction() {
        float f = this.w;
        C0241hl c0241hl = this.g;
        float f2 = c0241hl.y;
        float f3 = f - f2;
        if (f3 <= 0.0f) {
            return 0.0f;
        }
        return AbstractC0594uc.d((c0241hl.z - f2) / f3, 0.0f, 1.0f);
    }

    public int getIncrement() {
        return this.G;
    }

    public int getInteractionMin() {
        return this.g.d;
    }

    public final float getInvalidatePixelThreshold() {
        return this.J;
    }

    public int getLabelHeight() {
        C0521rn c0521rn = this.F;
        if (c0521rn != null) {
            return c0521rn.getIntrinsicHeight();
        }
        return 0;
    }

    public final InterfaceC0121dc getMAnimationHandler() {
        return this.e;
    }

    public final RectF getMBackgroundRect() {
        return this.j;
    }

    public final D8 getMDeformationRenderer() {
        return null;
    }

    public final C0086c5 getMHeightSpringAnim() {
        return this.v;
    }

    public final int getMIncrement() {
        return this.G;
    }

    public final int getMInternalProgress() {
        return this.C;
    }

    public final float getMLastX() {
        return this.A;
    }

    public final float getMMaxBackgroundHeight() {
        return this.w;
    }

    public final U4 getMOnSeekBarChangeListener() {
        return this.u;
    }

    public final InterfaceC0371mc getMOrientationHandler() {
        return this.d;
    }

    public final Paint getMPaint() {
        return this.i;
    }

    public final boolean getMPendingRelease() {
        return this.H;
    }

    public final float getMPixPerProgress() {
        return this.h;
    }

    public final Path getMProgressPath() {
        return this.p;
    }

    public final InterfaceC0455pc getMProgressRenderer() {
        return this.b;
    }

    public final W4 getMProgressSmoothRoundCornerHelper() {
        return this.q;
    }

    public final boolean getMStartDragging() {
        return this.t;
    }

    public final C0241hl getMState() {
        return this.g;
    }

    public final RectF getMTempRect() {
        return this.k;
    }

    public final InterfaceC0566tc getMThumbRenderer() {
        return this.c;
    }

    public final float getMTouchDownX() {
        return this.s;
    }

    public final int getMTouchSlop() {
        return this.r;
    }

    @Override // android.widget.ProgressBar
    public int getMax() {
        return super.getMax();
    }

    @Override // android.widget.ProgressBar
    public int getMin() {
        return super.getMin();
    }

    public float getMinEnlargeHeight() {
        return 0.0f;
    }

    public float getMoveDamping() {
        return this.B;
    }

    public int getMoveType() {
        return this.g.T;
    }

    @Override // android.widget.ProgressBar
    public int getProgress() {
        return super.getProgress();
    }

    public final float getProgressStart() {
        InterfaceC0371mc interfaceC0371mc = this.d;
        return interfaceC0371mc != null ? ((C0730z8) interfaceC0371mc).p(this) : getStart() + this.g.E;
    }

    public int getRefreshStyle() {
        return this.D;
    }

    public int getSeekBarCenterX() {
        return getPaddingLeft() + (((getWidth() - getPaddingLeft()) - getPaddingRight()) >> 1);
    }

    public int getSeekBarCenterY() {
        return getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) >> 1);
    }

    public int getSeekBarHeight() {
        return 0;
    }

    public final float getSeekBarLength() {
        int seekBarWidth;
        if (this.d != null) {
            Intrinsics.checkNotNullParameter(this, "seekBar");
            seekBarWidth = getSeekBarWidth();
        } else {
            seekBarWidth = getSeekBarWidth();
        }
        return seekBarWidth;
    }

    public int getSeekBarWidth() {
        return (int) (((getWidth() - getStart()) - getEnd()) - (this.g.E * 2));
    }

    public int getStart() {
        return getPaddingStart();
    }

    public C0241hl getState() {
        return this.g;
    }

    public final int i(int i) {
        C0241hl c0241hl = this.g;
        int i2 = c0241hl.b;
        int i3 = c0241hl.c;
        int i4 = i2 - i3;
        return AbstractC0594uc.e(i, i3 - i4, i2 + i4);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.L) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.ProgressBar, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (this.L) {
            return;
        }
        super.invalidateDrawable(drawable);
    }

    public final boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    public abstract void j(MotionEvent motionEvent);

    public final void k(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.g.T;
        if (i != 0) {
            if (i == 1) {
                B(event);
                return;
            } else if (i != 2) {
                A(event);
                return;
            }
        }
        A(event);
    }

    public final void l() {
        if (this.v != null) {
            return;
        }
        Pa pa = new Pa(0.0f);
        C0253i5 c0253i5 = new C0253i5();
        c0253i5.a(0.0f);
        c0253i5.b(0.5f);
        C0086c5 c0086c5 = new C0086c5(pa);
        c0086c5.z = c0253i5;
        this.v = c0086c5;
        c0086c5.b(new Q4(1, this));
        C0086c5 c0086c6 = this.v;
        if (c0086c6 != null) {
            c0086c6.a(new D4(2, this));
        }
    }

    public final float m() {
        int i;
        C0241hl c0241hl = this.g;
        int i2 = c0241hl.b;
        int i3 = c0241hl.c;
        int i4 = i2 - i3;
        if (i4 <= 0 || (i = c0241hl.d) <= i3) {
            return 0.0f;
        }
        return (i - i3) / i4;
    }

    public abstract void n(float f);

    public void o(int i, boolean z) {
        C0241hl c0241hl = this.g;
        c0241hl.a = i;
        int i2 = c0241hl.b;
        int i3 = c0241hl.c;
        int i4 = i2 - i3;
        float f = i4 > 0 ? (i - i3) / i4 : 0.0f;
        c0241hl.n = f;
        c0241hl.o = f;
        super.setProgress(i);
        U4 u4 = this.u;
        if (u4 != null) {
            ((m1) u4).a(this, i);
        }
        x(z, false);
        invalidate();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g.U = this;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0086c5 c0086c5 = this.v;
        if (c0086c5 != null && c0086c5.i) {
            c0086c5.c();
        }
        this.H = false;
        removeCallbacks(this.I);
        InterfaceC0121dc interfaceC0121dc = this.e;
        if (interfaceC0121dc != null) {
            R7 r7 = (R7) interfaceC0121dc;
            C0086c5 c0086c6 = (C0086c5) r7.b;
            if (c0086c6 != null && c0086c6.i) {
                c0086c6.c();
            }
            C0086c5 c0086c7 = (C0086c5) r7.c;
            if (c0086c7 != null && c0086c7.i) {
                c0086c7.c();
            }
        }
        this.g.U = null;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        com.coui.appcompat.seekbar.a seekBar = (com.coui.appcompat.seekbar.a) this;
        if (seekBar.d != null) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            float seekBarWidth = seekBar.getSeekBarWidth();
            C0241hl c0241hl = seekBar.g;
            if (seekBar.d != null) {
                float f2 = c0241hl.o;
                f = c0241hl.H ? seekBarWidth - (f2 * seekBarWidth) : seekBarWidth * f2;
            } else {
                f = 0.0f;
            }
            c0241hl.G = f;
        }
        if (seekBar.c0 && seekBar.h0 != null) {
            seekBar.c0 = false;
            seekBar.N();
        }
        g(canvas);
        f(canvas);
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        G0 g0 = this.f;
        if (g0 != null) {
            float fE = e();
            C0241hl state = this.g;
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(state, "state");
            g0.d(canvas, state, fE, DrawPhase.c);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            D();
        }
        q();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof V4)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        V4 v4 = (V4) parcelable;
        super.onRestoreInstanceState(v4.getSuperState());
        setInteractionMin(v4.b);
        setProgress(v4.a);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        C0241hl c0241hl = this.g;
        if (c0241hl != null) {
            c0241hl.H = getLayoutDirection() == 1;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final Parcelable onSaveInstanceState() {
        V4 v4 = new V4(super.onSaveInstanceState());
        C0241hl c0241hl = this.g;
        v4.a = c0241hl.a;
        v4.b = c0241hl.d;
        return v4;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        D();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r1 != 3) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
    
        if (java.lang.Math.abs(r10.getX() - r9.A) < 20.0f) goto L32;
     */
    @Override // android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.core.b.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float p(float f, float f2) {
        return this.g.H ? (((getWidth() - f) - getEnd()) - this.g.E) / f2 : (f - getProgressStart()) / f2;
    }

    public abstract void q();

    public final void r() {
        C0086c5 c0086c5 = this.v;
        float minEnlargeHeight = getMinEnlargeHeight();
        C0241hl c0241hl = this.g;
        float f = c0241hl.z - c0241hl.y;
        if (c0086c5 == null || !c0086c5.i || minEnlargeHeight <= 0.0f) {
            v();
        } else if (f >= minEnlargeHeight) {
            v();
        } else {
            this.H = true;
        }
    }

    public final void s(int i, boolean z, final boolean z2) {
        float f;
        C0086c5 c0086c5;
        C0086c5 c0086c6;
        if (this.g == null) {
            C0241hl c0241hl = new C0241hl();
            this.g = c0241hl;
            c0241hl.c = super.getMin();
            this.g.b = super.getMax();
        }
        a aVar = (a) this;
        Ja ja = aVar.N;
        if (ja != null && (c0086c6 = ja.a) != null && c0086c6.i) {
            c0086c6.c();
        }
        C0241hl c0241hl2 = this.g;
        int i2 = c0241hl2.a;
        final int iE = AbstractC0594uc.e(i, c0241hl2.d, c0241hl2.b);
        if (i2 == iE) {
            return;
        }
        if (z) {
            C0241hl c0241hl3 = this.g;
            int i3 = c0241hl3.a;
            InterfaceC0121dc interfaceC0121dc = this.e;
            if (interfaceC0121dc != null) {
                R7 r7 = (R7) interfaceC0121dc;
                Intrinsics.checkNotNullParameter(this, "seekBar");
                C0241hl state = getState();
                float seekBarLength = getSeekBarLength();
                int i4 = state.b - state.c;
                if (seekBarLength <= 0.0f || i4 <= 0) {
                    if (this.g == null) {
                        C0241hl c0241hl4 = new C0241hl();
                        this.g = c0241hl4;
                        c0241hl4.c = super.getMin();
                        this.g.b = super.getMax();
                    }
                    C0241hl c0241hl5 = this.g;
                    int iE2 = AbstractC0594uc.e(iE, c0241hl5.c, c0241hl5.b);
                    C0241hl c0241hl6 = this.g;
                    c0241hl6.a = iE2;
                    float fA = c0241hl6.a(iE2);
                    C0241hl c0241hl7 = this.g;
                    c0241hl7.n = fA;
                    c0241hl7.o = fA;
                    super.setProgress(iE2);
                    invalidate();
                    o(iE, z2);
                } else {
                    float f2 = i4;
                    float f3 = seekBarLength / f2;
                    if (((C0086c5) r7.b) == null) {
                        Pa pa = new Pa(0.0f);
                        C0253i5 c0253i5 = new C0253i5();
                        c0253i5.a(0.0f);
                        c0253i5.b(0.3f);
                        C0086c5 c0086c7 = new C0086c5(pa);
                        c0086c7.z = c0253i5;
                        r7.b = c0086c7;
                        c0086c7.b(new Dm(r7, 1));
                    }
                    C0086c5 c0086c8 = (C0086c5) r7.b;
                    if (c0086c8 != null && c0086c8.i) {
                        c0086c8.c();
                    }
                    Y3 y3 = new Y3() { // from class: com.oplus.systemui.plugins.r8.Em
                        @Override // com.oplus.systemui.plugins.r8.Y3
                        public final void a(AbstractC0029a4 abstractC0029a4, boolean z3, float f4, float f5) {
                            com.coui.appcompat.seekbar.core.b finalSeekBar = this.a;
                            Intrinsics.checkNotNullParameter(finalSeekBar, "$finalSeekBar");
                            if (z3) {
                                return;
                            }
                            finalSeekBar.o(iE, z2);
                        }
                    };
                    Em em = (Em) r7.d;
                    if (em != null && (c0086c5 = (C0086c5) r7.b) != null) {
                        c0086c5.f(em);
                    }
                    C0086c5 c0086c9 = (C0086c5) r7.b;
                    if (c0086c9 != null) {
                        c0086c9.a(y3);
                    }
                    r7.d = y3;
                    float f4 = ((state.n * f2) + state.c) * f3;
                    float f5 = iE * f3;
                    w(z2, false);
                    C0086c5 c0086c10 = (C0086c5) r7.b;
                    if (c0086c10 != null) {
                        c0086c10.d = f4;
                        c0086c10.e = true;
                    }
                    if (c0086c10 != null) {
                        c0086c10.k(f5);
                    }
                }
            } else {
                c0241hl3.a = iE;
                super.setProgress(iE);
                C0241hl c0241hl8 = this.g;
                int i5 = c0241hl8.b;
                int i6 = c0241hl8.c;
                int i7 = i5 - i6;
                f = i7 > 0 ? (iE - i6) / i7 : 0.0f;
                c0241hl8.n = f;
                c0241hl8.o = f;
                U4 u4 = this.u;
                if (u4 != null) {
                    ((m1) u4).a(this, iE);
                }
                invalidate();
            }
        } else {
            C0241hl c0241hl9 = this.g;
            c0241hl9.a = iE;
            this.C = iE;
            int i8 = c0241hl9.b;
            int i9 = c0241hl9.c;
            int i10 = i8 - i9;
            f = i10 > 0 ? (iE - i9) / i10 : 0.0f;
            c0241hl9.n = f;
            c0241hl9.o = f;
            boolean zU = u(iE, this.K, z2);
            Function0<Unit> block = new Function0<Unit>() { // from class: com.coui.appcompat.seekbar.core.COUISeekBarCore$setProgress$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    super/*android.widget.ProgressBar*/.setProgress(iE);
                    return Unit.a;
                }
            };
            Intrinsics.checkNotNullParameter(block, "block");
            if (zU) {
                this.L = true;
                try {
                    block.invoke();
                    this.L = false;
                } catch (Throwable th) {
                    this.L = false;
                    throw th;
                }
            } else {
                block.invoke();
            }
            U4 u5 = this.u;
            if (u5 != null) {
                ((m1) u5).a(this, iE);
            }
            if (!zU) {
                this.K = iE;
                invalidate();
            }
        }
        if (aVar.getMState().M) {
            aVar.getMDeformationRenderer();
        }
    }

    public void setBackgroundEnlargeScale(float f) {
    }

    public void setBackgroundHeight(float f) {
    }

    public void setBackgroundRadius(float f) {
    }

    public void setBackgroundRoundCornerWeight(float f) {
        this.g.C = f;
        invalidate();
    }

    public void setCustomProgressAnimDuration(float f) {
    }

    public void setCustomProgressAnimInterpolator(Interpolator interpolator) {
    }

    public void setDeformedListener(InterfaceC0515rh interfaceC0515rh) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        C();
    }

    public void setIncrement(int i) {
        this.G = Math.abs(i);
    }

    public void setInteractionMin(int i) {
        if (this.g == null) {
            C0241hl c0241hl = new C0241hl();
            this.g = c0241hl;
            c0241hl.c = super.getMin();
            this.g.b = super.getMax();
            this.g.a = super.getProgress();
        }
        C0241hl c0241hl2 = this.g;
        int iE = AbstractC0594uc.e(i, c0241hl2.c, c0241hl2.b);
        C0241hl c0241hl3 = this.g;
        if (iE != c0241hl3.d) {
            c0241hl3.d = iE;
            if (c0241hl3.a < iE) {
                setProgress(iE);
            }
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public void setInterpolator(Interpolator interpolator) {
    }

    public final void setInvalidatePixelThreshold(float f) {
        this.J = f;
    }

    public final void setMAnimationHandler(InterfaceC0121dc interfaceC0121dc) {
        this.e = interfaceC0121dc;
    }

    public final void setMBackgroundRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.j = rectF;
    }

    public final void setMDeformationRenderer(D8 d8) {
    }

    public final void setMHeightSpringAnim(C0086c5 c0086c5) {
        this.v = c0086c5;
    }

    public final void setMIncrement(int i) {
        this.G = i;
    }

    public final void setMInternalProgress(int i) {
        this.C = i;
    }

    public final void setMLastX(float f) {
        this.A = f;
    }

    public final void setMMaxBackgroundHeight(float f) {
        this.w = f;
    }

    public final void setMOnSeekBarChangeListener(U4 u4) {
        this.u = u4;
    }

    public final void setMOrientationHandler(InterfaceC0371mc interfaceC0371mc) {
        this.d = interfaceC0371mc;
    }

    public final void setMPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.i = paint;
    }

    public final void setMPendingRelease(boolean z) {
        this.H = z;
    }

    public final void setMPixPerProgress(float f) {
        this.h = f;
    }

    public final void setMProgressPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.p = path;
    }

    public final void setMProgressRenderer(InterfaceC0455pc interfaceC0455pc) {
        this.b = interfaceC0455pc;
    }

    public final void setMProgressSmoothRoundCornerHelper(W4 w4) {
        this.q = w4;
    }

    public final void setMStartDragging(boolean z) {
        this.t = z;
    }

    public final void setMState(C0241hl c0241hl) {
        Intrinsics.checkNotNullParameter(c0241hl, "<set-?>");
        this.g = c0241hl;
    }

    public final void setMThumbRenderer(InterfaceC0566tc interfaceC0566tc) {
        this.c = interfaceC0566tc;
    }

    public final void setMTouchDownX(float f) {
        this.s = f;
    }

    public final void setMTouchSlop(int i) {
        this.r = i;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int i) {
        if (this.g == null) {
            C0241hl c0241hl = new C0241hl();
            this.g = c0241hl;
            c0241hl.c = super.getMin();
            this.g.a = super.getProgress();
        }
        C0241hl c0241hl2 = this.g;
        int i2 = c0241hl2.c;
        if (i < i2) {
            i = i2;
        }
        if (i != c0241hl2.b) {
            c0241hl2.b = i;
            super.setMax(i);
            C0241hl c0241hl3 = this.g;
            if (c0241hl3.d > i) {
                c0241hl3.d = i;
            }
            if (c0241hl3.a > i) {
                setProgress(i);
            }
            invalidate();
            q();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMin(int i) {
        if (this.g == null) {
            C0241hl c0241hl = new C0241hl();
            this.g = c0241hl;
            c0241hl.b = super.getMax();
            this.g.a = super.getProgress();
        }
        if (i < 0) {
            i = 0;
        }
        C0241hl c0241hl2 = this.g;
        int i2 = c0241hl2.b;
        if (i > i2) {
            i = i2;
        }
        if (i != c0241hl2.c) {
            c0241hl2.c = i;
            super.setMin(i);
            C0241hl c0241hl3 = this.g;
            if (c0241hl3.d < i) {
                c0241hl3.d = i;
            }
            if (c0241hl3.a < i) {
                setProgress(i);
            }
            invalidate();
            q();
        }
    }

    public void setMoveDamping(float f) {
        this.B = f;
    }

    public void setMoveType(int i) {
        this.g.T = i;
    }

    public void setOnBackgroundHeightChangedListener(T4 t4) {
    }

    public void setOnSeekBarChangeListener(U4 u4) {
        this.u = u4;
    }

    public void setPaddingHorizontal(float f) {
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        s(i, false, false);
    }

    public void setProgressColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            C0241hl c0241hl = this.g;
            c0241hl.f = colorStateList;
            c0241hl.i = h(this, colorStateList, getContext().getColor(R.color.coui_seekbar_progress_selector));
            invalidate();
        }
    }

    public void setProgressContentDescription(String str) {
    }

    public void setProgressEnlargeScale(float f) {
    }

    public void setProgressHeight(float f) {
    }

    public void setProgressRadius(float f) {
    }

    public void setProgressRoundCornerWeight(float f) {
        this.g.D = f;
        invalidate();
    }

    public void setRefreshStyle(int i) {
        this.D = i;
    }

    public void setSeekBarBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            C0241hl c0241hl = this.g;
            c0241hl.g = colorStateList;
            c0241hl.j = h(this, colorStateList, getContext().getColor(R.color.coui_seekbar_background_selector));
            invalidate();
        }
    }

    public void setText(String str) {
    }

    public void setThumbColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            C0241hl c0241hl = this.g;
            c0241hl.h = colorStateList;
            c0241hl.k = h(this, colorStateList, getContext().getColor(R.color.coui_seekbar_thumb_selector));
            invalidate();
        }
    }

    public abstract void t(float f);

    public final boolean u(int i, int i2, boolean z) {
        if (z) {
            return false;
        }
        float f = this.J;
        if (f <= 0.0f) {
            return false;
        }
        C0241hl c0241hl = this.g;
        int i3 = c0241hl.c;
        int i4 = c0241hl.b;
        if (i <= i3 || i >= i4) {
            return false;
        }
        float seekBarLength = getSeekBarLength();
        float f2 = i4 - i3;
        if (seekBarLength <= 0.0f || f2 <= 0.0f || i2 == Integer.MIN_VALUE) {
            return false;
        }
        return ((float) Math.abs(i - i2)) / (f2 / seekBarLength) < f;
    }

    public final void v() {
        this.H = false;
        l();
        C0086c5 c0086c5 = this.v;
        if (c0086c5 == null) {
            return;
        }
        C0253i5 c0253i5 = c0086c5.z;
        if (c0253i5 != null) {
            c0253i5.a(0.0f);
        }
        if (!c0086c5.i) {
            c0086c5.j(getEnlargeFraction() * 100.0f);
        }
        c0086c5.k(0.0f);
    }

    public final void w(boolean z, boolean z2) {
        U4 u4;
        if (z2) {
            this.g.I = true;
            this.t = true;
        }
        if (!z || (u4 = this.u) == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(this, "seekBar");
        o.d("Template", "MediaPlayerSection", "onStartTrackingTouch", null, 8);
        s1 s1Var = ((m1) u4).a;
        s1Var.e0.removeCallbacks(s1Var.A0);
        s1Var.I = true;
    }

    public abstract void x(boolean z, boolean z2);

    public final void y(int i) {
        super.setProgress(i);
    }

    public abstract void z();

    @Override // android.widget.ProgressBar
    public final void setProgress(int i, boolean z) {
        s(i, z, false);
    }
}
