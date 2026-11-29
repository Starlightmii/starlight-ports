package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f5151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5152c;

    public /* synthetic */ d(i iVar, int i7, int i10) {
        this.f5150a = i10;
        this.f5151b = iVar;
        this.f5152c = i7;
    }

    @Override // com.oplus.anim.h
    public final void run() {
        switch (this.f5150a) {
            case 0:
                this.f5151b.o(this.f5152c);
                break;
            case 1:
                this.f5151b.n(this.f5152c);
                break;
            default:
                this.f5151b.r(this.f5152c);
                break;
        }
    }
}
