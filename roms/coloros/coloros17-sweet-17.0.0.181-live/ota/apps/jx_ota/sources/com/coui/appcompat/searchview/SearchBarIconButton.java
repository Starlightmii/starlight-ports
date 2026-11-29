package com.coui.appcompat.searchview;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.coui.appcompat.COUIMaterialBlurEffect$BlurEffectType;
import com.coui.appcompat.COUIMaterialStrokeEffect$StrokeEffectType;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.coui.appcompat.spotlight.COUISpotLightEffect$SpotLightType;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectResolver;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.support.appcompat.R$attr;
import j1.p;
import m2.l;

/* JADX INFO: loaded from: classes.dex */
public class SearchBarIconButton extends AppCompatImageView {
    public COUIMaterialStrokeEffect$StrokeEffectType A;
    public final COUISpotLightEffect$SpotLightType B;
    public final r2.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ColorDrawable f4709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f4710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f4711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f4712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s2.a f4713i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public OplusMaterialCornerParams f4714j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public s2.b f4715p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4716r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4717s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4718t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4719u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4720v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4721w;
    public o2.a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4722y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4723z;

    public SearchBarIconButton(Context context, boolean z10, boolean z11) {
        this(context);
        this.f4717s = z10;
        this.f4722y = z11;
        a();
    }

    private void setCornerRadius(float f3) {
        if (this.f4719u) {
            if (this.f4714j == null) {
                this.f4714j = new OplusMaterialCornerParams(60.0f, 2.0f);
            }
            this.f4714j.setRadius(f3);
            if (this.f4717s) {
                return;
            }
            com.coui.appcompat.e.e(this, this.f4714j);
        }
    }

    public final void a() {
        boolean z10 = this.f4717s;
        ColorDrawable colorDrawable = this.f4709e;
        if (!z10) {
            colorDrawable.setColor(this.f4716r);
            if (this.f4719u) {
                com.coui.appcompat.e.h(this, ToolbarMaterialEffectResolver.getBlurEffectType(this.f4723z));
            } else {
                com.coui.appcompat.e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
            }
            if (this.f4720v) {
                com.coui.appcompat.e.i(this, ToolbarMaterialEffectResolver.getCircleStrokeEffectType(this.f4723z));
            } else {
                com.coui.appcompat.e.i(this, COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT);
            }
            setSpotLightEnabled(this.f4721w);
            setBackgroundColorTransparent(this.f4719u);
            setClipToOutline(!this.f4719u);
            setCornerRadius(getMeasuredHeight() / 2.0f);
            return;
        }
        com.coui.appcompat.e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
        com.coui.appcompat.e.i(this, COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT);
        colorDrawable.setColor(this.f4718t);
        setBackgroundColorTransparent(false);
        setClipToOutline(true);
        setCornerRadius(getMeasuredHeight() / 2.0f);
        if (com.coui.appcompat.g.f() && this.f4720v) {
            if (this.x == null) {
                o2.a aVar = new o2.a();
                this.x = aVar;
                aVar.setCallback(this);
                o2.a aVar2 = this.x;
                aVar2.d(true);
                aVar2.m(true);
                aVar2.e(IShadowEdgeEffect$EdgeStyle.EDGE_STYLE_1);
                aVar2.n(IShadowEdgeEffect$ShadowStyle.SHADOW_STYLE_1);
                aVar2.b();
                aVar2.o(2.0f);
                aVar2.h(this.f4722y || a8.e.F(getContext()));
                this.x.l(BlendMode.SRC_OVER);
            }
            if (this.x != null) {
                COUIMaterialStrokeEffect$StrokeEffectType cOUIMaterialStrokeEffect$StrokeEffectType = this.A;
                if (cOUIMaterialStrokeEffect$StrokeEffectType == null) {
                    this.A = ToolbarMaterialEffectResolver.getCircleStrokeEffectTypeInWindow(this.f4723z);
                } else {
                    this.A = cOUIMaterialStrokeEffect$StrokeEffectType;
                }
                Context context = getContext();
                if (this.x != null && context != null) {
                    com.coui.appcompat.h hVarC = com.coui.appcompat.e.c(context, this.A);
                    this.x.i(hVarC.f3623b);
                    this.x.k(hVarC.a(context));
                    this.x.j();
                    this.x.f(hVarC.d, hVarC.f3624e);
                    this.x.g(hVarC.f3625f);
                    this.x.c(true);
                }
            }
        } else {
            o2.a aVar3 = this.x;
            if (aVar3 != null) {
                aVar3.setCallback(null);
                this.x = null;
            }
        }
        invalidate();
    }

