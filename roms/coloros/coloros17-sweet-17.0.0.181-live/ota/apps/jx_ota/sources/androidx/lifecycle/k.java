package androidx.lifecycle;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class k implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.s f1839a;

    public k(kotlinx.coroutines.channels.s sVar) {
        this.f1839a = sVar;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        Object objV = ((kotlinx.coroutines.channels.i) this.f1839a).d.v(obj, cVar);
        return objV == CoroutineSingletons.COROUTINE_SUSPENDED ? objV : kotlin.n.f10928a;
    }
}
