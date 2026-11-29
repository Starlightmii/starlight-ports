package com.coui.appcompat.progressbar;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Drawable {
    public static final x3.c V = new x3.c();
    public static final x3.b W = new x3.b(1);
    public static final x3.b X = new x3.b(3);
    public static final x3.b Y = new x3.b(2);
    public static final ArgbEvaluator Z = new ArgbEvaluator();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final androidx.recyclerview.widget.f f3651a0 = new androidx.recyclerview.widget.f(1);
    public float A;
    public float B;
    public float C;
    public float D;
    public COUICircularProgressBar E;
    public Paint F;
    public Paint G;
    public Paint H;
    public q0.i I;
    public AnimatorSet J;
    public AnimatorSet K;
    public AnimatorSet L;
    public AnimatorSet M;
    public ValueAnimator N;
    public ValueAnimator O;
    public ValueAnimator P;
    public ValueAnimator Q;
    public ValueAnimator R;
    public ValueAnimator S;
    public ValueAnimator T;
    public ValueAnimator U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3654c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f3659i;
    public h j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3660k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3661l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3662m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3663n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f3664o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3665p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3666q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3667r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f3668s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f3669t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f3670u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f3671v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f3672w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f3673x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f3674y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f3675z;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.F.setColor(this.f3659i.j);
        this.F.setStrokeWidth(this.f3659i.f3645e);
        this.G.setColor(this.j.j);
        this.G.setStrokeWidth(this.j.f3645e);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.f3662m * 2.0f, this.f3663n * 2.0f, this.f3652a);
        h hVar = this.f3659i;
        float f2 = (hVar.f3646f - hVar.f3645e) / 2.0f;
        h hVar2 = this.j;
        float f10 = (hVar2.f3646f - hVar2.f3645e) / 2.0f;
        int i7 = this.f3653b;
        if (i7 != 255) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.f3662m * 2.0f, this.f3663n * 2.0f, i7);
        } else {
            canvas.save();
        }
        canvas.drawCircle(this.f3662m, this.f3663n, f2, this.F);
        canvas.rotate(-90.0f, this.f3662m, this.f3663n);
        h hVar3 = this.j;
        float f11 = hVar3.f3642a;
        float f12 = hVar3.f3643b;
        canvas.drawArc(f11 - f10, f12 - f10, f11 + f10, f12 + f10, 0.0f, Math.max(1.0E-4f, (this.f3660k * 360.0f) / this.f3654c), false, this.G);
        canvas.restore();
        int i10 = this.f3656f;
        if (i10 != 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.f3662m * 2.0f, this.f3663n * 2.0f, i10);
            float f13 = this.f3666q;
            canvas.scale(f13, f13, this.f3662m, this.f3663n);
            this.H.setColor(this.d);
            float f14 = this.f3662m;
            float f15 = f14 - this.f3668s;
            float f16 = this.f3671v / 2.0f;
            float f17 = this.f3663n;
            float f18 = this.f3669t / 2.0f;
            float f19 = f17 + f18;
            float f20 = this.f3670u;
            canvas.drawRoundRect(f15 - f16, f17 - f18, f14 - f16, f19, f20, f20, this.H);
            float f21 = this.f3662m;
            float f22 = this.f3671v / 2.0f;
            float f23 = this.f3663n;
            float f24 = this.f3669t / 2.0f;
            float f25 = this.f3670u;
            canvas.drawRoundRect(f22 + f21, f23 - f24, f21 + this.f3668s + f22, f24 + f23, f25, f25, this.H);
            canvas.restore();
        }
        int i11 = this.f3657g;
        if (i11 != 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.f3662m * 2.0f, this.f3663n * 2.0f, i11);
            float f26 = this.f3667r;
            canvas.scale(f26, f26, this.f3662m, this.f3663n);
            this.H.setColor(this.f3655e);
            float f27 = this.f3662m;
            float f28 = this.f3672w / 2.0f;
            float f29 = this.f3663n - this.f3674y;
            canvas.drawRect(f27 - f28, f29, f27 + f28, this.f3673x + f29, this.H);
            canvas.drawCircle(this.f3662m, this.f3663n + this.A, this.f3675z, this.H);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f3652a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        COUICircularProgressBar cOUICircularProgressBar = this.E;
        if (cOUICircularProgressBar != null) {
            cOUICircularProgressBar.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        this.f3652a = i7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        invalidateSelf();
    }
}