    public final void b(int i9, boolean z10, boolean z11) {
        o2.a aVar;
        if (this.f4717s == z10 && this.f4722y == z11 && this.f4718t == i9) {
            return;
        }
        this.f4717s = z10;
        if (!z10 && (aVar = this.x) != null) {
            aVar.setCallback(null);
            this.x = null;
        }
        this.f4722y = z11;
        o2.a aVar2 = this.x;
        if (aVar2 != null) {
            aVar2.h(z11 || a8.e.F(getContext()));
        }
        this.f4718t = i9;
        if (this.f4717s) {
            this.f4709e.setColor(i9);
            a();
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.d.b(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.setCallback(this);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r2.d dVar = this.d;
        dVar.setCallback(null);
        dVar.a();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        o2.a aVar;
        r2.d dVar = this.d;
        if (dVar.f12736e) {
            canvas.save();
            canvas.clipPath(this.f4710f);
            dVar.draw(canvas);
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.f4717s && (aVar = this.x) != null && aVar.d) {
            RectF rectF = this.f4711g;
            int iRound = Math.round(rectF.width());
            int iRound2 = Math.round(rectF.height());
            if (iRound <= 0 || iRound2 <= 0) {
                return;
            }
            float fMin = Math.min(iRound, iRound2) / 2.0f;
            this.x.setBounds(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
            this.x.a(fMin);
            this.x.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        p pVar = this.f4712h;
        if (pVar != null) {
            pVar.m(i9, i10);
        }
        this.d.setBounds(0, 0, i9, i10);
        setCornerRadius(getMeasuredWidth() / 2.0f);
        RectF rectF = this.f4711g;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.f4710f;
        path.reset();
        path.addOval(rectF, Path.Direction.CW);
    }

    public final void setBackgroundColorTransparent(boolean z10) {
        if (this.f4713i == null) {
            s2.a aVar = new s2.a(getContext(), 1);
            this.f4713i = aVar;
            aVar.f12933v = this.f4710f;
        }
        s2.a aVar2 = this.f4713i;
        Drawable[] drawableArr = {aVar2};
        if (!z10) {
            drawableArr = new Drawable[]{this.f4709e, aVar2};
        }
        s2.c cVar = new s2.c(drawableArr);
        if (com.coui.appcompat.g.f()) {
            setBackground(cVar);
            return;
        }
        if (this.f4715p == null) {
            s2.b bVar = new s2.b(getContext());
            this.f4715p = bVar;
            bVar.f12942h = 1;
            bVar.setRadius(-1);
        }
        setBackground(this.f4715p);
    }

    public final void setBlurEffectEnable(boolean z10) {
        this.f4719u = z10;
        a();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setSpotLightEnabled(this.f4721w);
    }

    public final void setMaterialEffectType(int i9) {
        if (this.f4723z == i9) {
            return;
        }
        this.f4723z = i9;
        this.f4716r = ToolbarMaterialEffectResolver.getToolbarBackgroundColor(getContext(), this.f4723z);
        a();
    }

    public void setSpotLightEnabled(boolean z10) {
        this.f4721w = z10;
        boolean z11 = z10 && isEnabled();
        r2.d dVar = this.d;
        dVar.f12736e = z11;
        if (z11) {
            return;
        }
        dVar.a();
    }

    public final void setStrokeEffectEnable(boolean z10) {
        this.f4720v = z10;
        a();
    }

    public void setTouchAnimationEnable(boolean z10) {
        p pVar = this.f4712h;
        if (pVar != null) {
            pVar.p(z10);
            pVar.s(z10);
            pVar.q(z10);
        }
    }

    public void setTouchAnimationReset(boolean z10) {
        p pVar = this.f4712h;
        if (pVar != null) {
            pVar.o(z10);
        }
    }

    public SearchBarIconButton(Context context) {
        super(context);
        r2.d dVar = new r2.d();
        this.d = dVar;
        ColorDrawable colorDrawable = new ColorDrawable(a8.e.v(R$attr.couiColorBar, getContext()));
        this.f4709e = colorDrawable;
        this.f4710f = new Path();
        this.f4711g = new RectF();
        this.f4714j = null;
        this.f4717s = false;
        this.f4718t = 0;
        this.f4719u = false;
        this.f4720v = false;
        this.f4721w = false;
        this.f4723z = 0;
        this.A = null;
        this.B = null;
        this.B = COUISpotLightEffect$SpotLightType.TYPE_OPAQUE_MEDIUM_2;
        Context context2 = context == null ? getContext() : context;
        if (context2 != null) {
            dVar.e(context2, this.B);
        }
        setOutlineProvider(new l());
        setClipToOutline(!this.f4719u);
        b3.d.j(this);
        p pVar = new p(getContext(), this);
        this.f4712h = pVar;
        pVar.p(true);
        pVar.s(true);
        pVar.q(true);
        pVar.m(getWidth(), getHeight());
        pVar.h(new c2.e());
        int toolbarBackgroundColor = ToolbarMaterialEffectResolver.getToolbarBackgroundColor(context, this.f4723z);
        this.f4716r = toolbarBackgroundColor;
        colorDrawable.setColor(toolbarBackgroundColor);
    }
}
