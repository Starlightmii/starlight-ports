package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends f {
    public g(kotlinx.coroutines.flow.f fVar, int i9, BufferOverflow bufferOverflow, int i10) {
        super(fVar, (i10 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : null, (i10 & 4) != 0 ? -3 : i9, (i10 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final d e(kotlin.coroutines.i iVar, int i9, BufferOverflow bufferOverflow) {
        return new g(this.d, iVar, i9, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.f
    public final Object g(kotlinx.coroutines.flow.g gVar, kotlin.coroutines.c cVar) {
        Object objCollect = this.d.collect(gVar, cVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : kotlin.n.f10928a;
    }
}
