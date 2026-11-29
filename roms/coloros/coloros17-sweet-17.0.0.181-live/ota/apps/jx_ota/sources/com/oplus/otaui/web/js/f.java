package com.oplus.otaui.web.js;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8341a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a8.d f8342b;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8341a) {
            case 0:
                ((h) this.f8342b.c).a(true);
                break;
            default:
                ((h) this.f8342b.c).a(false);
                break;
        }
    }

    public /* synthetic */ f(a8.d dVar, String str) {
        this.f8342b = dVar;
    }
}
