package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Qa {
    public final /* synthetic */ Lm b;
    public final /* synthetic */ Qa c;
    public final /* synthetic */ Object d;

    public k(Lm lm, Qa qa, Function3 function3) {
        this.b = lm;
        this.c = qa;
        this.d = function3;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, kotlin.jvm.functions.Function3] */
    @Override // com.oplus.systemui.plugins.r8.Qa
    public final Object l(Ra ra, Continuation continuation) {
        Object objA = kotlinx.coroutines.flow.internal.e.a(ra, continuation, FlowKt__ZipKt$nullArrayFactory$1.b, new FlowKt__ZipKt$combine$1$1(this.d, null), new Qa[]{this.b, this.c});
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.a;
    }
}
