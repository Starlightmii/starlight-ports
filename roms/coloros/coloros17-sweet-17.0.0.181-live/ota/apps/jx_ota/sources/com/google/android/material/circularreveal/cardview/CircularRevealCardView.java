package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.material.card.MaterialCardView;
import sc.b;
import u5.d;
import u5.e;

/* JADX INFO: loaded from: classes.dex */
public class CircularRevealCardView extends MaterialCardView implements e {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f5468v;

    public CircularRevealCardView(Context context) {
        this(context, null);
    }

    @Override // u5.e
    public final void d() {
        this.f5468v.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        b bVar = this.f5468v;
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
        this.f5468v.getClass();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.f5468v.f13064e;
    }

    @Override // u5.e
    public int getCircularRevealScrimColor() {
        return ((Paint) this.f5468v.c).getColor();
    }

    @Override // u5.e
    public d getRevealInfo() {
        return this.f5468v.f();
    }

    @Override // u5.e
    public final boolean h() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        b bVar = this.f5468v;
        return bVar != null ? bVar.g() : super.isOpaque();
    }

    @Override // u5.e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f5468v.k(drawable);
    }

    @Override // u5.e
    public void setCircularRevealScrimColor(int i9) {
        this.f5468v.l(i9);
    }

    @Override // u5.e
    public void setRevealInfo(d dVar) {
        this.f5468v.m(dVar);
    }

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5468v = new b(this);
    }
}
