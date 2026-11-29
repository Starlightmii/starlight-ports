package com.coui.appcompat.progressbar;

/* JADX INFO: loaded from: classes.dex */
public final class k implements g1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4499b;

    public /* synthetic */ k(Object obj, int i9) {
        this.f4498a = i9;
        this.f4499b = obj;
    }

    @Override // g1.f
    public final void e(g1.h hVar, boolean z10, float f3, float f10) {
        switch (this.f4498a) {
            case 0:
                ((COUILoadProgress) this.f4499b).f4430h = false;
                break;
            default:
                s2.h hVar2 = (s2.h) this.f4499b;
                hVar2.a(0.0f, true);
                hVar.f(hVar2.f12961b);
                break;
        }
    }
}
