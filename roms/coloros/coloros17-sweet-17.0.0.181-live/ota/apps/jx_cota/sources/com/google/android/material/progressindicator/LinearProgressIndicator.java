package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import i0.o0;
import java.util.WeakHashMap;
import l.k;
import s6.d;
import s6.i;
import s6.m;
import s6.n;
import s6.o;
import s6.q;
import s6.r;

/* JADX INFO: loaded from: classes.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<r> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f4656m = R$style.Widget_MaterialComponents_LinearProgressIndicator;

    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final d a(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.linearProgressIndicatorStyle;
        int i10 = f4656m;
        r rVar = new r(context, attributeSet, i7, i10);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context, attributeSet, R$styleable.LinearProgressIndicator, i7, i10, new int[0]);
        rVar.f9041g = typedArrayObtainStyledAttributes.getInt(R$styleable.LinearProgressIndicator_indeterminateAnimationType, 1);
        rVar.f9042h = typedArrayObtainStyledAttributes.getInt(R$styleable.LinearProgressIndicator_indicatorDirectionLinear, 0);
        typedArrayObtainStyledAttributes.recycle();
        rVar.a();
        rVar.f9043i = rVar.f9042h == 1;
        return rVar;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final void b(int i7) {
        d dVar = this.f4646a;
        if (dVar != null && ((r) dVar).f9041g == 0 && isIndeterminate()) {
            return;
        }
        super.b(i7);
    }

    public int getIndeterminateAnimationType() {
        return ((r) this.f4646a).f9041g;
    }

    public int getIndicatorDirection() {
        return ((r) this.f4646a).f9042h;
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        d dVar = this.f4646a;
        r rVar = (r) dVar;
        boolean z11 = true;
        if (((r) dVar).f9042h != 1) {
            WeakHashMap weakHashMap = o0.f6329a;
            if ((getLayoutDirection() != 1 || ((r) dVar).f9042h != 2) && (getLayoutDirection() != 0 || ((r) dVar).f9042h != 3)) {
                z11 = false;
            }
        }
        rVar.f9043i = z11;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        int paddingRight = i7 - (getPaddingRight() + getPaddingLeft());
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

    public void setIndeterminateAnimationType(int i7) {
        d dVar = this.f4646a;
        if (((r) dVar).f9041g == i7) {
            return;
        }
        if (c() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        ((r) dVar).f9041g = i7;
        ((r) dVar).a();
        if (i7 == 0) {
            m indeterminateDrawable = getIndeterminateDrawable();
            o oVar = new o((r) dVar);
            indeterminateDrawable.f9022m = oVar;
            oVar.f6864a = indeterminateDrawable;
        } else {
            m indeterminateDrawable2 = getIndeterminateDrawable();
            q qVar = new q(getContext(), (r) dVar);
            indeterminateDrawable2.f9022m = qVar;
            qVar.f6864a = indeterminateDrawable2;
        }
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((r) this.f4646a).a();
    }

    public void setIndicatorDirection(int i7) {
        d dVar = this.f4646a;
        ((r) dVar).f9042h = i7;
        r rVar = (r) dVar;
        boolean z10 = true;
        if (i7 != 1) {
            WeakHashMap weakHashMap = o0.f6329a;
            if ((getLayoutDirection() != 1 || ((r) dVar).f9042h != 2) && (getLayoutDirection() != 0 || i7 != 3)) {
                z10 = false;
            }
        }
        rVar.f9043i = z10;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i7) {
        super.setTrackCornerRadius(i7);
        ((r) this.f4646a).a();
        invalidate();
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i7) {
        k qVar;
        super(context, attributeSet, i7, f4656m);
        Context context2 = getContext();
        r rVar = (r) this.f4646a;
        n nVar = new n(rVar);
        if (rVar.f9041g == 0) {
            qVar = new o(rVar);
        } else {
            qVar = new q(context2, rVar);
        }
        setIndeterminateDrawable(new m(context2, rVar, nVar, qVar));
        setProgressDrawable(new i(getContext(), rVar, new n(rVar)));
    }
}
