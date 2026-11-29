package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f7264b;

    public /* synthetic */ g(i iVar, int i9) {
        this.f7263a = i9;
        this.f7264b = iVar;
    }

    @Override // com.oplus.anim.h
    public final void run() {
        switch (this.f7263a) {
            case 0:
                this.f7264b.k();
                break;
            default:
                this.f7264b.m();
                break;
        }
    }
}
