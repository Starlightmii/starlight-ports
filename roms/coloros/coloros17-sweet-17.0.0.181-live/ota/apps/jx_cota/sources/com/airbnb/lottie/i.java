package com.airbnb.lottie;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class i implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f2813b;

    public i(LottieAnimationView lottieAnimationView, int i7) {
        this.f2812a = i7;
        switch (i7) {
            case 1:
                this.f2813b = new WeakReference(lottieAnimationView);
                break;
            default:
                this.f2813b = new WeakReference(lottieAnimationView);
                break;
        }
    }

    @Override // com.airbnb.lottie.z
    public final void a(Object obj) {
        switch (this.f2812a) {
            case 0:
                Throwable th = (Throwable) obj;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f2813b.get();
                if (lottieAnimationView != null) {
                    int i7 = lottieAnimationView.f2743g;
                    if (i7 != 0) {
                        lottieAnimationView.setImageResource(i7);
                    }
                    z zVar = lottieAnimationView.f2742f;
                    if (zVar == null) {
                        zVar = LottieAnimationView.f2740r;
                    }
                    zVar.a(th);
                    break;
                }
                break;
            default:
                j jVar = (j) obj;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.f2813b.get();
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setComposition(jVar);
                    break;
                }
                break;
        }
    }
}
