package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f7259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7260b;
    public final /* synthetic */ int c;

    public /* synthetic */ e(i iVar, int i9, int i10) {
        this.f7259a = iVar;
        this.f7260b = i9;
        this.c = i10;
    }

    @Override // com.oplus.anim.h
    public final void run() {
        i iVar = this.f7259a;
        a aVar = iVar.f7265a;
        int i9 = this.f7260b;
        int i10 = this.c;
        if (aVar == null) {
            iVar.f7269g.add(new e(iVar, i9, i10));
        } else {
            iVar.f7266b.n(i9, i10 + 0.99f);
        }
    }
}
