package kotlinx.coroutines.selects;

import com.oplus.systemui.plugins.r8.C0599uh;
import com.oplus.systemui.plugins.r8.G8;
import com.oplus.systemui.plugins.r8.InterfaceC0380ml;
import com.oplus.systemui.plugins.r8.RunnableC0192g0;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class OnTimeout$selectClause$1 extends FunctionReferenceImpl implements Function3<C0599uh, InterfaceC0380ml, Object, Unit> {
    public static final OnTimeout$selectClause$1 b = new OnTimeout$selectClause$1();

    public OnTimeout$selectClause$1() {
        super(3, C0599uh.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Unit invoke(C0599uh c0599uh, InterfaceC0380ml interfaceC0380ml, Object obj) {
        C0599uh c0599uh2 = c0599uh;
        InterfaceC0380ml interfaceC0380ml2 = interfaceC0380ml;
        long j = c0599uh2.a;
        if (j <= 0) {
            ((b) interfaceC0380ml2).f = Unit.a;
        } else {
            RunnableC0192g0 runnableC0192g0 = new RunnableC0192g0(6, interfaceC0380ml2, c0599uh2, false);
            Intrinsics.checkNotNull(interfaceC0380ml2, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            b bVar = (b) interfaceC0380ml2;
            CoroutineContext coroutineContext = bVar.b;
            bVar.d = G8.b(coroutineContext).m(j, runnableC0192g0, coroutineContext);
        }
        return Unit.a;
    }
}
