package com.coui.appcompat.toolbar;

import com.google.android.material.appbar.COUICollapsingToolbarLayout;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f4047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f4048c;

    public /* synthetic */ c(boolean[] zArr, Runnable runnable, int i7) {
        this.f4046a = i7;
        this.f4047b = zArr;
        this.f4048c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4046a) {
            case 0:
                COUIToolbar.lambda$createStructureSwitchOnceRunnable$0(this.f4047b, this.f4048c);
                break;
            default:
                COUICollapsingToolbarLayout.lambda$performEditModeTransition$2(this.f4047b, this.f4048c);
                break;
        }
    }
}
