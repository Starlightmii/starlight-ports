package com.coui.appcompat.dialog.widget;

import a8.e;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.coui.appcompat.k;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.support.appcompat.R$dimen;
import o2.a;
import o2.g;
import y1.b;

/* JADX INFO: loaded from: classes.dex */
public class COUIAlertDialogRootLayout extends LinearLayoutCompat implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f3511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3512b;
    public int c;
    public boolean d;

    public COUIAlertDialogRootLayout(Context context) {
        super(context);
    }

    private void setStrokeEffectEnable(boolean z10) {
        a aVar = this.f3511a;
        if (aVar != null) {
            aVar.c(z10);
            invalidate();
        }
    }

    public final void a() {
        int i9;
        if (this.f3511a == null || getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        this.f3511a.setBounds(0, 0, getWidth(), getHeight());
        if (!this.d || (i9 = this.c) <= 0) {
            this.f3511a.a(this.c);
            return;
        }
        a aVar = this.f3511a;
        float f3 = i9;
        g gVar = aVar.f11941b;
        if (gVar != null) {
            float[] fArr = gVar.f11981t;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = f3;
            fArr[9] = f3;
            gVar.f11968g = true;
        }
        aVar.invalidateSelf();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.coui.appcompat.g.a(this);
        a aVar = this.f3511a;
        if (aVar != null) {
            aVar.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        a aVar = this.f3511a;
        if (aVar != null) {
            aVar.setCallback(null);
        }
        com.coui.appcompat.g.h(this);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a aVar = this.f3511a;
        if (aVar != null) {
            aVar.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        if (!this.f3512b || this.f3511a == null) {
            return;
        }
        a();
    }

    @Override // com.coui.appcompat.k
    public final void onMaterialStateChange(int i9, boolean z10) {
        if (i9 == 1) {
            setStrokeEffectEnable(z10 && this.f3512b);
        }
    }

    public void setBlurBackgroundWindow(boolean z10) {
        this.f3512b = z10;
        if (z10 && this.f3511a == null) {
            if (z10) {
                boolean zF = e.F(getContext());
                a aVar = new a();
                this.f3511a = aVar;
                aVar.h(zF);
                this.f3511a.e(IShadowEdgeEffect$EdgeStyle.EDGE_STYLE_2);
                this.f3511a.n(IShadowEdgeEffect$ShadowStyle.SHADOW_STYLE_0);
                this.f3511a.b();
                y1.a aVar2 = b.f13644a;
                this.f3511a.o(getContext().getResources().getFloat(R$dimen.weight_16_1_large));
                if (zF) {
                    this.f3511a.i(aVar2.d);
                    this.f3511a.j();
                    this.f3511a.k(TypedValue.applyDimension(1, aVar2.f13639b, getContext().getResources().getDisplayMetrics()));
                    this.f3511a.g(aVar2.f13641f);
                    this.f3511a.f(aVar2.f13643h, 0.0f);
                    this.f3511a.l(BlendMode.SRC_OVER);
                } else {
                    this.f3511a.i(aVar2.c);
                    this.f3511a.j();
                    this.f3511a.k(TypedValue.applyDimension(1, aVar2.f13638a, getContext().getResources().getDisplayMetrics()));
                    this.f3511a.g(aVar2.f13640e);
                    this.f3511a.f(aVar2.f13642g, 0.0f);
                    this.f3511a.l(BlendMode.SRC_OVER);
                }
                this.f3511a.c((com.coui.appcompat.g.f() ? com.coui.appcompat.g.f3617s : false) && this.f3512b);
                setWillNotDraw(false);
            } else {
                e2.a.d("DialogRootLayout", "mBlurBackgroundWindow is false return!");
            }
            if (this.f3512b && this.f3511a != null) {
                a();
                if (isAttachedToWindow()) {
                    this.f3511a.setCallback(this);
                }
            }
        }
        setStrokeEffectEnable(z10 && (com.coui.appcompat.g.f() ? com.coui.appcompat.g.f3617s : false));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3511a;
    }

    public COUIAlertDialogRootLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public COUIAlertDialogRootLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
    }
}
