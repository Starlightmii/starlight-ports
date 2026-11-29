package com.google.android.material.appbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4209b;

    public /* synthetic */ e(int i7, Object obj) {
        this.f4208a = i7;
        this.f4209b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f4208a;
        Object obj = this.f4209b;
        switch (i7) {
            case 0:
                ((COUICollapsingToolbarLayout.AnonymousClass4) obj).lambda$onPreDraw$0();
                break;
            default:
                ((COUICollapsableAppBarLayout) obj).updateSubtitle();
                break;
        }
    }
}
