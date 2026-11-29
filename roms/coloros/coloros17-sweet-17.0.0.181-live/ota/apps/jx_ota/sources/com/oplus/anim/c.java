package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f7255b;
    public final /* synthetic */ float c;

    public /* synthetic */ c(i iVar, float f3, int i9) {
        this.f7254a = i9;
        this.f7255b = iVar;
        this.c = f3;
    }

    @Override // com.oplus.anim.h
    public final void run() {
        switch (this.f7254a) {
            case 0:
                i iVar = this.f7255b;
                a aVar = iVar.f7265a;
                float f3 = this.c;
                if (aVar != null) {
                    iVar.r((int) l8.e.d(aVar.f7245k, aVar.f7246l, f3));
                } else {
                    iVar.f7269g.add(new c(iVar, f3, 0));
                }
                break;
            case 1:
                this.f7255b.t(this.c);
                break;
            default:
                i iVar2 = this.f7255b;
                a aVar2 = iVar2.f7265a;
                float f10 = this.c;
                if (aVar2 != null) {
                    float fD = l8.e.d(aVar2.f7245k, aVar2.f7246l, f10);
                    l8.a aVar3 = iVar2.f7266b;
                    aVar3.n(aVar3.f11401p, fD);
                } else {
                    iVar2.f7269g.add(new c(iVar2, f10, 2));
                }
                break;
        }
    }
}
