package com.google.android.material.appbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements g1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5294b;

    public /* synthetic */ g(Object obj, int i9) {
        this.f5293a = i9;
        this.f5294b = obj;
    }

    @Override // g1.f
    public final void e(g1.h hVar, boolean z10, float f3, float f10) {
        int i9 = this.f5293a;
        Object obj = this.f5294b;
        switch (i9) {
            case 0:
                ((COUIViewOffsetHelper) obj).lambda$ensureSpringAnimation$0(hVar, z10, f3, f10);
                break;
            default:
                ((COUICollapsingToolbarLayout) obj).lambda$initAlphaSpringAnimation$1(hVar, z10, f3, f10);
                break;
        }
    }
}
