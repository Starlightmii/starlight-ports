package com.oplus.seedling.sdk;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.InterfaceC0033a8;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Z7;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingSdk$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements InterfaceC0033a8 {
    public SeedlingSdk$special$$inlined$CoroutineExceptionHandler$1(Z7 z7) {
        super(z7);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0033a8
    public void handleException(CoroutineContext coroutineContext, Throwable th) {
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingSdkInterface", "CoroutineExceptionHandler \ncoroutineContext " + coroutineContext + "\nmessage： " + th.getMessage(), false, null, false, 0, false, null, 252, null);
    }
}
