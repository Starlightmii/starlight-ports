package kotlinx.coroutines.channels;

import com.oplus.systemui.plugins.r8.AbstractC0474q3;
import com.oplus.systemui.plugins.r8.C0309k6;
import com.oplus.systemui.plugins.r8.Eq;
import com.oplus.systemui.plugins.r8.InterfaceC0380ml;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.selects.b;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class BufferedChannel$onReceiveCatching$1 extends FunctionReferenceImpl implements Function3<a, InterfaceC0380ml, Object, Unit> {
    public static final BufferedChannel$onReceiveCatching$1 b = new BufferedChannel$onReceiveCatching$1();

    public BufferedChannel$onReceiveCatching$1() {
        super(3, a.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Unit invoke(a aVar, InterfaceC0380ml interfaceC0380ml, Object obj) {
        C0309k6 c0309k6;
        a aVar2 = aVar;
        InterfaceC0380ml interfaceC0380ml2 = interfaceC0380ml;
        AtomicLongFieldUpdater atomicLongFieldUpdater = a.d;
        aVar2.getClass();
        C0309k6 c0309k7 = (C0309k6) a.i.get(aVar2);
        while (!aVar2.w()) {
            long andIncrement = a.e.getAndIncrement(aVar2);
            long j = AbstractC0474q3.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (c0309k7.d != j2) {
                C0309k6 c0309k6Q = aVar2.q(j2, c0309k7);
                if (c0309k6Q == null) {
                    continue;
                } else {
                    c0309k6 = c0309k6Q;
                }
            } else {
                c0309k6 = c0309k7;
            }
            Object objG = aVar2.G(c0309k6, i, andIncrement, interfaceC0380ml2);
            C0309k6 c0309k8 = c0309k6;
            if (objG == AbstractC0474q3.m) {
                Eq eq = interfaceC0380ml2 instanceof Eq ? (Eq) interfaceC0380ml2 : null;
                if (eq != null) {
                    eq.a(c0309k8, i);
                }
            } else if (objG == AbstractC0474q3.o) {
                if (andIncrement < aVar2.t()) {
                    c0309k8.a();
                }
                c0309k7 = c0309k8;
            } else {
                if (objG == AbstractC0474q3.n) {
                    throw new IllegalStateException("unexpected");
                }
                c0309k8.a();
                ((b) interfaceC0380ml2).f = objG;
            }
            return Unit.a;
        }
        ((b) interfaceC0380ml2).f = AbstractC0474q3.l;
        return Unit.a;
    }
}
