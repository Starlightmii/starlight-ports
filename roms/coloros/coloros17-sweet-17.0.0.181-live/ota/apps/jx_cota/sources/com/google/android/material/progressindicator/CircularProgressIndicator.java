package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import s6.d;
import s6.e;
import s6.g;
import s6.h;
import s6.i;
import s6.m;

/* JADX INFO: loaded from: classes.dex */
public final class CircularProgressIndicator extends BaseProgressIndicator<h> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f4655m = R$style.Widget_MaterialComponents_CircularProgressIndicator;

    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final d a(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.circularProgressIndicatorStyle;
        int i10 = f4655m;
        h hVar = new h(context, attributeSet, i7, i10);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.mtrl_progress_circular_inset_medium);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context, attributeSet, R$styleable.CircularProgressIndicator, i7, i10, new int[0]);
        hVar.f8999g = Math.max(z7.d.g(context, typedArrayObtainStyledAttributes, R$styleable.CircularProgressIndicator_indicatorSize, dimensionPixelSize), hVar.f8978a * 2);
        hVar.f9000h = z7.d.g(context, typedArrayObtainStyledAttributes, R$styleable.CircularProgressIndicator_indicatorInset, dimensionPixelSize2);
        hVar.f9001i = typedArrayObtainStyledAttributes.getInt(R$styleable.CircularProgressIndicator_indicatorDirectionCircular, 0);
        typedArrayObtainStyledAttributes.recycle();
        return hVar;
    }

    public int getIndicatorDirection() {
        return ((h) this.f4646a).f9001i;
    }

    public int getIndicatorInset() {
        return ((h) this.f4646a).f9000h;
    }

    public int getIndicatorSize() {
        return ((h) this.f4646a).f8999g;
    }

    public void setIndicatorDirection(int i7) {
        ((h) this.f4646a).f9001i = i7;
        invalidate();
    }

    public void setIndicatorInset(int i7) {
        d dVar = this.f4646a;
        if (((h) dVar).f9000h != i7) {
            ((h) dVar).f9000h = i7;
            invalidate();
        }
    }

    public void setIndicatorSize(int i7) {
        int iMax = Math.max(i7, getTrackThickness() * 2);
        d dVar = this.f4646a;
        if (((h) dVar).f8999g != iMax) {
            ((h) dVar).f8999g = iMax;
            ((h) dVar).getClass();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i7) {
        super.setTrackThickness(i7);
        ((h) this.f4646a).getClass();
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, f4655m);
        Context context2 = getContext();
        h hVar = (h) this.f4646a;
        setIndeterminateDrawable(new m(context2, hVar, new e(hVar), new g(hVar)));
        setProgressDrawable(new i(getContext(), hVar, new e(hVar)));
    }
}
