package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.i f11115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11116b;
    public final sf.c c;

    public x(kotlinx.coroutines.flow.g gVar, kotlin.coroutines.i iVar) {
        this.f11115a = iVar;
        this.f11116b = kotlinx.coroutines.internal.a.m(iVar);
        this.c = new UndispatchedContextCollector$emitRef$1(gVar, null);
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        Object objC = b.c(this.f11115a, obj, this.f11116b, this.c, cVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.n.f10928a;
    }
}
