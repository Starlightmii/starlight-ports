package com.oplus.anim;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f5148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f5149c;

    public /* synthetic */ c(i iVar, float f2, int i7) {
        this.f5147a = i7;
        this.f5148b = iVar;
        this.f5149c = f2;
    }

    @Override // com.oplus.anim.h
    public final void run() {
        switch (this.f5147a) {
            case 0:
                i iVar = this.f5148b;
                a aVar = iVar.f5161a;
                float f2 = this.f5149c;
                if (aVar != null) {
                    iVar.r((int) u7.e.d(aVar.f5140k, aVar.f5141l, f2));
                } else {
                    iVar.f5165f.add(new c(iVar, f2, 0));
                }
                break;
            case 1:
                this.f5148b.t(this.f5149c);
                break;
            default:
                i iVar2 = this.f5148b;
                a aVar2 = iVar2.f5161a;
                float f10 = this.f5149c;
                if (aVar2 != null) {
                    float fD = u7.e.d(aVar2.f5140k, aVar2.f5141l, f10);
                    u7.a aVar3 = iVar2.f5162b;
                    aVar3.k(aVar3.f9674k, fD);
                } else {
                    iVar2.f5165f.add(new c(iVar2, f10, 2));
                }
                break;
        }
    }
}
