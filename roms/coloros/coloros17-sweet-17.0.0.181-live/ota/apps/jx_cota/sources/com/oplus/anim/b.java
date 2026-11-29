package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f5145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f5146c;

    public /* synthetic */ b(i iVar, String str, int i7) {
        this.f5144a = i7;
        this.f5145b = iVar;
        this.f5146c = str;
    }

    @Override // com.oplus.anim.h
    public final void run() {
        switch (this.f5144a) {
            case 0:
                this.f5145b.p(this.f5146c);
                break;
            case 1:
                this.f5145b.q(this.f5146c);
                break;
            default:
                this.f5145b.s(this.f5146c);
                break;
        }
    }
}
