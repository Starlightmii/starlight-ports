package com.airbnb.lottie;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f2854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2856c;

    public /* synthetic */ t(x xVar, int i7, int i10) {
        this.f2854a = xVar;
        this.f2855b = i7;
        this.f2856c = i10;
    }

    @Override // com.airbnb.lottie.w
    public final void run() {
        x xVar = this.f2854a;
        j jVar = xVar.f2861a;
        int i7 = this.f2855b;
        int i10 = this.f2856c;
        if (jVar == null) {
            xVar.f2865f.add(new t(xVar, i7, i10));
        } else {
            xVar.f2862b.i(i7, i10 + 0.99f);
        }
    }
}
