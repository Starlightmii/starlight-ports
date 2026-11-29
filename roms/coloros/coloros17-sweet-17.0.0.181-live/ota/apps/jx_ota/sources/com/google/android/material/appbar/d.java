package com.google.android.material.appbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5288b;

    public /* synthetic */ d(Object obj, int i9) {
        this.f5287a = i9;
        this.f5288b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f5287a;
        Object obj = this.f5288b;
        switch (i9) {
            case 0:
                ((COUICollapsingToolbarLayout.AnonymousClass4) obj).lambda$onPreDraw$0();
                break;
            default:
                ((COUICollapsableAppBarLayout) obj).updateSubtitle();
                break;
        }
    }
}
