package kotlinx.coroutines;

import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C5;
import com.oplus.systemui.plugins.r8.O8;
import com.oplus.systemui.plugins.r8.Y7;
import com.oplus.systemui.plugins.r8.fr;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends AbstractCoroutineContextElement implements ContinuationInterceptor {
    public static final Y7 b = new Y7(ContinuationInterceptor.Key, new Function1<CoroutineContext.Element, c>() { // from class: kotlinx.coroutines.CoroutineDispatcher$Key$1
        @Override // kotlin.jvm.functions.Function1
        public final c invoke(CoroutineContext.Element element) {
            CoroutineContext.Element element2 = element;
            if (element2 instanceof c) {
                return (c) element2;
            }
            return null;
        }
    });

    public c() {
        super(ContinuationInterceptor.Key);
    }

    public abstract void A(CoroutineContext coroutineContext, Runnable runnable);

    public void B(CoroutineContext coroutineContext, Runnable runnable) {
        A(coroutineContext, runnable);
    }

    public boolean C() {
        return !(this instanceof h);
    }

    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(CoroutineContext.Key key) {
        return ContinuationInterceptor.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.ContinuationInterceptor
    public final Continuation interceptContinuation(Continuation continuation) {
        return new O8(this, continuation);
    }

    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key key) {
        return ContinuationInterceptor.DefaultImpls.minusKey(this, key);
    }

    @Override // kotlin.coroutines.ContinuationInterceptor
    public final void releaseInterceptedContinuation(Continuation continuation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        O8 o8 = (O8) continuation;
        o8.getClass();
        do {
            atomicReferenceFieldUpdater = O8.i;
        } while (atomicReferenceFieldUpdater.get(o8) == fr.g);
        Object obj = atomicReferenceFieldUpdater.get(o8);
        C5 c5 = obj instanceof C5 ? (C5) obj : null;
        if (c5 != null) {
            c5.l();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0423o8.t(this);
    }
}
