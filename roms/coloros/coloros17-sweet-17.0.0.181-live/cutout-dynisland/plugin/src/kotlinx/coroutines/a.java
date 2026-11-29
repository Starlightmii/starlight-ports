package kotlinx.coroutines;

import com.oplus.systemui.plugins.r8.A8;
import com.oplus.systemui.plugins.r8.AbstractC0745zn;
import com.oplus.systemui.plugins.r8.C0038ad;
import com.oplus.systemui.plugins.r8.C0234he;
import com.oplus.systemui.plugins.r8.C0261id;
import com.oplus.systemui.plugins.r8.C0278j3;
import com.oplus.systemui.plugins.r8.C0492ql;
import com.oplus.systemui.plugins.r8.C0602uk;
import com.oplus.systemui.plugins.r8.Cc;
import com.oplus.systemui.plugins.r8.Cm;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.InterfaceC0066bd;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Mf;
import com.oplus.systemui.plugins.r8.P8;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.U9;
import com.oplus.systemui.plugins.r8.V6;
import com.oplus.systemui.plugins.r8.Vo;
import com.oplus.systemui.plugins.r8.fr;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(CoroutineContext coroutineContext, CancellationException cancellationException) {
        InterfaceC0066bd interfaceC0066bd = (InterfaceC0066bd) coroutineContext.get(C0038ad.b);
        if (interfaceC0066bd != null) {
            interfaceC0066bd.b(cancellationException);
        }
    }

    public static void b(c cVar) {
        C0038ad c0038ad = C0038ad.b;
        cVar.getClass();
        InterfaceC0066bd interfaceC0066bd = (InterfaceC0066bd) ContinuationInterceptor.DefaultImpls.get(cVar, c0038ad);
        if (interfaceC0066bd != null) {
            JobSupport$children$1 block = new JobSupport$children$1((C0261id) interfaceC0066bd, null);
            Intrinsics.checkNotNullParameter(block, "block");
            Intrinsics.checkNotNullParameter(block, "block");
            C0492ql c0492ql = new C0492ql();
            c0492ql.e = IntrinsicsKt.createCoroutineUnintercepted(block, c0492ql, c0492ql);
            while (c0492ql.hasNext()) {
                ((InterfaceC0066bd) c0492ql.next()).b(null);
            }
        }
    }

    public static final void c(CoroutineContext coroutineContext) {
        InterfaceC0066bd interfaceC0066bd = (InterfaceC0066bd) coroutineContext.get(C0038ad.b);
        if (interfaceC0066bd != null && !interfaceC0066bd.a()) {
            throw ((C0261id) interfaceC0066bd).u();
        }
    }

    public static Cm d(InterfaceC0172f8 interfaceC0172f8, CoroutineContext coroutineContext, Function2 function2, int i) {
        CoroutineStart coroutineStart = CoroutineStart.e;
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.b;
        }
        CoroutineContext coroutineContextA = b.a(interfaceC0172f8.d(), coroutineContext, true);
        A8 a8 = R8.b;
        if (coroutineContextA != a8 && coroutineContextA.get(ContinuationInterceptor.Key) == null) {
            coroutineContextA = coroutineContextA.plus(a8);
        }
        Cm c0234he = coroutineStart == CoroutineStart.c ? new C0234he(coroutineContextA, function2) : new Cm(coroutineContextA, true);
        c0234he.R(coroutineStart, c0234he, function2);
        return c0234he;
    }

    public static final void e(Mf mf, Function2 function2) throws Throwable {
        U9 u9A;
        CoroutineContext coroutineContextA;
        Thread threadCurrentThread = Thread.currentThread();
        ContinuationInterceptor.Key key = ContinuationInterceptor.Key;
        mf.getClass();
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) ContinuationInterceptor.DefaultImpls.get(mf, key);
        if (continuationInterceptor == null) {
            u9A = AbstractC0745zn.a();
            coroutineContextA = b.a(EmptyCoroutineContext.INSTANCE, mf.plus(u9A), true);
            A8 a8 = R8.b;
            if (coroutineContextA != a8 && coroutineContextA.get(key) == null) {
                coroutineContextA = coroutineContextA.plus(a8);
            }
        } else {
            if (continuationInterceptor instanceof U9) {
            }
            u9A = (U9) AbstractC0745zn.a.get();
            coroutineContextA = b.a(EmptyCoroutineContext.INSTANCE, mf, true);
            A8 a9 = R8.b;
            if (coroutineContextA != a9 && coroutineContextA.get(key) == null) {
                coroutineContextA = coroutineContextA.plus(a9);
            }
        }
        C0278j3 c0278j3 = new C0278j3(coroutineContextA, threadCurrentThread, u9A);
        c0278j3.R(CoroutineStart.b, c0278j3, function2);
        U9 u9 = c0278j3.f;
        if (u9 != null) {
            int i = U9.f;
            u9.F(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jG = u9 != null ? u9.G() : LongCompanionObject.MAX_VALUE;
                if (!(c0278j3.z() instanceof Cc)) {
                    if (u9 != null) {
                        int i2 = U9.f;
                        u9.D(false);
                    }
                    Object objP = fr.P(c0278j3.z());
                    V6 v6 = objP instanceof V6 ? (V6) objP : null;
                    if (v6 != null) {
                        throw v6.a;
                    }
                    return;
                }
                LockSupport.parkNanos(c0278j3, jG);
            } catch (Throwable th) {
                if (u9 != null) {
                    int i3 = U9.f;
                    u9.D(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0278j3.m(interruptedException);
        throw interruptedException;
    }

    public static final Object f(c cVar, Function2 function2, ContinuationImpl continuationImpl) {
        Object objP;
        CoroutineContext context = continuationImpl.getContext();
        CoroutineContext coroutineContextPlus = !((Boolean) cVar.fold(Boolean.FALSE, CoroutineContextKt$hasCopyableElements$1.b)).booleanValue() ? context.plus(cVar) : b.a(context, cVar, false);
        c(coroutineContextPlus);
        if (coroutineContextPlus == context) {
            C0602uk c0602uk = new C0602uk(continuationImpl, coroutineContextPlus);
            objP = Hc.A(c0602uk, c0602uk, function2);
        } else {
            ContinuationInterceptor.Key key = ContinuationInterceptor.Key;
            if (Intrinsics.areEqual(coroutineContextPlus.get(key), context.get(key))) {
                Vo vo = new Vo(coroutineContextPlus, continuationImpl);
                CoroutineContext coroutineContext = vo.d;
                Object objC = kotlinx.coroutines.internal.b.c(coroutineContext, null);
                try {
                    Object objA = Hc.A(vo, vo, function2);
                    kotlinx.coroutines.internal.b.a(coroutineContext, objC);
                    objP = objA;
                } catch (Throwable th) {
                    kotlinx.coroutines.internal.b.a(coroutineContext, objC);
                    throw th;
                }
            } else {
                P8 p8 = new P8(continuationImpl, coroutineContextPlus);
                fr.N(function2, p8, p8);
                while (true) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = P8.f;
                    int i = atomicIntegerFieldUpdater.get(p8);
                    if (i != 0) {
                        if (i != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        objP = fr.P(p8.z());
                        if (!(objP instanceof V6)) {
                            break;
                        }
                        throw ((V6) objP).a;
                    }
                    if (atomicIntegerFieldUpdater.compareAndSet(p8, 0, 1)) {
                        objP = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        break;
                    }
                }
            }
        }
        if (objP == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objP;
    }
}
