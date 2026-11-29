package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.uo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0606uo implements Ao {
    public final Go b;
    public final boolean c;
    public final C0696y2 d;

    public C0606uo(C0696y2 c0696y2, Go go, boolean z) {
        this.d = c0696y2;
        this.b = go;
        this.c = z;
    }

    @Override // com.oplus.systemui.plugins.r8.Ao
    public final AbstractC0746zo a(Tb tb, Go go) {
        Go go2 = this.b;
        if (go2 == null) {
            throw null;
        }
        if (go2.equals(go) || (this.c && go2.b == go.a)) {
            return new C0634vo(this.d, tb, go, this, true);
        }
        return null;
    }
}
