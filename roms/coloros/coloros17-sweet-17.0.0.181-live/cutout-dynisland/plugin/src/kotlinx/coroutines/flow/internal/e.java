package kotlinx.coroutines.flow.internal;

import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.r8.Sa;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final Object a(Ra ra, Continuation continuation, Function0 function0, Function3 function3, Qa[] qaArr) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(ra, null, function0, function3, qaArr);
        Sa sa = new Sa(continuation, continuation.getContext());
        Object objA = Hc.A(sa, sa, combineKt$combineInternal$2);
        if (objA == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.a;
    }
}
