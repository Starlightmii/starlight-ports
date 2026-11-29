package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import f0.c;
import i6.d;
import i6.e;

/* JADX INFO: loaded from: classes.dex */
public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements e {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final c f4394z;

    public CircularRevealCoordinatorLayout(Context context) {
        this(context, null);
    }

    @Override // i6.e
    public final void d() {
        this.f4394z.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        c cVar = this.f4394z;
        if (cVar != null) {
            cVar.a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // i6.e
    public final void e(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // i6.e
    public final void f() {
        this.f4394z.getClass();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.f4394z.f5641f;
    }

    @Override // i6.e
    public int getCircularRevealScrimColor() {
        return ((Paint) this.f4394z.d).getColor();
    }

    @Override // i6.e
    public d getRevealInfo() {
        return this.f4394z.b();
    }

    @Override // i6.e
    public final boolean h() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        c cVar = this.f4394z;
        return cVar != null ? cVar.c() : super.isOpaque();
    }

    @Override // i6.e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f4394z.e(drawable);
    }

    @Override // i6.e
    public void setCircularRevealScrimColor(int i7) {
        this.f4394z.f(i7);
    }

    @Override // i6.e
    public void setRevealInfo(d dVar) {
        this.f4394z.g(dVar);
    }

    public CircularRevealCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4394z = new c(this);
    }
}
