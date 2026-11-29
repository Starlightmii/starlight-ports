package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class JobSupport$onAwaitInternal$1 extends FunctionReferenceImpl implements sf.d {
    public static final JobSupport$onAwaitInternal$1 INSTANCE = new JobSupport$onAwaitInternal$1();

    public JobSupport$onAwaitInternal$1() {
        super(3, c1.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // sf.d
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((c1) obj, (kotlinx.coroutines.selects.f) obj2, obj3);
        return kotlin.n.f10928a;
    }

    public final void invoke(c1 c1Var, kotlinx.coroutines.selects.f fVar, Object obj) {
        Object objV;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c1.f11004a;
        c1Var.getClass();
        do {
            objV = c1.f11004a.get(c1Var);
            if (!(objV instanceof t0)) {
                if (!(objV instanceof q)) {
                    objV = a0.v(objV);
                }
                fVar.e(objV);
                return;
            }
        } while (c1Var.Y(objV) < 0);
        fVar.a(a0.n(c1Var, new b1(c1Var, fVar, 0)));
    }
}
