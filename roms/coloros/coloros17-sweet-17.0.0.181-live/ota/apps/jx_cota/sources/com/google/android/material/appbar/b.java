package com.google.android.material.appbar;

import y3.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements y3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4204b;

    public /* synthetic */ b(int i7, Object obj) {
        this.f4203a = i7;
        this.f4204b = obj;
    }

    @Override // y3.e
    public final void onAnimationEnd(g gVar, boolean z10, float f2, float f10) {
        int i7 = this.f4203a;
        Object obj = this.f4204b;
        switch (i7) {
            case 0:
                ((COUICollapsableAppBarLayout.ScrollBehavior) obj).lambda$initFollowSpringAnimation$1(gVar, z10, f2, f10);
                break;
            default:
                ((COUICollapsingToolbarLayout) obj).lambda$initAlphaSpringAnimation$1(gVar, z10, f2, f10);
                break;
        }
    }
}
