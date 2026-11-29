package com.google.android.material.datepicker;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f4444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f4445b;

    public i(j jVar, long j) {
        this.f4445b = jVar;
        this.f4444a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f4445b;
        jVar.f4447a.setError(String.format(jVar.d, com.bumptech.glide.c.f(this.f4444a)));
        jVar.a();
    }
}
