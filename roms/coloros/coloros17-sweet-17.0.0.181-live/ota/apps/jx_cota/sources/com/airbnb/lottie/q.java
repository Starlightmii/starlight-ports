package com.airbnb.lottie;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f2846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2847c;

    public /* synthetic */ q(x xVar, int i7, int i10) {
        this.f2845a = i10;
        this.f2846b = xVar;
        this.f2847c = i7;
    }

    @Override // com.airbnb.lottie.w
    public final void run() {
        switch (this.f2845a) {
            case 0:
                this.f2846b.n(this.f2847c);
                break;
            case 1:
                this.f2846b.q(this.f2847c);
                break;
            default:
                this.f2846b.m(this.f2847c);
                break;
        }
    }
}
