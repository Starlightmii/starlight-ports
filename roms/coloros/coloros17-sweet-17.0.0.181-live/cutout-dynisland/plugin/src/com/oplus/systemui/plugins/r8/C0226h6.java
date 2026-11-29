package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.h6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0226h6 extends C0254i6 {
    public final Throwable a;

    public C0226h6(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0226h6) {
            return Intrinsics.areEqual(this.a, ((C0226h6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // com.oplus.systemui.plugins.r8.C0254i6
    public final String toString() {
        return "Closed(" + this.a + ')';
    }
}
