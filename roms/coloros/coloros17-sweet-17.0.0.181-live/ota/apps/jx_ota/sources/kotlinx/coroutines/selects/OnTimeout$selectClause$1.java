package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class OnTimeout$selectClause$1 extends FunctionReferenceImpl implements sf.d {
    public static final OnTimeout$selectClause$1 INSTANCE = new OnTimeout$selectClause$1();

    public OnTimeout$selectClause$1() {
        super(3, a.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // sf.d
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((a) obj, (f) obj2, obj3);
        return n.f10928a;
    }

    public final void invoke(a aVar, f fVar, Object obj) {
        long j2 = aVar.f11216a;
        if (j2 <= 0) {
            fVar.e(n.f10928a);
            return;
        }
        a5.e eVar = new a5.e(fVar, 26, aVar, false);
        j.e(fVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        e eVar2 = (e) fVar;
        kotlin.coroutines.i iVar = eVar2.f11229a;
        eVar2.c = a0.i(iVar).e(j2, eVar, iVar);
    }
}
