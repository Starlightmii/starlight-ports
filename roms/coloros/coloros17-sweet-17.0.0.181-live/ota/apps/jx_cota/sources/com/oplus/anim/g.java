package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f5160b;

    public /* synthetic */ g(i iVar, int i7) {
        this.f5159a = i7;
        this.f5160b = iVar;
    }

    @Override // com.oplus.anim.h
    public final void run() {
        switch (this.f5159a) {
            case 0:
                this.f5160b.k();
                break;
            default:
                this.f5160b.m();
                break;
        }
    }
}
