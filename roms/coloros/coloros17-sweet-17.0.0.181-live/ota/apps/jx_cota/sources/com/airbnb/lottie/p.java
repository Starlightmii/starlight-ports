package com.airbnb.lottie;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f2843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2844c;

    public /* synthetic */ p(x xVar, String str, int i7) {
        this.f2842a = i7;
        this.f2843b = xVar;
        this.f2844c = str;
    }

    @Override // com.airbnb.lottie.w
    public final void run() {
        switch (this.f2842a) {
            case 0:
                this.f2843b.p(this.f2844c);
                break;
            case 1:
                this.f2843b.o(this.f2844c);
                break;
            default:
                this.f2843b.r(this.f2844c);
                break;
        }
    }
}
