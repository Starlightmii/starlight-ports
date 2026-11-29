package com.oplus.systemui.plugins.r8;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.c8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0089c8 {
    public static final void a(CoroutineContext coroutineContext, Throwable th) {
        try {
            InterfaceC0033a8 interfaceC0033a8 = (InterfaceC0033a8) coroutineContext.get(Z7.b);
            if (interfaceC0033a8 != null) {
                interfaceC0033a8.handleException(coroutineContext, th);
            } else {
                AbstractC0423o8.A(coroutineContext, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC0324kl.f(runtimeException, th);
                th = runtimeException;
            }
            AbstractC0423o8.A(coroutineContext, th);
        }
    }
}
