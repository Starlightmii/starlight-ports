package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import e6.d;
import e6.e;
import e6.g;
import e6.h;
import e6.i;
import e6.m;
import hg.c;

/* JADX INFO: loaded from: classes.dex */
public final class CircularProgressIndicator extends BaseProgressIndicator<h> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f5676s = R$style.Widget_MaterialComponents_CircularProgressIndicator;

    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final d a(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.circularProgressIndicatorStyle;
        int i10 = f5676s;
        h hVar = new h(context, attributeSet, i9, i10);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.mtrl_progress_circular_inset_medium);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context, attributeSet, R$styleable.CircularProgressIndicator, i9, i10, new int[0]);
        hVar.f8658g = Math.max(c.r(context, typedArrayObtainStyledAttributes, R$styleable.CircularProgressIndicator_indicatorSize, dimensionPixelSize), hVar.f8638a * 2);
        hVar.f8659h = c.r(context, typedArrayObtainStyledAttributes, R$styleable.CircularProgressIndicator_indicatorInset, dimensionPixelSize2);
        hVar.f8660i = typedArrayObtainStyledAttributes.getInt(R$styleable.CircularProgressIndicator_indicatorDirectionCircular, 0);
        typedArrayObtainStyledAttributes.recycle();
        return hVar;
    }

    public int getIndicatorDirection() {
        return ((h) this.f5667a).f8660i;
    }

    public int getIndicatorInset() {
        return ((h) this.f5667a).f8659h;
    }

    public int getIndicatorSize() {
        return ((h) this.f5667a).f8658g;
    }

    public void setIndicatorDirection(int i9) {
        ((h) this.f5667a).f8660i = i9;
        invalidate();
    }

    public void setIndicatorInset(int i9) {
        d dVar = this.f5667a;
        if (((h) dVar).f8659h != i9) {
            ((h) dVar).f8659h = i9;
            invalidate();
        }
    }

    public void setIndicatorSize(int i9) {
        int iMax = Math.max(i9, getTrackThickness() * 2);
        d dVar = this.f5667a;
        if (((h) dVar).f8658g != iMax) {
            ((h) dVar).f8658g = iMax;
            ((h) dVar).getClass();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i9) {
        super.setTrackThickness(i9);
        ((h) this.f5667a).getClass();
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, f5676s);
        Context context2 = getContext();
        h hVar = (h) this.f5667a;
        setIndeterminateDrawable(new m(context2, hVar, new e(hVar), new g(hVar)));
        setProgressDrawable(new i(getContext(), hVar, new e(hVar)));
    }
}
