package kotlinx.coroutines.flow.internal;

import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.r8.Sa;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Qa {
    public final /* synthetic */ Function3 b;

    public f(Function3 function3) {
        this.b = function3;
    }

    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) throws Throwable {
        FlowCoroutineKt$scopedFlow$1$1 flowCoroutineKt$scopedFlow$1$1 = new FlowCoroutineKt$scopedFlow$1$1(this.b, ra, null);
        Sa sa = new Sa(continuation, continuation.getContext());
        Object objA = Hc.A(sa, sa, flowCoroutineKt$scopedFlow$1$1);
        if (objA == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.a;
    }
}
