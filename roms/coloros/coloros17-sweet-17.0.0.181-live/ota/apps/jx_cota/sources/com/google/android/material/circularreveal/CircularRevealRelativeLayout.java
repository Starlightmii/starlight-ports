package com.google.android.material.circularreveal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import f0.c;
import i6.d;
import i6.e;

/* JADX INFO: loaded from: classes.dex */
public class CircularRevealRelativeLayout extends RelativeLayout implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4392a;

    public CircularRevealRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // i6.e
    public final void d() {
        this.f4392a.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        c cVar = this.f4392a;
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
        this.f4392a.getClass();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.f4392a.f5641f;
    }

    @Override // i6.e
    public int getCircularRevealScrimColor() {
        return ((Paint) this.f4392a.d).getColor();
    }

    @Override // i6.e
    public d getRevealInfo() {
        return this.f4392a.b();
    }

    @Override // i6.e
    public final boolean h() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        c cVar = this.f4392a;
        return cVar != null ? cVar.c() : super.isOpaque();
    }

    @Override // i6.e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f4392a.e(drawable);
    }

    @Override // i6.e
    public void setCircularRevealScrimColor(int i7) {
        this.f4392a.f(i7);
    }

    @Override // i6.e
    public void setRevealInfo(d dVar) {
        this.f4392a.g(dVar);
    }

    public CircularRevealRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4392a = new c(this);
    }
}
