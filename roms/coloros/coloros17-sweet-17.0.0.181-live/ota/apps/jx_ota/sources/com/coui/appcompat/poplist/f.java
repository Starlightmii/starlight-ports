package com.coui.appcompat.poplist;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f3979b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;

    public /* synthetic */ f(m mVar, View view, int i9, int i10) {
        this.f3978a = i10;
        this.f3979b = mVar;
        this.c = view;
        this.d = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3978a) {
            case 0:
                this.f3979b.x(this.c, this.d);
                break;
            default:
                this.f3979b.x(this.c, this.d);
                break;
        }
    }
}
