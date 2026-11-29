package com.coui.appcompat.searchview;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.coui.appcompat.COUIMaterialBlurEffect$BlurEffectType;
import com.coui.appcompat.COUIMaterialStrokeEffect$StrokeEffectType;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.coui.appcompat.spotlight.COUISpotLightEffect$SpotLightType;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectResolver;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.support.appcompat.R$attr;
import com.support.toolbar.R$dimen;
import j1.p;

/* JADX INFO: loaded from: classes.dex */
public class SearchBarFunctionButton extends AppCompatTextView {
    public static final /* synthetic */ int F = 0;
    public boolean A;
    public int B;
    public int C;
    public COUIMaterialStrokeEffect$StrokeEffectType D;
    public final COUISpotLightEffect$SpotLightType E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f4692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f4693b;
    public final r2.d c;
    public final ColorDrawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.appcompat.app.i f4694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public OplusMaterialCornerParams f4699j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p f4700p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4701r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s2.a f4702s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public s2.b f4703t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4704u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4705v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4706w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4707y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public o2.a f4708z;

    public SearchBarFunctionButton(Context context) {
        super(context);
        Path path = new Path();
        this.f4692a = path;
        this.f4693b = new RectF();
        r2.d dVar = new r2.d();
        this.c = dVar;
        this.d = new ColorDrawable(a8.e.v(R$attr.couiColorBar, getContext()));
        this.f4699j = null;
        this.f4701r = 0;
        this.f4704u = false;
        this.f4705v = 0;
        this.f4706w = false;
        this.x = false;
        this.f4707y = false;
        this.C = 0;
        this.D = null;
        this.E = null;
        this.B = ToolbarMaterialEffectResolver.getToolbarBackgroundColor(getContext(), this.C);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType = this.E;
        if (cOUISpotLightEffect$SpotLightType == null) {
            this.E = COUISpotLightEffect$SpotLightType.TYPE_OPAQUE_MEDIUM_2;
        } else {
            this.E = cOUISpotLightEffect$SpotLightType;
        }
        Context context2 = context == null ? getContext() : context;
        if (context2 != null) {
            dVar.e(context2, this.E);
        }
        this.f4694e = new androidx.appcompat.app.i(path);
        setGravity(17);
        this.f4695f = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_normal_background_height);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.coui_search_bar_functional_button_text_padding_horizontal);
        this.f4698i = dimensionPixelOffset;
        this.f4697h = getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.text_ripple_bg_padding_vertical);
        this.f4696g = getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.text_ripple_bg_padding_horizontal);
        setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        setOutlineProvider(new c2.a(this, 6));
        setClipToOutline(!this.f4706w);
        b3.d.j(this);
        p pVar = new p(getContext(), this);
        this.f4700p = pVar;
        setTouchAnimationEnable(true);
        pVar.m(getWidth(), getHeight());
        pVar.h(new c2.e());
    }

    private void setCornerRadius(float f3) {
        if (this.f4706w) {
            if (this.f4699j == null) {
                this.f4699j = new OplusMaterialCornerParams(60.0f, 1.0f);
            }
            this.f4699j.setRadius(f3);
            if (b()) {
                return;
            }
            com.coui.appcompat.e.e(this, this.f4699j);
        }
    }

    public final boolean b() {
        return this.f4701r == 0 && this.f4704u;
    }

    public final void c() {
        if (this.f4701r != 0) {
            return;
        }
        boolean zB = b();
        ColorDrawable colorDrawable = this.d;
        if (!zB) {
            colorDrawable.setColor(this.B);
            if (this.f4706w) {
                com.coui.appcompat.e.h(this, ToolbarMaterialEffectResolver.getBlurEffectType(this.C));
            } else {
                com.coui.appcompat.e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
            }
            if (this.x) {
                com.coui.appcompat.e.i(this, ToolbarMaterialEffectResolver.getCapsuleStrokeEffectType(this.C));
            } else {
                com.coui.appcompat.e.i(this, COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT);
            }
            setBackgroundColorTransparent(this.f4706w);
            setClipToOutline(!this.f4706w);
            setCornerRadius(getMeasuredHeight() / 2.0f);
            return;
        }
        com.coui.appcompat.e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
        com.coui.appcompat.e.i(this, COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT);
        colorDrawable.setColor(this.f4705v);
        setBackgroundColorTransparent(false);
        setClipToOutline(true);
        setCornerRadius(getMeasuredHeight() / 2.0f);
        if (com.coui.appcompat.g.f() && this.x) {
            if (this.f4708z == null) {
                o2.a aVar = new o2.a();
                this.f4708z = aVar;
                aVar.setCallback(this);
                o2.a aVar2 = this.f4708z;
                aVar2.d(true);
                aVar2.m(true);
                aVar2.e(IShadowEdgeEffect$EdgeStyle.EDGE_STYLE_0);
                aVar2.n(IShadowEdgeEffect$ShadowStyle.SHADOW_STYLE_0);
                aVar2.b();
                aVar2.o(1.0f);
                aVar2.h(this.A || a8.e.F(getContext()));
                this.f4708z.l(BlendMode.SRC_OVER);
            }
            if (this.f4708z != null) {
                COUIMaterialStrokeEffect$StrokeEffectType cOUIMaterialStrokeEffect$StrokeEffectType = this.D;
                if (cOUIMaterialStrokeEffect$StrokeEffectType == null) {
                    this.D = ToolbarMaterialEffectResolver.getCapsuleStrokeEffectTypeInWindow(this.C);
                } else {
                    this.D = cOUIMaterialStrokeEffect$StrokeEffectType;
                }
                Context context = getContext();
                if (this.f4708z != null && context != null) {
                    com.coui.appcompat.h hVarC = com.coui.appcompat.e.c(context, this.D);
                    this.f4708z.i(hVarC.f3623b);
                    this.f4708z.k(hVarC.a(context));
                    this.f4708z.j();
                    this.f4708z.f(hVarC.d, hVarC.f3624e);
                    this.f4708z.g(hVarC.f3625f);
                    this.f4708z.c(true);
                }
            }
        } else {
            o2.a aVar3 = this.f4708z;
            if (aVar3 != null) {
                aVar3.setCallback(null);
                this.f4708z = null;
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        p pVar = this.f4700p;
        if (pVar != null) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            pVar.k(motionEvent);
        }
        this.c.b(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.setCallback(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r2.d dVar = this.c;
        dVar.setCallback(null);
        dVar.a();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        o2.a aVar;
        super.onDraw(canvas);
        Path path = this.f4692a;
        path.reset();
        int width = getWidth();
        int height = getHeight();
        RectF rectF = this.f4693b;
        if (width > 0 && height > 0) {
            float f3 = height;
            rectF.set(0.0f, 0.0f, width, f3);
            float f10 = f3 / 2.0f;
            androidx.appcompat.app.i iVar = this.f4694e;
            if (iVar.f476a == 1) {
                ((OplusPathAdapter) iVar.f477b).addSmoothRoundRect(rectF, f10, f10, 1.0f, Path.Direction.CCW);
            } else {
                path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
            }
            invalidateOutline();
        }
        r2.d dVar = this.c;
        if (dVar.f12736e) {
            canvas.save();
            canvas.clipPath(path);
            dVar.draw(canvas);
            canvas.restore();
        }
        if (b() && (aVar = this.f4708z) != null && aVar.d) {
            int iRound = Math.round(rectF.width());
            int iRound2 = Math.round(rectF.height());
            if (iRound <= 0 || iRound2 <= 0 || path.isEmpty()) {
                return;
            }
            this.f4708z.setBounds(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
            this.f4708z.a(iRound2 / 2.0f);
            this.f4708z.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i9, int i10) {
        if (this.f4701r == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(this.f4695f, 1073741824);
        }
        super.onMeasure(i9, i10);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        p pVar = this.f4700p;
        if (pVar != null) {
            pVar.m(i9, i10);
        }
        this.c.setBounds(0, 0, i9, i10);
        if (this.f4701r == 0) {
            setCornerRadius(getMeasuredHeight() / 2.0f);
        }
    }

    public final void setBackgroundColorTransparent(boolean z10) {
        if (this.f4702s == null) {
            s2.a aVar = new s2.a(getContext(), 1);
            this.f4702s = aVar;
            aVar.f12933v = this.f4692a;
        }
        s2.a aVar2 = this.f4702s;
        Drawable[] drawableArr = {aVar2};
        if (!z10) {
            drawableArr = new Drawable[]{this.d, aVar2};
        }
        s2.c cVar = new s2.c(drawableArr);
        if (com.coui.appcompat.g.f()) {
            setBackground(cVar);
            return;
        }
        if (this.f4703t == null) {
            s2.b bVar = new s2.b(getContext());
            this.f4703t = bVar;
            bVar.f12942h = 1;
            bVar.setRadius(-1);
        }
        setBackground(this.f4703t);
    }

    public final void setBlurEffectEnable(boolean z10) {
        this.f4706w = z10;
        if (this.f4701r == 0) {
            c();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setSpotLightEnabled(this.f4707y);
    }

    public final void setMaterialEffectType(int i9) {
        if (this.C == i9) {
            return;
        }
        this.C = i9;
        this.B = ToolbarMaterialEffectResolver.getToolbarBackgroundColor(getContext(), this.C);
        if (this.f4701r == 0) {
            c();
        }
    }

    public final void setSearchAnimateType(int i9) {
        this.f4701r = i9;
        if (i9 == 0) {
            int i10 = this.f4698i;
            setPadding(i10, 0, i10, 0);
            c();
            setSpotLightEnabled(this.f4707y);
            return;
        }
        int i11 = this.f4696g;
        int i12 = this.f4697h;
        setPadding(i11, i12, i11, i12);
        s2.b bVar = new s2.b(getContext());
        bVar.f12942h = 1;
        bVar.setRadius(-1);
        setBackground(bVar);
        com.coui.appcompat.e.b(this);
        com.coui.appcompat.e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
        com.coui.appcompat.e.i(this, COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT);
        o2.a aVar = this.f4708z;
        if (aVar != null) {
            aVar.setCallback(null);
            this.f4708z = null;
        }
        setTouchAnimationEnable(false);
        e9.a.f(this);
        setSpotLightEnabled(this.f4707y);
    }

    public final void setSpotLightEnabled(boolean z10) {
        this.f4707y = z10;
        boolean z11 = z10 && isEnabled() && this.f4701r == 0;
        r2.d dVar = this.c;
        dVar.f12736e = z11;
        if (z11) {
            return;
        }
        dVar.a();
    }

    public final void setStrokeEffectEnable(boolean z10) {
        this.x = z10;
        if (this.f4701r == 0) {
            c();
        }
    }

    public final void setTouchAnimationEnable(boolean z10) {
        p pVar = this.f4700p;
        if (pVar != null) {
            pVar.p(z10);
            pVar.s(z10);
            pVar.q(z10);
        }
    }

    public void setTouchAnimationReset(boolean z10) {
        p pVar = this.f4700p;
        if (pVar != null) {
            pVar.o(z10);
        }
    }
}
