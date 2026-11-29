package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.oplus.systemui.plugins.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class B1 extends C0667x1 {
    public final A1 g;
    public Drawable h;
    public ColorStateList i;
    public PorterDuff.Mode j;
    public boolean k;
    public boolean l;

    public B1(A1 a1) {
        super(a1);
        this.i = null;
        this.j = null;
        this.k = false;
        this.l = false;
        this.g = a1;
    }

    public final void C() {
        Drawable drawable = this.h;
        if (drawable != null) {
            if (this.k || this.l) {
                Drawable drawableMutate = drawable.mutate();
                this.h = drawableMutate;
                if (this.k) {
                    AbstractC0090c9.h(drawableMutate, this.i);
                }
                if (this.l) {
                    AbstractC0090c9.i(this.h, this.j);
                }
                if (this.h.isStateful()) {
                    this.h.setState(this.g.getDrawableState());
                }
            }
        }
    }

    public final void D(Canvas canvas) {
        if (this.h != null) {
            A1 a1 = this.g;
            int max = a1.getMax();
            if (max > 1) {
                int intrinsicWidth = this.h.getIntrinsicWidth();
                int intrinsicHeight = this.h.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.h.setBounds(-i, -i2, i, i2);
                float width = ((a1.getWidth() - a1.getPaddingLeft()) - a1.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(a1.getPaddingLeft(), a1.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.h.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.C0667x1
    public final void r(AttributeSet attributeSet, int i) {
        super.r(attributeSet, R.attr.seekBarStyle);
        A1 a1 = this.g;
        Context context = a1.getContext();
        int[] iArr = AbstractC0239hj.g;
        C0222h2 c0222h2L = C0222h2.l(context, attributeSet, iArr, R.attr.seekBarStyle);
        Context context2 = a1.getContext();
        WeakHashMap weakHashMap = Yp.a;
        Vp.d(a1, context2, iArr, attributeSet, (TypedArray) c0222h2L.b, R.attr.seekBarStyle, 0);
        Drawable drawableH = c0222h2L.h(0);
        if (drawableH != null) {
            a1.setThumb(drawableH);
        }
        Drawable drawableG = c0222h2L.g(1);
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.h = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(a1);
            AbstractC0118d9.b(drawableG, a1.getLayoutDirection());
            if (drawableG.isStateful()) {
                drawableG.setState(a1.getDrawableState());
            }
            C();
        }
        a1.invalidate();
        TypedArray typedArray = (TypedArray) c0222h2L.b;
        if (typedArray.hasValue(3)) {
            this.j = AbstractC0173f9.b(typedArray.getInt(3, -1), this.j);
            this.l = true;
        }
        if (typedArray.hasValue(2)) {
            this.i = c0222h2L.f(2);
            this.k = true;
        }
        c0222h2L.n();
        C();
    }
}
