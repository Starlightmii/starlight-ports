package kotlinx.coroutines.selects;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.gson.internal.b f11217a = new com.google.gson.internal.b("STATE_REG", 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.internal.b f11218b = new com.google.gson.internal.b("STATE_COMPLETED", 2);
    public static final com.google.gson.internal.b c = new com.google.gson.internal.b("STATE_CANCELLED", 2);
    public static final com.google.gson.internal.b d = new com.google.gson.internal.b("NO_RESULT", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.gson.internal.b f11219e = new com.google.gson.internal.b("PARAM_CLAUSE_0", 2);

    public static final void a(e eVar, long j2, sf.b bVar) {
        a aVar = new a(j2);
        OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.INSTANCE;
        j.e(onTimeout$selectClause$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        n.a(3, onTimeout$selectClause$1);
        d dVar = new d(eVar, aVar, onTimeout$selectClause$1, h.f11232a, f11219e, bVar, null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e.f11228f;
        eVar.k(dVar, false);
    }
}
