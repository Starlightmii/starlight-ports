package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.channels.s f11112a;

    public u(kotlinx.coroutines.channels.s sVar) {
        this.f11112a = sVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        Object objV = ((kotlinx.coroutines.channels.i) this.f11112a).d.v(obj, cVar);
        return objV == CoroutineSingletons.COROUTINE_SUSPENDED ? objV : kotlin.n.f10928a;
    }
}
