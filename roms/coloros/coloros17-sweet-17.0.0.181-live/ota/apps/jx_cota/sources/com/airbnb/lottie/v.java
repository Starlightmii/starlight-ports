package com.airbnb.lottie;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.appcompat.app.w0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2859a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2860b;

    public /* synthetic */ v(x xVar) {
        this.f2860b = xVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f2859a) {
            case 0:
                x xVar = (x) this.f2860b;
                a aVar = xVar.J;
                if (aVar == null) {
                    aVar = a.f2759a;
                }
                if (aVar != a.f2760b) {
                    m1.c cVar = xVar.f2873o;
                    if (cVar != null) {
                        cVar.r(xVar.f2862b.a());
                    }
                } else {
                    xVar.invalidateSelf();
                }
                break;
            default:
                ((View) ((w0) ((y8.c) this.f2860b).f10811b).d.getParent()).invalidate();
                break;
        }
    }

    public /* synthetic */ v(y8.c cVar, View view) {
        this.f2860b = cVar;
    }
}
