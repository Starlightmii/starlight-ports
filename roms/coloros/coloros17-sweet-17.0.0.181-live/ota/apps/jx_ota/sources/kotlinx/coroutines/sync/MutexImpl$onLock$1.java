package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class MutexImpl$onLock$1 extends FunctionReferenceImpl implements sf.d {
    public static final MutexImpl$onLock$1 INSTANCE = new MutexImpl$onLock$1();

    public MutexImpl$onLock$1() {
        super(3, e.class, "onLockRegFunction", "onLockRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    public final void invoke(e eVar, kotlinx.coroutines.selects.f fVar, Object obj) {
        int andDecrement;
        if (obj != null) {
            eVar.getClass();
            while (Math.max(h.f11245f.get(eVar), 0) == 0) {
                Object obj2 = e.f11240g.get(eVar);
                if (obj2 != f.f11241a) {
                    if (obj2 != obj) {
                        break;
                    }
                    fVar.e(f.f11242b);
                    return;
                }
            }
        } else {
            eVar.getClass();
        }
        kotlin.jvm.internal.j.e(fVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>");
        d dVar = new d(eVar, (kotlinx.coroutines.selects.g) fVar, obj);
        do {
            eVar.getClass();
            do {
                andDecrement = h.f11245f.getAndDecrement(eVar);
            } while (andDecrement > 1);
            if (andDecrement > 0) {
                dVar.e(n.f10928a);
                return;
            }
        } while (!eVar.a(dVar));
    }

    @Override // sf.d
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((e) obj, (kotlinx.coroutines.selects.f) obj2, obj3);
        return n.f10928a;
    }
}
