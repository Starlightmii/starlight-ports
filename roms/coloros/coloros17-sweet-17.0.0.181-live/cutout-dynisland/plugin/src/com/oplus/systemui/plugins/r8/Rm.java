package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Rm extends kotlinx.coroutines.flow.l implements Lm {
    @Override // com.oplus.systemui.plugins.r8.Lm
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f;
            Intrinsics.checkNotNull(objArr);
            numValueOf = Integer.valueOf(((Number) AbstractC0324kl.d(objArr, (this.g + ((long) ((int) ((m() + ((long) this.i)) - this.g)))) - 1)).intValue());
        }
        return numValueOf;
    }

    public final void w(int i) {
        synchronized (this) {
            Object[] objArr = this.f;
            Intrinsics.checkNotNull(objArr);
            o(Integer.valueOf(((Number) AbstractC0324kl.d(objArr, (this.g + ((long) ((int) ((m() + ((long) this.i)) - this.g)))) - 1)).intValue() + i));
        }
    }
}
