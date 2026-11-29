package com.coui.appcompat.poplist;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.coui.appcompat.effect.R$bool;
import com.oplus.graphics.OplusPath;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$color;
import com.support.appcompat.R$dimen;
import com.support.poplist.R$styleable;
import h5.a;
import k5.d;
import ra.i;
import u3.f;
import u3.l;
import v5.c;
import x1.j;
import x4.b;
import x4.v0;

/* JADX INFO: loaded from: classes.dex */
public class RoundFrameLayout extends FrameLayout implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f3460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f3461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f3462c;
    public final a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f3464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f3465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3467i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3469l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f3470m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c f3471n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public OplusPathAdapter f3472o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public x4.a f3473p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3474q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3475r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3476s;

    public RoundFrameLayout(Context context) {
        this(context, null);
    }

    private float[] getSmoothRadiusAndWeight() {
        float[] fArr = new float[2];
        int iL = pa.d.l();
        if (f.c()) {
            fArr[0] = getResources().getDimension(R$dimen.coui_round_corner_xxl_radius);
            fArr[1] = j.h(getContext(), R$dimen.coui_round_corner_xxl_weight);
            return fArr;
        }
        if (iL > 37) {
            fArr[0] = getResources().getDimension(R$dimen.coui_round_corner_xxl_radius_large_16_1);
            fArr[1] = j.h(getContext(), R$dimen.weight_16_1_large);
            return fArr;
        }
        fArr[0] = getResources().getDimension(R$dimen.coui_round_corner_xxl_radius);
        fArr[1] = j.h(getContext(), R$dimen.coui_round_corner_xxl_weight);
        return fArr;
    }

    public final boolean a() {
        if (i.b() != 0 || this.f3470m <= 0.0f) {
            return this.f3471n.d && pa.d.l() == 37;
        }
        return true;
    }

    public final Path b() {
        Path path = this.f3464f;
        path.reset();
        float f2 = this.f3467i;
        if (f2 == 0.0f) {
            f2 = this.f3466h;
        }
        float f10 = f2;
        c cVar = this.f3471n;
        boolean zM = i.m(cVar.d);
        RectF rectF = this.f3465g;
        if (!zM) {
            path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
            return path;
        }
        if (a()) {
            new OplusPath(path).addSmoothRoundRect(rectF, f10, this.f3470m, Path.Direction.CW);
            return path;
        }
        if (i.b() != 1) {
            path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
            return path;
        }
        if (this.f3472o == null) {
            this.f3472o = new OplusPathAdapter(path, 1);
        }
        if (pa.d.l() > 37) {
            this.f3472o.addSmoothRoundRect(rectF, f10, f10, this.f3470m, Path.Direction.CCW);
            return path;
        }
        if (!cVar.d) {
            f10 = this.f3463e;
        }
        this.f3472o.addSmoothRoundRect(rectF, f10, f10, Path.Direction.CCW);
        return path;
    }

    public final void c() {
        c cVar = this.f3471n;
        if (cVar == null || !cVar.d) {
            return;
        }
        float fMax = Math.max(getScaleX(), getScaleY()) * this.f3467i;
        cVar.f9828i = fMax;
        cVar.j = fMax;
        cVar.f9829k = fMax;
        cVar.f9830l = fMax;
        cVar.d();
    }

    public final void d() {
        boolean z10 = f.f9588a;
        if (this.f3471n.d) {
            Context context = getContext();
            ka.i.e(context, "context");
            boolean z11 = context.getResources().getBoolean(R$bool.coui_blur_enable);
            f.f9604s = z11;
            if (z11 && !f.c() && !f.f9602q && !f.f9603r) {
                boolean z12 = f.f9600o;
                boolean z13 = f.f9601p;
                boolean z14 = this.f3474q;
                boolean z15 = this.f3475r;
                this.f3474q = z12;
                this.f3475r = z13;
                if (z14 == z12 && z15 == z13) {
                    return;
                }
                w4.a.a("RoundFrameLayout", "Material effects state updated: spotlight=" + this.f3474q + ", shadowEdge=" + this.f3475r);
                invalidate();
                return;
            }
        }
        this.f3474q = false;
        this.f3475r = false;
        w4.a.a("RoundFrameLayout", "Material effects disabled by common condition");
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Rect rect = this.f3461b;
        if (!rect.isEmpty()) {
            getBackground().setBounds(rect);
        }
        canvas.save();
        canvas.clipPath(b());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        x4.a aVar;
        if (hasWindowFocus() && isShown() && (aVar = this.f3473p) != null) {
            switch (aVar.f10455a) {
                case 0:
                    b bVar = aVar.f10456b;
                    if (aVar.f10457c != bVar.f10472o || !bVar.c()) {
                        aVar.d.m(motionEvent);
                    }
                    break;
                default:
                    b bVar2 = aVar.f10456b;
                    if (aVar.f10457c != bVar2.f10472o || !bVar2.c()) {
                        aVar.d.m(motionEvent);
                    }
                    break;
            }
        }
        if (!this.f3469l) {
            return false;
        }
        Rect rect = this.f3461b;
        if (!rect.isEmpty() && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        if (this.f3474q && this.f3476s) {
            this.f3462c.b(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Rect rect = this.f3461b;
        if (!rect.isEmpty()) {
            getBackground().setBounds(rect);
        }
        super.draw(canvas);
    }

    public boolean getUseBackgroundBlur() {
        return this.f3471n.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isHardwareAccelerated()) {
            w4.a.b("RoundFrameLayout", "Hardware accelerate is disabled! Set background blur failed.");
            return;
        }
        f.a(this);
        c cVar = this.f3471n;
        if (cVar.d) {
            cVar.f9823c = this;
            float f2 = this.f3467i;
            if (f2 == 0.0f) {
                f2 = this.f3466h;
            }
            cVar.f9828i = f2;
            cVar.j = f2;
            cVar.f9829k = f2;
            cVar.f9830l = f2;
            if (i.i()) {
                w4.a.c("RoundFrameLayout", "current version support roundCorner when use blur");
                cVar.f9832n = this.f3470m;
            }
            cVar.f9835q = v5.f.b(getContext().getColor(R$color.coui_popup_list_mix_blur_light));
            cVar.f9836r = v5.f.b(getContext().getColor(R$color.coui_popup_list_mix_blur_dark));
            cVar.f9833o = v5.f.b(getContext().getColor(R$color.coui_popup_list_blend_blur_light));
            cVar.f9834p = v5.f.b(getContext().getColor(R$color.coui_popup_list_blend_blur_dark));
            cVar.f9831m = 200;
            cVar.f9841w = 4;
            cVar.a();
            Context context = getContext();
            k5.b bVar = k5.b.d;
            d dVar = this.f3462c;
            dVar.e(context, bVar);
            h5.c cVar2 = h5.c.f6214b;
            a aVar = this.d;
            aVar.l(cVar2);
            aVar.d(h5.b.f6212c);
            float[] smoothRadiusAndWeight = getSmoothRadiusAndWeight();
            aVar.a(smoothRadiusAndWeight[0]);
            aVar.m(smoothRadiusAndWeight[1]);
            aVar.c();
            aVar.g(x1.d.v(getContext()));
            if (x1.d.v(getContext())) {
                aVar.h(0.4f);
                aVar.i();
                aVar.j(16.0f);
                aVar.f(1.0f);
                aVar.e(0.2f, 0.2f);
                aVar.k(BlendMode.PLUS);
            } else {
                aVar.h(1.0f);
                aVar.i();
                aVar.j(16.0f);
                aVar.f(1.0f);
                aVar.e(1.0f, 1.0f);
                aVar.k(BlendMode.PLUS);
            }
            dVar.setCallback(this);
        }
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f.f(this);
        this.f3471n.e();
        d dVar = this.f3462c;
        dVar.setCallback(null);
        dVar.a();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f3475r) {
            this.d.draw(canvas);
        }
        if (this.f3474q) {
            this.f3462c.draw(canvas);
        }
    }

    @Override // u3.l
    public final CharSequence onDump() {
        return "RoundFrameLayout: spotlightEnabled=" + this.f3474q + ", shadowEdgeEnabled=" + this.f3475r + ", useBackgroundBlur=" + this.f3471n.d;
    }

    @Override // u3.l
    public final void onMaterialStateChange(int i7, boolean z10) {
        if (i7 == 2 || i7 == 1 || i7 == 4) {
            d();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        this.f3465g.set(getPaddingLeft(), getPaddingTop(), i7 - getPaddingRight(), i10 - getPaddingBottom());
        this.f3462c.setBounds(0, 0, i7, i10);
        this.d.setBounds(0, 0, i7, i10);
    }

    public void setAllowDispatchEvent(boolean z10) {
        this.f3469l = z10;
    }

    @Override // android.view.View
    public void setAlpha(float f2) {
        super.setAlpha(f2);
        if (!this.f3471n.d || getBackground() == null) {
            return;
        }
        int i7 = (int) (f2 * 255.0f);
        getBackground().setAlpha(i7);
        if (this.f3474q) {
            this.d.setAlpha(i7);
        }
    }

    public void setClipMode(int i7) {
        this.f3468k = i7;
        if (i7 == 0) {
            setClipToOutline(false);
            setElevation(0.0f);
            setBackgroundColor(0);
        } else if (i7 == 1) {
            setClipToOutline(true);
            if (pa.d.a(34, 2)) {
                v5.f.j(this, 3, 0, 0, 1.0f);
            } else {
                setElevation(getContext().getResources().getDimensionPixelSize(R$dimen.support_shadow_size_level_five));
                setOutlineSpotShadowColor(y.b.a(getContext(), com.support.poplist.R$color.coui_popup_outline_spot_shadow_color));
            }
            setBackgroundColor(-1);
        }
    }

    public void setRadius(float f2) {
        this.f3466h = f2;
        postInvalidate();
    }

    public void setRoundCornerRadius(float f2) {
        this.f3467i = f2;
        postInvalidate();
    }

    @Override // android.view.View
    public void setScaleX(float f2) {
        super.setScaleX(f2);
        c();
    }

    @Override // android.view.View
    public void setScaleY(float f2) {
        super.setScaleY(f2);
        c();
    }

    public void setSpotLightTouchEnabled(boolean z10) {
        this.f3476s = z10;
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3460a = new Rect();
        this.f3461b = new Rect();
        this.f3462c = new d();
        this.d = new a();
        this.j = 1.0f;
        this.f3469l = true;
        this.f3474q = false;
        this.f3475r = false;
        this.f3476s = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundFrameLayout);
        this.f3467i = typedArrayObtainStyledAttributes.getDimension(R$styleable.RoundFrameLayout_couiRoundCornerRadius, 0.0f);
        this.f3466h = typedArrayObtainStyledAttributes.getDimension(R$styleable.RoundFrameLayout_rfRadius, 0.0f);
        this.f3468k = typedArrayObtainStyledAttributes.getInt(R$styleable.RoundFrameLayout_couiClipType, 0);
        this.f3470m = typedArrayObtainStyledAttributes.getFloat(R$styleable.RoundFrameLayout_couirfRoundCornerWeight, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.f3464f = new Path();
        Paint paint = new Paint(1);
        this.f3465g = new RectF();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f3467i = getSmoothRadiusAndWeight()[0];
        this.f3470m = getSmoothRadiusAndWeight()[1];
        this.f3463e = getResources().getDimension(R$dimen.coui_round_corner_xxl);
        setOutlineProvider(new v0(this));
        setClipMode(this.f3468k);
        setDefaultFocusHighlightEnabled(false);
        c cVar = new c(getContext());
        this.f3471n = cVar;
        cVar.f9835q = v5.f.b(getContext().getColor(R$color.coui_popup_list_mix_blur_light));
        cVar.f9836r = v5.f.b(getContext().getColor(R$color.coui_popup_list_mix_blur_dark));
        cVar.f9833o = v5.f.b(getContext().getColor(R$color.coui_popup_list_blend_blur_light));
        cVar.f9834p = v5.f.b(getContext().getColor(R$color.coui_popup_list_blend_blur_dark));
    }
}
