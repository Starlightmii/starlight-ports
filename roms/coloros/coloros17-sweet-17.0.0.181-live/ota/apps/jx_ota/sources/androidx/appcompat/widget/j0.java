package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.R$styleable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatSeekBar f785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f790j;

    public j0(AppCompatSeekBar appCompatSeekBar) {
        super(appCompatSeekBar);
        this.f787g = null;
        this.f788h = null;
        this.f789i = false;
        this.f790j = false;
        this.f785e = appCompatSeekBar;
    }

    @Override // androidx.appcompat.widget.i0
    public final void d(AttributeSet attributeSet, int i9) {
        super.d(attributeSet, i9);
        AppCompatSeekBar appCompatSeekBar = this.f785e;
        Context context = appCompatSeekBar.getContext();
        int[] iArr = R$styleable.AppCompatSeekBar;
        n3 n3VarF = n3.f(context, attributeSet, iArr, i9, 0);
        Context context2 = appCompatSeekBar.getContext();
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.q0.c(appCompatSeekBar, context2, iArr, attributeSet, n3VarF.f820b, i9, 0);
        Drawable drawableC = n3VarF.c(R$styleable.AppCompatSeekBar_android_thumb);
        if (drawableC != null) {
            appCompatSeekBar.setThumb(drawableC);
        }
        Drawable drawableB = n3VarF.b(R$styleable.AppCompatSeekBar_tickMark);
        Drawable drawable = this.f786f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f786f = drawableB;
        if (drawableB != null) {
            drawableB.setCallback(appCompatSeekBar);
            v.c.b(drawableB, androidx.core.view.f0.d(appCompatSeekBar));
            if (drawableB.isStateful()) {
                drawableB.setState(appCompatSeekBar.getDrawableState());
            }
            h();
        }
        appCompatSeekBar.invalidate();
        int i10 = R$styleable.AppCompatSeekBar_tickMarkTintMode;
        TypedArray typedArray = n3VarF.f820b;
        if (typedArray.hasValue(i10)) {
            this.f788h = l1.b(typedArray.getInt(i10, -1), this.f788h);
            this.f790j = true;
        }
        int i11 = R$styleable.AppCompatSeekBar_tickMarkTint;
        if (typedArray.hasValue(i11)) {
            this.f787g = n3VarF.a(i11);
            this.f789i = true;
        }
        n3VarF.g();
        h();
    }

    public final void h() {
        Drawable drawable = this.f786f;
        if (drawable != null) {
            if (this.f789i || this.f790j) {
                Drawable drawableMutate = drawable.mutate();
                this.f786f = drawableMutate;
                if (this.f789i) {
                    v.b.h(drawableMutate, this.f787g);
                }
                if (this.f790j) {
                    v.b.i(this.f786f, this.f788h);
                }
                if (this.f786f.isStateful()) {
                    this.f786f.setState(this.f785e.getDrawableState());
                }
            }
        }
    }

    public final void i(Canvas canvas) {
        if (this.f786f != null) {
            AppCompatSeekBar appCompatSeekBar = this.f785e;
            int max = appCompatSeekBar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f786f.getIntrinsicWidth();
                int intrinsicHeight = this.f786f.getIntrinsicHeight();
                int i9 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i10 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f786f.setBounds(-i9, -i10, i9, i10);
                float width = ((appCompatSeekBar.getWidth() - appCompatSeekBar.getPaddingLeft()) - appCompatSeekBar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(appCompatSeekBar.getPaddingLeft(), appCompatSeekBar.getHeight() / 2);
                for (int i11 = 0; i11 <= max; i11++) {
                    this.f786f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
