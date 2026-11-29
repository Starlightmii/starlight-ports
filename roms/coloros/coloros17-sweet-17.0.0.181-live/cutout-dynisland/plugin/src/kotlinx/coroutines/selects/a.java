package kotlinx.coroutines.selects;

import com.oplus.systemui.plugins.r8.C0352ll;
import com.oplus.systemui.plugins.r8.C0599uh;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(b bVar, long j, Function1 function1) {
        C0599uh c0599uh = new C0599uh(j);
        OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.b;
        Intrinsics.checkNotNull(onTimeout$selectClause$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        C0352ll c0352ll = new C0352ll(bVar, c0599uh, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onTimeout$selectClause$1, 3), c.a, c.f, function1, null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.g;
        bVar.f(c0352ll, false);
    }
}
