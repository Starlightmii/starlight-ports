package com.google.android.material.circularreveal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import sc.b;
import u5.d;
import u5.e;

/* JADX INFO: loaded from: classes.dex */
public class CircularRevealRelativeLayout extends RelativeLayout implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f5467a;

    public CircularRevealRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // u5.e
    public final void d() {
        this.f5467a.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        b bVar = this.f5467a;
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
        this.f5467a.getClass();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.f5467a.f13064e;
    }

    @Override // u5.e
    public int getCircularRevealScrimColor() {
        return ((Paint) this.f5467a.c).getColor();
    }

    @Override // u5.e
    public d getRevealInfo() {
        return this.f5467a.f();
    }

    @Override // u5.e
    public final boolean h() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        b bVar = this.f5467a;
        return bVar != null ? bVar.g() : super.isOpaque();
    }

    @Override // u5.e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f5467a.k(drawable);
    }

    @Override // u5.e
    public void setCircularRevealScrimColor(int i9) {
        this.f5467a.l(i9);
    }

    @Override // u5.e
    public void setRevealInfo(d dVar) {
        this.f5467a.m(dVar);
    }

    public CircularRevealRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5467a = new b(this);
    }
}
