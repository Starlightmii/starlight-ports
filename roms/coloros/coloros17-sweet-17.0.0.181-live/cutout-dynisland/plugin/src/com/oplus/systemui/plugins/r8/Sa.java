package com.oplus.systemui.plugins.r8;

import kotlinx.coroutines.flow.internal.ChildCancelledException;

/* JADX INFO: loaded from: classes.dex */
public final class Sa extends C0602uk {
    @Override // com.oplus.systemui.plugins.r8.C0261id
    public final boolean q(Throwable th) {
        if (th instanceof ChildCancelledException) {
            return true;
        }
        return m(th);
    }
}
