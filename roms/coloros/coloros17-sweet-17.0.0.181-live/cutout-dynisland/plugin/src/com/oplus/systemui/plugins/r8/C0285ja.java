package com.oplus.systemui.plugins.r8;

import java.io.IOException;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ja, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0285ja extends AbstractC0746zo {
    public AbstractC0746zo a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Tb d;
    public final /* synthetic */ Go e;
    public final /* synthetic */ C0313ka f;

    public C0285ja(C0313ka c0313ka, boolean z, boolean z2, Tb tb, Go go) {
        this.f = c0313ka;
        this.b = z;
        this.c = z2;
        this.d = tb;
        this.e = go;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) throws IOException {
        if (this.b) {
            c0456pd.Z();
            return null;
        }
        AbstractC0746zo abstractC0746zoG = this.a;
        if (abstractC0746zoG == null) {
            abstractC0746zoG = this.d.g(this.f, this.e);
            this.a = abstractC0746zoG;
        }
        return abstractC0746zoG.a(c0456pd);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) throws IOException {
        if (this.c) {
            c0595ud.E();
            return;
        }
        AbstractC0746zo abstractC0746zoG = this.a;
        if (abstractC0746zoG == null) {
            abstractC0746zoG = this.d.g(this.f, this.e);
            this.a = abstractC0746zoG;
        }
        abstractC0746zoG.b(c0595ud, obj);
    }
}
