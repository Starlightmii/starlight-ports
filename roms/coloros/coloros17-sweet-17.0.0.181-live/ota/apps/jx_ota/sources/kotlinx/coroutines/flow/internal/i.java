package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final sf.d f11097e;

    public i(sf.d dVar, kotlinx.coroutines.flow.f fVar, kotlin.coroutines.i iVar, int i9, BufferOverflow bufferOverflow) {
        super(fVar, iVar, i9, bufferOverflow);
        this.f11097e = dVar;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final d e(kotlin.coroutines.i iVar, int i9, BufferOverflow bufferOverflow) {
        return new i(this.f11097e, this.d, iVar, i9, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.f
    public final Object g(kotlinx.coroutines.flow.g gVar, kotlin.coroutines.c cVar) throws Throwable {
        Object objD = a0.d(new ChannelFlowTransformLatest$flowCollect$3(this, gVar, null), cVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.n.f10928a;
    }
}
