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
    public static final com.coui.appcompat.animation.c V = new com.coui.appcompat.animation.c();
    public static final com.coui.appcompat.animation.b W = new com.coui.appcompat.animation.b(1);
    public static final com.coui.appcompat.animation.b X = new com.coui.appcompat.animation.b(3);
    public static final com.coui.appcompat.animation.b Y = new com.coui.appcompat.animation.b(2);
    public static final ArgbEvaluator Z = new ArgbEvaluator();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final androidx.recyclerview.widget.g f4472a0 = new androidx.recyclerview.widget.g("visualProgress", 3);
    public float A;
    public float B;
    public float C;
    public float D;
    public COUICircularProgressBar E;
    public Paint F;
    public Paint G;
    public Paint H;
    public androidx.dynamicanimation.animation.i I;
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
    public int f4473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4474b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f4479i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h f4480j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4481k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4483m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4484n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f4485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f4486p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4487q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4488r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f4489s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f4490t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f4491u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f4492v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f4493w;
    public float x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f4494y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f4495z;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.F.setColor(this.f4479i.f4470j);
        this.F.setStrokeWidth(this.f4479i.f4465e);
        this.G.setColor(this.f4480j.f4470j);
        this.G.setStrokeWidth(this.f4480j.f4465e);
        canvas.saveLayerAlpha(0.0f, 0.0f, this.f4483m * 2.0f, this.f4484n * 2.0f, this.f4473a);
        h hVar = this.f4479i;
        float f3 = (hVar.f4466f - hVar.f4465e) / 2.0f;
        h hVar2 = this.f4480j;
        float f10 = (hVar2.f4466f - hVar2.f4465e) / 2.0f;
        int i9 = this.f4474b;
        if (i9 != 255) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.f4483m * 2.0f, this.f4484n * 2.0f, i9);
        } else {
            canvas.save();
        }
        canvas.drawCircle(this.f4483m, this.f4484n, f3, this.F);
        canvas.rotate(-90.0f, this.f4483m, this.f4484n);
        h hVar3 = this.f4480j;
        float f11 = hVar3.f4463a;
        float f12 = hVar3.f4464b;
        canvas.drawArc(f11 - f10, f12 - f10, f11 + f10, f12 + f10, 0.0f, Math.max(1.0E-4f, (this.f4481k * 360.0f) / this.c), false, this.G);
        canvas.restore();
        int i10 = this.f4476f;
        if (i10 != 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.f4483m * 2.0f, this.f4484n * 2.0f, i10);
            float f13 = this.f4487q;
            canvas.scale(f13, f13, this.f4483m, this.f4484n);
            this.H.setColor(this.d);
            float f14 = this.f4483m;
            float f15 = f14 - this.f4489s;
            float f16 = this.f4492v / 2.0f;
            float f17 = this.f4484n;
            float f18 = this.f4490t / 2.0f;
            float f19 = this.f4491u;
            canvas.drawRoundRect(f15 - f16, f17 - f18, f14 - f16, f18 + f17, f19, f19, this.H);
            float f20 = this.f4483m;
            float f21 = this.f4492v / 2.0f;
            float f22 = this.f4484n;
            float f23 = this.f4490t / 2.0f;
            float f24 = this.f4491u;
            canvas.drawRoundRect(f21 + f20, f22 - f23, f20 + this.f4489s + f21, f23 + f22, f24, f24, this.H);
            canvas.restore();
        }
        int i11 = this.f4477g;
        if (i11 != 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.f4483m * 2.0f, this.f4484n * 2.0f, i11);
            float f25 = this.f4488r;
            canvas.scale(f25, f25, this.f4483m, this.f4484n);
            this.H.setColor(this.f4475e);
            float f26 = this.f4483m;
            float f27 = this.f4493w / 2.0f;
            float f28 = this.f4484n - this.f4494y;
            canvas.drawRect(f26 - f27, f28, f27 + f26, f28 + this.x, this.H);
            canvas.drawCircle(this.f4483m, this.f4484n + this.A, this.f4495z, this.H);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f4473a;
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
    public final void setAlpha(int i9) {
        this.f4473a = i9;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        invalidateSelf();
    }
}
