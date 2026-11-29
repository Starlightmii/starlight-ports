package kotlinx.coroutines.flow.internal;

import com.oplus.systemui.plugins.r8.AbstractC0170f6;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {
    public final SuspendLambda f;

    /* JADX WARN: Multi-variable type inference failed */
    public c(Function3 function3, Qa qa, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(qa, coroutineContext, i, bufferOverflow);
        this.f = (SuspendLambda) function3;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function3] */
    @Override // com.oplus.systemui.plugins.r8.AbstractC0170f6
    public final AbstractC0170f6 a(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return new c(this.f, this.e, coroutineContext, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final Object c(Ra ra, Continuation continuation) throws Throwable {
        Object objD = AbstractC0200g8.d(new ChannelFlowTransformLatest$flowCollect$3(this, ra, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.a;
    }
}
