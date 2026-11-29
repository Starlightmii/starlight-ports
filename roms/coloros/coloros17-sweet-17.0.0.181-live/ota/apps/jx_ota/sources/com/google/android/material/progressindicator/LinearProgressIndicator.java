package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.core.view.f0;
import androidx.core.view.t0;
import c7.h;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import e6.d;
import e6.i;
import e6.m;
import e6.n;
import e6.o;
import e6.q;
import e6.r;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<r> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f5677s = R$style.Widget_MaterialComponents_LinearProgressIndicator;

    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final d a(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.linearProgressIndicatorStyle;
        int i10 = f5677s;
        r rVar = new r(context, attributeSet, i9, i10);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context, attributeSet, R$styleable.LinearProgressIndicator, i9, i10, new int[0]);
        rVar.f8701g = typedArrayObtainStyledAttributes.getInt(R$styleable.LinearProgressIndicator_indeterminateAnimationType, 1);
        rVar.f8702h = typedArrayObtainStyledAttributes.getInt(R$styleable.LinearProgressIndicator_indicatorDirectionLinear, 0);
        typedArrayObtainStyledAttributes.recycle();
        rVar.a();
        rVar.f8703i = rVar.f8702h == 1;
        return rVar;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final void b(int i9) {
        d dVar = this.f5667a;
        if (dVar != null && ((r) dVar).f8701g == 0 && isIndeterminate()) {
            return;
        }
        super.b(i9);
    }

    public int getIndeterminateAnimationType() {
        return ((r) this.f5667a).f8701g;
    }

    public int getIndicatorDirection() {
        return ((r) this.f5667a).f8702h;
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        d dVar = this.f5667a;
        r rVar = (r) dVar;
        boolean z11 = true;
        if (((r) dVar).f8702h != 1) {
            WeakHashMap weakHashMap = t0.f1408a;
            if ((f0.d(this) != 1 || ((r) dVar).f8702h != 2) && (f0.d(this) != 0 || ((r) dVar).f8702h != 3)) {
                z11 = false;
            }
        }
        rVar.f8703i = z11;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        int paddingRight = i9 - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i10 - (getPaddingBottom() + getPaddingTop());
        m indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        i progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i9) {
        d dVar = this.f5667a;
        if (((r) dVar).f8701g == i9) {
            return;
        }
        if (c() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        ((r) dVar).f8701g = i9;
        ((r) dVar).a();
        if (i9 == 0) {
            m indeterminateDrawable = getIndeterminateDrawable();
            o oVar = new o((r) dVar);
            indeterminateDrawable.f8681s = oVar;
            oVar.f2750a = indeterminateDrawable;
        } else {
            m indeterminateDrawable2 = getIndeterminateDrawable();
            q qVar = new q(getContext(), (r) dVar);
            indeterminateDrawable2.f8681s = qVar;
            qVar.f2750a = indeterminateDrawable2;
        }
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((r) this.f5667a).a();
    }

    public void setIndicatorDirection(int i9) {
        d dVar = this.f5667a;
        ((r) dVar).f8702h = i9;
        r rVar = (r) dVar;
        boolean z10 = true;
        if (i9 != 1) {
            WeakHashMap weakHashMap = t0.f1408a;
            if ((f0.d(this) != 1 || ((r) dVar).f8702h != 2) && (f0.d(this) != 0 || i9 != 3)) {
                z10 = false;
            }
        }
        rVar.f8703i = z10;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i9) {
        super.setTrackCornerRadius(i9);
        ((r) this.f5667a).a();
        invalidate();
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i9) {
        h qVar;
        super(context, attributeSet, i9, f5677s);
        Context context2 = getContext();
        r rVar = (r) this.f5667a;
        n nVar = new n(rVar);
        if (rVar.f8701g == 0) {
            qVar = new o(rVar);
        } else {
            qVar = new q(context2, rVar);
        }
        setIndeterminateDrawable(new m(context2, rVar, nVar, qVar));
        setProgressDrawable(new i(getContext(), rVar, new n(rVar)));
    }
}
