package com.oplus.systemui.plugins.r8;

import com.oplus.pantanal.log.common.ILog;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class O5 extends AbstractCoroutineContextElement implements InterfaceC0033a8 {
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0033a8
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        ILog.DefaultImpls.e$default(Oh.b, "CardScope", com.heytap.log.a.B("catch exception: ", th.getMessage()), false, null, false, 0, false, null, 252, null);
    }
}
