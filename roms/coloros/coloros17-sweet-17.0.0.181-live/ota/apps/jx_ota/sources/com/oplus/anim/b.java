package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f7251b;
    public final /* synthetic */ String c;

    public /* synthetic */ b(i iVar, String str, int i9) {
        this.f7250a = i9;
        this.f7251b = iVar;
        this.c = str;
    }

    @Override // com.oplus.anim.h
    public final void run() {
        switch (this.f7250a) {
            case 0:
                this.f7251b.p(this.c);
                break;
            case 1:
                this.f7251b.q(this.c);
                break;
            default:
                this.f7251b.s(this.c);
                break;
        }
    }
}
