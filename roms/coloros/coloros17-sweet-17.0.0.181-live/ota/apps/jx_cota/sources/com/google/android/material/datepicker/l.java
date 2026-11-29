package com.google.android.material.datepicker;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f4459b;

    public l(s sVar, int i7) {
        this.f4459b = sVar;
        this.f4458a = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4459b.f4478i.smoothScrollToPosition(this.f4458a);
    }
}
