package com.oplus.systemui.plugins.r8;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.JobCancellationException;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.d6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0115d6 extends AbstractC0302k implements InterfaceC0087c6 {
    public final kotlinx.coroutines.channels.a e;

    public AbstractC0115d6(CoroutineContext coroutineContext, kotlinx.coroutines.channels.a aVar) {
        super(coroutineContext, true);
        this.e = aVar;
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id, com.oplus.systemui.plugins.r8.InterfaceC0066bd, com.oplus.systemui.plugins.r8.InterfaceC0406nj
    public final void b(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        Object objZ = z();
        if (objZ instanceof V6) {
            return;
        }
        if ((objZ instanceof C0205gd) && ((C0205gd) objZ).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(p(), null, this);
        }
        n(cancellationException);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0408nl
    public final boolean c(Throwable th) {
        return this.e.l(th, false);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0406nj
    public final R7 e() {
        return this.e.e();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0406nj
    public final Object f() {
        return this.e.f();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0408nl
    public final Object g(Object obj) {
        return this.e.g(obj);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0408nl
    public final Object h(Object obj, Continuation continuation) {
        return this.e.h(obj, continuation);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0406nj
    public final Object i(Continuation continuation) {
        kotlinx.coroutines.channels.a aVar = this.e;
        aVar.getClass();
        Object objB = kotlinx.coroutines.channels.a.B(aVar, (ContinuationImpl) continuation);
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        return objB;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0406nj
    public final C0446p3 iterator() {
        kotlinx.coroutines.channels.a aVar = this.e;
        aVar.getClass();
        return new C0446p3(aVar);
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public final void n(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        this.e.l(cancellationException, true);
        m(cancellationException);
    }
}
