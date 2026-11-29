package kotlinx.coroutines.flow.internal;

import com.oplus.systemui.plugins.r8.AbstractC0170f6;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0042ah;
import com.oplus.systemui.plugins.r8.C0436ol;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends AbstractC0170f6 {
    public final Qa e;

    public a(Qa qa, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        super(coroutineContext, i, bufferOverflow);
        this.e = qa;
    }

    public abstract Object c(Ra ra, Continuation continuation);

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        if (this.c == -3) {
            CoroutineContext context = continuation.getContext();
            CoroutineContext coroutineContextB = kotlinx.coroutines.b.b(context, this.b);
            if (Intrinsics.areEqual(coroutineContextB, context)) {
                Object objC = c(ra, continuation);
                return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.a;
            }
            ContinuationInterceptor.Key key = ContinuationInterceptor.Key;
            if (Intrinsics.areEqual(coroutineContextB.get(key), context.get(key))) {
                CoroutineContext context2 = continuation.getContext();
                if (!(ra instanceof C0436ol ? true : ra instanceof C0042ah)) {
                    ra = new h(ra, context2);
                }
                Object objM = AbstractC0423o8.M(coroutineContextB, ra, kotlinx.coroutines.internal.b.b(coroutineContextB), new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), continuation);
                if (objM != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objM = Unit.a;
                }
                return objM == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM : Unit.a;
            }
        }
        Object objD = AbstractC0200g8.d(new ChannelFlow$collect$2(ra, this, null), continuation);
        if (objD != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objD = Unit.a;
        }
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.a;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0170f6
    public final String toString() {
        return this.e + " -> " + super.toString();
    }
}
