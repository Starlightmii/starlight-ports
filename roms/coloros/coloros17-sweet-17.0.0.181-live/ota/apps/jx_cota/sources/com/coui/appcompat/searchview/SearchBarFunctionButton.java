package com.coui.appcompat.searchview;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import b4.u;
import b4.y;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import u3.k;

/* JADX INFO: loaded from: classes.dex */
public class SearchBarFunctionButton extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f3890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f3891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k5.d f3892c;
    public final ColorDrawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f5.h f3893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OplusMaterialCornerParams f3894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u f3895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l5.a f3897i;
    public l5.b j;

    public SearchBarFunctionButton(Context context) {
        super(context);
        Path path = new Path();
        this.f3890a = path;
        this.f3891b = new RectF();
        k5.d dVar = new k5.d();
        this.f3892c = dVar;
        this.d = new ColorDrawable(x1.j.d(getContext(), R$attr.couiColorBar));
        this.f3894f = null;
        this.f3896h = 0;
        dVar.e(context, k5.b.f6545b);
        this.f3893e = new f5.h(path);
        setSearchAnimateType(this.f3896h);
    }

    private void setCornerRadius(float f2) {
        if (t2.d.k(getContext())) {
            if (this.f3894f == null) {
                this.f3894f = new OplusMaterialCornerParams(60.0f, 1.0f);
            }
            this.f3894f.setRadius(f2);
            u3.e.b(this, this.f3894f);
        }
    }

    public final void b() {
        Path path = this.f3890a;
        path.reset();
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        RectF rectF = this.f3891b;
        float f2 = height;
        rectF.set(0.0f, 0.0f, width, f2);
        float f10 = f2 / 2.0f;
        f5.h hVar = this.f3893e;
        if (hVar.f5680a == 1) {
            hVar.f5681b.addSmoothRoundRect(rectF, f10, f10, 1.0f, Path.Direction.CCW);
        } else {
            path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        }
        invalidateOutline();
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f3895g != null) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.f3895g.m(motionEvent);
        }
        this.f3892c.b(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3892c.setCallback(this);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k5.d dVar = this.f3892c;
        dVar.setCallback(null);
        dVar.a();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        b();
        k5.d dVar = this.f3892c;
        if (dVar.f6576e) {
            canvas.save();
            canvas.clipPath(this.f3890a);
            dVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        u uVar = this.f3895g;
        if (uVar != null) {
            uVar.n(i7, i10);
        }
        this.f3892c.setBounds(0, 0, i7, i10);
        if (this.f3896h == 0) {
            setCornerRadius(getMeasuredHeight() / 2.0f);
        }
    }

    public final void setBackgroundColorTransparent(boolean z10) {
        if (this.f3897i == null) {
            l5.a aVar = new l5.a(getContext(), 1);
            this.f3897i = aVar;
            aVar.f6964p = this.f3890a;
        }
        l5.a aVar2 = this.f3897i;
        Drawable[] drawableArr = {aVar2};
        if (!z10) {
            drawableArr = new Drawable[]{this.d, aVar2};
        }
        l5.c cVar = new l5.c(drawableArr);
        if (u3.f.d()) {
            setBackground(cVar);
            return;
        }
        if (this.j == null) {
            l5.b bVar = new l5.b(getContext());
            this.j = bVar;
            bVar.f6974h = 1;
            bVar.setRadius(-1);
        }
        setBackground(this.j);
    }

    public final void setBlurEffectEnable(boolean z10) {
        if (z10 && this.f3896h == 0) {
            u3.e.c(this, u3.c.f9573b);
        } else {
            u3.e.c(this, u3.c.f9572a);
        }
        setSpotLightEnabled(isEnabled() && z10);
        setBackgroundColorTransparent(z10);
        setClipToOutline(!z10);
        setCornerRadius(getMeasuredHeight() / 2.0f);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f3892c.c(z10);
    }

    public final void setSearchAnimateType(int i7) {
        this.f3896h = i7;
        if (i7 != 0) {
            int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.text_ripple_bg_padding_vertical);
            int dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R$dimen.text_ripple_bg_padding_horizontal);
            setPadding(dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset);
            l5.b bVar = new l5.b(getContext());
            bVar.f6974h = 1;
            bVar.setRadius(-1);
            setBackground(bVar);
            boolean z10 = u3.e.f9587a;
            if (k.c()) {
                ArgbEvaluator argbEvaluator = u3.d.f9576a;
                if (k.a(33, 34)) {
                    k.f(this, null);
                }
            } else if (u3.e.f9587a) {
                Log.w("COUIMaterialEffect", "Material version check failed!");
            }
            setTouchAnimationEnable(false);
            return;
        }
        int dimensionPixelOffset3 = getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_functional_button_text_padding_horizontal);
        int dimensionPixelOffset4 = getResources().getDimensionPixelOffset(com.support.toolbar.R$dimen.coui_search_bar_functional_button_text_padding_vertical);
        setPadding(dimensionPixelOffset3, dimensionPixelOffset4, dimensionPixelOffset3, dimensionPixelOffset4);
        setOutlineProvider(new com.coui.appcompat.progressbar.j(this, 2));
        setClipToOutline(!t2.d.k(getContext()));
        v5.f.m(this);
        setBlurEffectEnable(t2.d.k(getContext()));
        setStrokeEffectEnable(t2.d.m(getContext()));
        this.f3895g = new u(getContext(), this);
        setTouchAnimationEnable(true);
        this.f3895g.n(getWidth(), getHeight());
        u uVar = this.f3895g;
        y yVar = new y();
        yVar.f2620c = 2000.0f;
        yVar.f2619b = 0.35f;
        yVar.f2618a = 64 | 32;
        uVar.i(yVar);
    }

    public final void setSpotLightEnabled(boolean z10) {
        this.f3892c.c(z10);
    }

    public final void setStrokeEffectEnable(boolean z10) {
        if (z10 && this.f3896h == 0) {
            u3.e.d(this, u3.j.f9613b);
        } else {
            u3.e.d(this, u3.j.f9612a);
        }
    }

    public final void setTouchAnimationEnable(boolean z10) {
        u uVar = this.f3895g;
        if (uVar != null) {
            uVar.p(z10);
            uVar.r(z10);
            uVar.q(z10);
        }
    }

    public void setTouchAnimationReset(boolean z10) {
        u uVar = this.f3895g;
        if (uVar != null) {
            uVar.o(z10);
        }
    }
}
