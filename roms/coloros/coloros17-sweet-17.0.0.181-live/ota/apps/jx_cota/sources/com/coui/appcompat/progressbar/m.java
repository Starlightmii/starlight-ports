package com.coui.appcompat.progressbar;

/* JADX INFO: loaded from: classes.dex */
public final class m implements y3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3682b;

    public /* synthetic */ m(int i7, Object obj) {
        this.f3681a = i7;
        this.f3682b = obj;
    }

    @Override // y3.e
    public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
        switch (this.f3681a) {
            case 0:
                ((COUILoadProgress) this.f3682b).f3611h = false;
                break;
            default:
                l5.h hVar = (l5.h) this.f3682b;
                hVar.a(0.0f, true);
                gVar.f(hVar.f6994b);
                break;
        }
    }
}
