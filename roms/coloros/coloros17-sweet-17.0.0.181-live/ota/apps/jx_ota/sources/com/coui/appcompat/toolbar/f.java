package com.coui.appcompat.toolbar;

import com.google.android.material.appbar.COUICollapsingToolbarLayout;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f4791b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ f(boolean[] zArr, Runnable runnable, int i9) {
        this.f4790a = i9;
        this.f4791b = zArr;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4790a) {
            case 0:
                COUIToolbar.lambda$createStructureSwitchOnceRunnable$0(this.f4791b, this.c);
                break;
            default:
                COUICollapsingToolbarLayout.lambda$performEditModeTransition$2(this.f4791b, this.c);
                break;
        }
    }
}
