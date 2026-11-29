package com.bumptech.glide.manager;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f2984b;

    public l(m mVar, boolean z10) {
        this.f2984b = mVar;
        this.f2983a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f2984b;
        mVar.getClass();
        s3.o.a();
        n nVar = (n) mVar.f2986b;
        boolean z10 = nVar.f2987a;
        boolean z11 = this.f2983a;
        nVar.f2987a = z11;
        if (z10 != z11) {
            ((k) nVar.f2988b).a(z11);
        }
    }
}
