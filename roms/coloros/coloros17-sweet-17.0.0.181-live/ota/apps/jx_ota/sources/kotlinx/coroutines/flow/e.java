package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f11075a;

    public e(f fVar) {
        this.f11075a = fVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.google.gson.internal.b] */
    @Override // kotlinx.coroutines.flow.f
    public final Object collect(g gVar, kotlin.coroutines.c cVar) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = kotlinx.coroutines.flow.internal.b.f11092b;
        Object objCollect = this.f11075a.collect(new d(this, ref$ObjectRef, gVar), cVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : kotlin.n.f10928a;
    }
}
