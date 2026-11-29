package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f5153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5155c;

    public /* synthetic */ e(i iVar, int i7, int i10) {
        this.f5153a = iVar;
        this.f5154b = i7;
        this.f5155c = i10;
    }

    @Override // com.oplus.anim.h
    public final void run() {
        i iVar = this.f5153a;
        a aVar = iVar.f5161a;
        int i7 = this.f5154b;
        int i10 = this.f5155c;
        if (aVar == null) {
            iVar.f5165f.add(new e(iVar, i7, i10));
        } else {
            iVar.f5162b.k(i7, i10 + 0.99f);
        }
    }
}
