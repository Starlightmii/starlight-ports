package com.airbnb.lottie;

import android.content.Context;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.anim.EffectiveAnimationView;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f2802c;

    public /* synthetic */ f(AppCompatImageView appCompatImageView, int i7, int i10) {
        this.f2800a = i10;
        this.f2802c = appCompatImageView;
        this.f2801b = i7;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f2800a) {
            case 0:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f2802c;
                boolean z10 = lottieAnimationView.f2748m;
                int i7 = this.f2801b;
                if (!z10) {
                    return o.e(i7, lottieAnimationView.getContext(), null);
                }
                Context context = lottieAnimationView.getContext();
                return o.e(i7, context, o.j(context, i7));
            default:
                EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) this.f2802c;
                boolean z11 = effectiveAnimationView.f5121o;
                int i10 = this.f2801b;
                if (!z11) {
                    return com.oplus.anim.t.e(i10, effectiveAnimationView.getContext(), null);
                }
                Context context2 = effectiveAnimationView.getContext();
                return com.oplus.anim.t.e(i10, context2, com.oplus.anim.t.i(context2, i10));
        }
    }
}
