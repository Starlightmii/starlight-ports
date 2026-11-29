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
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.coui.appcompat.spotlight.COUISpotLightEffect$SpotLightType;
import com.oplus.graphics.OplusPath;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.view.ViewRootManager;
import com.support.appcompat.R$color;
import com.support.appcompat.R$dimen;
import com.support.poplist.R$drawable;
import com.support.poplist.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class RoundFrameLayout extends FrameLayout implements com.coui.appcompat.k, i1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f3876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f3877b;
    public final float c;
    public r2.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o2.a f3878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f3879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f3880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3882i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3883j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3884p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3885r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f3886s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final b3.a f3887t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public OplusPathAdapter f3888u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a f3889v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3890w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3891y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Boolean f3892z;

    public RoundFrameLayout(Context context) {
        this(context, null);
    }

    private float[] getSmoothRadiusAndWeight() {
        float[] fArr = new float[2];
        int iT = s4.a.t();
        if (com.coui.appcompat.g.e()) {
            fArr[0] = getResources().getDimension(R$dimen.coui_round_corner_xxl_radius);
            fArr[1] = a8.e.z(R$dimen.coui_round_corner_xxl_weight, getContext());
            return fArr;
        }
        if (iT > 37) {
            fArr[0] = getResources().getDimension(com.support.poplist.R$dimen.coui_popup_round_frame_layout_corner_radius);
            fArr[1] = a8.e.z(R$dimen.weight_16_1_normal, getContext());
        } else {
            fArr[0] = getResources().getDimension(R$dimen.coui_round_corner_xxl_radius);
            fArr[1] = a8.e.z(R$dimen.coui_round_corner_xxl_weight, getContext());
        }
        return fArr;
    }

    public final boolean a() {
        return (o9.e.t() == 0 && this.f3886s > 0.0f) || (this.f3887t.c && s4.a.t() == 37);
    }

    public final boolean b() {
        if (this.f3892z == null) {
            Drawable drawable = getContext().getDrawable(R$drawable.coui_popup_window_background);
            this.f3892z = Boolean.valueOf((drawable instanceof NinePatchDrawable) || (drawable instanceof BitmapDrawable));
        }
        return this.f3892z.booleanValue();
    }

    public final void c(float f3, float f10, boolean z10) {
        b3.a aVar = this.f3887t;
        if (aVar != null && aVar.c && getWindowVisibility() == 0) {
            if (z10 || hasWindowFocus()) {
                if (Float.isNaN(f3)) {
                    f3 = getScaleX();
                }
                if (Float.isNaN(f10)) {
                    f10 = getScaleY();
                }
                float fMax = Math.max(f3, f10) * this.f3882i;
                aVar.f2595f = fMax;
                aVar.f2596g = fMax;
                aVar.f2597h = fMax;
                aVar.f2598i = fMax;
                ViewRootManager viewRootManager = aVar.f2594e;
                if (viewRootManager != null) {
                    viewRootManager.setCornerRadius(fMax, fMax, fMax, fMax);
                }
            }
        }
    }

    public final void d() {
        boolean z10 = com.coui.appcompat.g.f3601a;
        if (!this.f3887t.c || !com.coui.appcompat.g.b(getContext()) || com.coui.appcompat.g.e() || com.coui.appcompat.g.f3618t || com.coui.appcompat.g.f3619u) {
            this.f3890w = false;
            this.x = false;
            e2.a.a("RoundFrameLayout", "Material effects disabled by common condition");
            invalidate();
            return;
        }
        boolean zD = com.coui.appcompat.g.d();
        boolean z11 = com.coui.appcompat.g.f3617s;
        boolean z12 = this.f3890w;
        boolean z13 = this.x;
        this.f3890w = zD;
        this.x = z11;
        if (z12 == zD && z13 == z11) {
            return;
        }
        e2.a.a("RoundFrameLayout", "Material effects state updated: spotlight=" + this.f3890w + ", shadowEdge=" + this.x);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Rect rect = this.f3877b;
        if (!rect.isEmpty()) {
            getBackground().setBounds(rect);
        }
        canvas.save();
        Path path = this.f3879f;
        path.reset();
        float f3 = this.f3882i;
        if (f3 == 0.0f) {
            f3 = this.f3881h;
        }
        float f10 = f3;
        b3.a aVar = this.f3887t;
        boolean zK0 = o9.e.k0(aVar.c);
        RectF rectF = this.f3880g;
        if (!zK0) {
            path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        } else if (a()) {
            new OplusPath(path).addSmoothRoundRect(rectF, f10, this.f3886s, Path.Direction.CW);
        } else if (o9.e.t() == 1) {
            if (this.f3888u == null) {
                this.f3888u = new OplusPathAdapter(path, 1);
            }
            if (s4.a.t() > 37) {
                this.f3888u.addSmoothRoundRect(rectF, f10, f10, this.f3886s, Path.Direction.CCW);
            } else {
                if (!aVar.c) {
                    f10 = this.c;
                }
                this.f3888u.addSmoothRoundRect(rectF, f10, f10, Path.Direction.CCW);
            }
        } else {
            path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        }
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        r2.d dVar;
        a aVar;
        if (hasWindowFocus() && isShown() && (aVar = this.f3889v) != null) {
            switch (aVar.f3895a) {
                case 0:
                    b bVar = aVar.f3896b;
                    RoundFrameLayout roundFrameLayout = bVar.f3950p;
                    RoundFrameLayout roundFrameLayout2 = aVar.c;
                    if (roundFrameLayout2 != roundFrameLayout || !bVar.i()) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.transform(roundFrameLayout2.getMatrix());
                        aVar.d.k(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    break;
                default:
                    b bVar2 = aVar.f3896b;
                    if (aVar.c != bVar2.f3950p || !bVar2.i()) {
                        aVar.d.k(motionEvent);
                    }
                    break;
            }
        }
        if (!this.f3885r) {
            return false;
        }
        Rect rect = this.f3877b;
        if (!rect.isEmpty() && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        if (this.f3890w && this.f3891y && (dVar = this.d) != null) {
            dVar.b(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Rect rect = this.f3877b;
        int iSave = 0;
        boolean z10 = !rect.isEmpty() && b();
        if (z10) {
            iSave = canvas.save();
            canvas.clipRect(rect);
        }
        if (!rect.isEmpty()) {
            getBackground().setBounds(rect);
        }
        super.draw(canvas);
        if (z10) {
            canvas.restoreToCount(iSave);
        }
    }

    public boolean getUseBackgroundBlur() {
        return this.f3887t.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isHardwareAccelerated()) {
            e2.a.c("RoundFrameLayout", "Hardware accelerate is disabled! Set background blur failed.");
            return;
        }
        com.coui.appcompat.g.a(this);
        b3.a aVar = this.f3887t;
        if (aVar.c) {
            aVar.f2593b = this;
            float f3 = this.f3882i;
            if (f3 == 0.0f) {
                f3 = this.f3881h;
            }
            aVar.f2595f = f3;
            aVar.f2596g = f3;
            aVar.f2597h = f3;
            aVar.f2598i = f3;
            if (o9.e.C()) {
                e2.a.d("RoundFrameLayout", "current version support roundCorner when use blur");
                aVar.f2600p = this.f3886s;
            }
            aVar.f2603t = b3.d.a(getContext().getColor(R$color.coui_popup_list_mix_blur_light));
            aVar.f2604u = b3.d.a(getContext().getColor(R$color.coui_popup_list_mix_blur_dark));
            aVar.f2601r = b3.d.a(getContext().getColor(R$color.coui_popup_list_blend_blur_light));
            aVar.f2602s = b3.d.a(getContext().getColor(R$color.coui_popup_list_blend_blur_dark));
            aVar.f2599j = 160;
            aVar.f2607y = 4;
            aVar.a();
            boolean zF = a8.e.F(getContext());
            if (this.d == null) {
                this.d = new r2.d();
            }
            this.d.e(getContext(), COUISpotLightEffect$SpotLightType.TYPE_TRANSLUCENT_LARGE_1);
            if (this.f3878e == null) {
                this.f3878e = new o2.a();
            }
            this.f3878e.n(IShadowEdgeEffect$ShadowStyle.SHADOW_STYLE_2);
            this.f3878e.e(IShadowEdgeEffect$EdgeStyle.EDGE_STYLE_2);
            float[] smoothRadiusAndWeight = getSmoothRadiusAndWeight();
            this.f3878e.a(smoothRadiusAndWeight[0]);
            this.f3878e.o(smoothRadiusAndWeight[1]);
            this.f3878e.b();
            this.f3878e.h(zF);
            if (zF) {
                this.f3878e.i(0.4f);
                this.f3878e.j();
                this.f3878e.k(TypedValue.applyDimension(1, 2.0f, getContext().getResources().getDisplayMetrics()));
                this.f3878e.g(1.0f);
                this.f3878e.f(0.1f, 0.0f);
                this.f3878e.l(BlendMode.SRC_OVER);
            } else {
                this.f3878e.i(0.9f);
                this.f3878e.j();
                this.f3878e.k(TypedValue.applyDimension(1, 4.0f, getContext().getResources().getDisplayMetrics()));
                this.f3878e.g(1.0f);
                this.f3878e.f(0.9f, 0.0f);
                this.f3878e.l(BlendMode.SRC_OVER);
            }
            this.d.setCallback(this);
        }
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.coui.appcompat.g.h(this);
        this.f3887t.b();
        r2.d dVar = this.d;
        if (dVar != null) {
            dVar.setCallback(null);
            this.d.a();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        r2.d dVar;
        o2.a aVar;
        super.onDraw(canvas);
        if (this.x && (aVar = this.f3878e) != null) {
            aVar.draw(canvas);
        }
        if (!this.f3890w || (dVar = this.d) == null) {
            return;
        }
        dVar.draw(canvas);
    }

    @Override // com.coui.appcompat.k
    public final CharSequence onDump() {
        return "RoundFrameLayout: spotlightEnabled=" + this.f3890w + ", shadowEdgeEnabled=" + this.x + ", useBackgroundBlur=" + this.f3887t.c;
    }

    @Override // com.coui.appcompat.k
    public final void onMaterialStateChange(int i9, boolean z10) {
        if (i9 == 2 || i9 == 1 || i9 == 4) {
            d();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        this.f3880g.set(getPaddingLeft(), getPaddingTop(), i9 - getPaddingRight(), i10 - getPaddingBottom());
        r2.d dVar = this.d;
        if (dVar != null) {
            dVar.setBounds(0, 0, i9, i10);
        }
        o2.a aVar = this.f3878e;
        if (aVar != null) {
            aVar.setBounds(0, 0, i9, i10);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        c(Float.NaN, Float.NaN, false);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        c(Float.NaN, Float.NaN, false);
    }

    public void setAllowDispatchEvent(boolean z10) {
        this.f3885r = z10;
    }

    @Override // android.view.View
    public void setAlpha(float f3) {
        o2.a aVar;
        View view;
        super.setAlpha(f3);
        b3.a aVar2 = this.f3887t;
        if (aVar2 != null && (view = aVar2.f2593b) != null && aVar2.D != null) {
            Drawable background = view.getBackground();
            Drawable drawable = aVar2.D;
            if (background == drawable) {
                drawable.setAlpha((int) (aVar2.f2593b.getAlpha() * 255.0f));
            }
        }
        if (!this.f3890w || (aVar = this.f3878e) == null) {
            return;
        }
        aVar.setAlpha((int) (f3 * 255.0f));
    }

    public void setClipMode(int i9) {
        this.f3884p = i9;
        if (i9 == 0) {
            setClipToOutline(false);
            setElevation(0.0f);
            setBackgroundColor(0);
        } else if (i9 == 1) {
            setClipToOutline(!b());
            if (s4.a.g(34, 2)) {
                e9.a.Y(this, 3, 0, 0, 0);
            } else {
                setElevation(getContext().getResources().getDimensionPixelSize(R$dimen.support_shadow_size_level_five));
                setOutlineSpotShadowColor(r.d.a(getContext(), com.support.poplist.R$color.coui_popup_outline_spot_shadow_color));
            }
            setBackgroundColor(-1);
        }
    }

    public void setRadius(float f3) {
        this.f3881h = f3;
        postInvalidate();
    }

    public void setRoundCornerRadius(float f3) {
        this.f3882i = f3;
        postInvalidate();
    }

    @Override // android.view.View
    public void setScaleX(float f3) {
        super.setScaleX(f3);
        c(Float.NaN, Float.NaN, false);
    }

    @Override // android.view.View
    public void setScaleY(float f3) {
        super.setScaleY(f3);
        c(Float.NaN, Float.NaN, false);
    }

    public void setSpotLightTouchEnabled(boolean z10) {
        this.f3891y = z10;
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f3876a = new Rect();
        this.f3877b = new Rect();
        this.f3883j = 1.0f;
        this.f3885r = true;
        this.f3890w = false;
        this.x = false;
        this.f3891y = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundFrameLayout);
        this.f3882i = typedArrayObtainStyledAttributes.getDimension(R$styleable.RoundFrameLayout_couiRoundCornerRadius, 0.0f);
        this.f3881h = typedArrayObtainStyledAttributes.getDimension(R$styleable.RoundFrameLayout_rfRadius, 0.0f);
        this.f3884p = typedArrayObtainStyledAttributes.getInt(R$styleable.RoundFrameLayout_couiClipType, 0);
        this.f3886s = typedArrayObtainStyledAttributes.getFloat(R$styleable.RoundFrameLayout_couirfRoundCornerWeight, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.f3879f = new Path();
        Paint paint = new Paint(1);
        this.f3880g = new RectF();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f3882i = getSmoothRadiusAndWeight()[0];
        this.f3886s = getSmoothRadiusAndWeight()[1];
        this.c = getResources().getDimension(R$dimen.coui_round_corner_xxl);
        setOutlineProvider(new c2.a(this, 3));
        setClipMode(this.f3884p);
        setDefaultFocusHighlightEnabled(false);
        b3.a aVar = new b3.a(getContext());
        this.f3887t = aVar;
        aVar.C = true;
        aVar.f2603t = b3.d.a(getContext().getColor(R$color.coui_popup_list_mix_blur_light));
        aVar.f2604u = b3.d.a(getContext().getColor(R$color.coui_popup_list_mix_blur_dark));
        aVar.f2601r = b3.d.a(getContext().getColor(R$color.coui_popup_list_blend_blur_light));
        aVar.f2602s = b3.d.a(getContext().getColor(R$color.coui_popup_list_blend_blur_dark));
    }
}
