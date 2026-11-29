package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Qa {
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ Qa[] c;
    public final /* synthetic */ SuspendLambda d;

    /* JADX WARN: Multi-variable type inference failed */
    public j(Qa[] qaArr, Function4 function4) {
        this.c = qaArr;
        this.d = (SuspendLambda) function4;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function5] */
    /* JADX WARN: Type inference failed for: r1v4, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function6] */
    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objA = kotlinx.coroutines.flow.internal.e.a(ra, continuation, FlowKt__ZipKt$nullArrayFactory$1.b, new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2(null, this.d), this.c);
                return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.a;
            case 1:
                Object objA2 = kotlinx.coroutines.flow.internal.e.a(ra, continuation, FlowKt__ZipKt$nullArrayFactory$1.b, new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2(null, this.d), this.c);
                return objA2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA2 : Unit.a;
            default:
                Object objA3 = kotlinx.coroutines.flow.internal.e.a(ra, continuation, FlowKt__ZipKt$nullArrayFactory$1.b, new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2(null, this.d), this.c);
                return objA3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA3 : Unit.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(Qa[] qaArr, Function5 function5) {
        this.c = qaArr;
        this.d = (SuspendLambda) function5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(Qa[] qaArr, Function6 function6) {
        this.c = qaArr;
        this.d = (SuspendLambda) function6;
    }
}
