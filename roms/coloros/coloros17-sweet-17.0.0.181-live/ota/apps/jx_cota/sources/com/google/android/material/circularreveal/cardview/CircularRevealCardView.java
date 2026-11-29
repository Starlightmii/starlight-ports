package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.material.card.MaterialCardView;
import f0.c;
import i6.d;
import i6.e;

/* JADX INFO: loaded from: classes.dex */
public class CircularRevealCardView extends MaterialCardView implements e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c f4393p;

    public CircularRevealCardView(Context context) {
        this(context, null);
    }

    @Override // i6.e
    public final void d() {
        this.f4393p.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        c cVar = this.f4393p;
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
        this.f4393p.getClass();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.f4393p.f5641f;
    }

    @Override // i6.e
    public int getCircularRevealScrimColor() {
        return ((Paint) this.f4393p.d).getColor();
    }

    @Override // i6.e
    public d getRevealInfo() {
        return this.f4393p.b();
    }

    @Override // i6.e
    public final boolean h() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        c cVar = this.f4393p;
        return cVar != null ? cVar.c() : super.isOpaque();
    }

    @Override // i6.e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f4393p.e(drawable);
    }

    @Override // i6.e
    public void setCircularRevealScrimColor(int i7) {
        this.f4393p.f(i7);
    }

    @Override // i6.e
    public void setRevealInfo(d dVar) {
        this.f4393p.g(dVar);
    }

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4393p = new c(this);
    }
}
