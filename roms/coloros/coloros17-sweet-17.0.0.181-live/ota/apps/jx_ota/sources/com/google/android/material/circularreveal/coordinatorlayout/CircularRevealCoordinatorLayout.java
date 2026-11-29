package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import sc.b;
import u5.d;
import u5.e;

/* JADX INFO: loaded from: classes.dex */
public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements e {
    public final b F;

    public CircularRevealCoordinatorLayout(Context context) {
        this(context, null);
    }

    @Override // u5.e
    public final void d() {
        this.F.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        b bVar = this.F;
        if (bVar != null) {
            bVar.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // u5.e
    public final void e(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // u5.e
    public final void f() {
        this.F.getClass();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.F.f13064e;
    }

    @Override // u5.e
    public int getCircularRevealScrimColor() {
        return ((Paint) this.F.c).getColor();
    }

    @Override // u5.e
    public d getRevealInfo() {
        return this.F.f();
    }

    @Override // u5.e
    public final boolean h() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        b bVar = this.F;
        return bVar != null ? bVar.g() : super.isOpaque();
    }

    @Override // u5.e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.F.k(drawable);
    }

    @Override // u5.e
    public void setCircularRevealScrimColor(int i9) {
        this.F.l(i9);
    }

    @Override // u5.e
    public void setRevealInfo(d dVar) {
        this.F.m(dVar);
    }

    public CircularRevealCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = new b(this);
    }
}
