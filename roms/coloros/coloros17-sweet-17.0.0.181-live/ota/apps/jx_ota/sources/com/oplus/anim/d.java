package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f7258b;
    public final /* synthetic */ int c;

    public /* synthetic */ d(i iVar, int i9, int i10) {
        this.f7257a = i10;
        this.f7258b = iVar;
        this.c = i9;
    }

    @Override // com.oplus.anim.h
    public final void run() {
        switch (this.f7257a) {
            case 0:
                this.f7258b.o(this.c);
                break;
            case 1:
                this.f7258b.n(this.c);
                break;
            default:
                this.f7258b.r(this.c);
                break;
        }
    }
}
