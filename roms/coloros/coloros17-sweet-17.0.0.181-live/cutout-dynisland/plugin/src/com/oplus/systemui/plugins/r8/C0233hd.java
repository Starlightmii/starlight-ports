package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0233hd extends I2 {
    public final AbstractC0149ed b;
    public Yg c;
    public final /* synthetic */ C0261id d;
    public final /* synthetic */ Cc e;

    public C0233hd(AbstractC0149ed abstractC0149ed, C0261id c0261id, Cc cc) {
        this.d = c0261id;
        this.e = cc;
        this.b = abstractC0149ed;
    }

    @Override // com.oplus.systemui.plugins.r8.I2
    public final void b(Object obj, Object obj2) {
        kotlinx.coroutines.internal.a aVar = (kotlinx.coroutines.internal.a) obj;
        boolean z = obj2 == null;
        AbstractC0149ed abstractC0149ed = this.b;
        Cc cc = z ? abstractC0149ed : this.c;
        if (cc != null && kotlinx.coroutines.internal.a.b.compareAndSet(aVar, this, cc) && z) {
            Yg yg = this.c;
            Intrinsics.checkNotNull(yg);
            abstractC0149ed.e(yg);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.I2
    public final C0248i0 c(Object obj) {
        if (this.d.z() == this.e) {
            return null;
        }
        return AbstractC0423o8.J0;
    }
}
