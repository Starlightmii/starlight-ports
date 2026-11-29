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
public final class l0 extends k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatSeekBar f782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f786i;
    public boolean j;

    public l0(AppCompatSeekBar appCompatSeekBar) {
        super(appCompatSeekBar);
        this.f784g = null;
        this.f785h = null;
        this.f786i = false;
        this.j = false;
        this.f782e = appCompatSeekBar;
    }

    @Override // androidx.appcompat.widget.k0
    public final void b(AttributeSet attributeSet, int i7) {
        super.b(attributeSet, i7);
        AppCompatSeekBar appCompatSeekBar = this.f782e;
        Context context = appCompatSeekBar.getContext();
        int[] iArr = R$styleable.AppCompatSeekBar;
        l3 l3VarF = l3.f(context, attributeSet, iArr, i7, 0);
        Context context2 = appCompatSeekBar.getContext();
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.l0.d(appCompatSeekBar, context2, iArr, attributeSet, l3VarF.f796b, i7, 0);
        Drawable drawableC = l3VarF.c(R$styleable.AppCompatSeekBar_android_thumb);
        if (drawableC != null) {
            appCompatSeekBar.setThumb(drawableC);
        }
        Drawable drawableB = l3VarF.b(R$styleable.AppCompatSeekBar_tickMark);
        Drawable drawable = this.f783f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f783f = drawableB;
        if (drawableB != null) {
            drawableB.setCallback(appCompatSeekBar);
            b0.b.b(drawableB, appCompatSeekBar.getLayoutDirection());
            if (drawableB.isStateful()) {
                drawableB.setState(appCompatSeekBar.getDrawableState());
            }
            f();
        }
        appCompatSeekBar.invalidate();
        int i10 = R$styleable.AppCompatSeekBar_tickMarkTintMode;
        TypedArray typedArray = l3VarF.f796b;
        if (typedArray.hasValue(i10)) {
            this.f785h = l1.b(typedArray.getInt(i10, -1), this.f785h);
            this.j = true;
        }
        int i11 = R$styleable.AppCompatSeekBar_tickMarkTint;
        if (typedArray.hasValue(i11)) {
            this.f784g = l3VarF.a(i11);
            this.f786i = true;
        }
        l3VarF.g();
        f();
    }

    public final void f() {
        Drawable drawable = this.f783f;
        if (drawable != null) {
            if (this.f786i || this.j) {
                Drawable drawableMutate = drawable.mutate();
                this.f783f = drawableMutate;
                if (this.f786i) {
                    b0.a.h(drawableMutate, this.f784g);
                }
                if (this.j) {
                    b0.a.i(this.f783f, this.f785h);
                }
                if (this.f783f.isStateful()) {
                    this.f783f.setState(this.f782e.getDrawableState());
                }
            }
        }
    }

    public final void g(Canvas canvas) {
        if (this.f783f != null) {
            AppCompatSeekBar appCompatSeekBar = this.f782e;
            int max = appCompatSeekBar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f783f.getIntrinsicWidth();
                int intrinsicHeight = this.f783f.getIntrinsicHeight();
                int i7 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i10 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f783f.setBounds(-i7, -i10, i7, i10);
                float width = ((appCompatSeekBar.getWidth() - appCompatSeekBar.getPaddingLeft()) - appCompatSeekBar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(appCompatSeekBar.getPaddingLeft(), appCompatSeekBar.getHeight() / 2);
                for (int i11 = 0; i11 <= max; i11++) {
                    this.f783f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
