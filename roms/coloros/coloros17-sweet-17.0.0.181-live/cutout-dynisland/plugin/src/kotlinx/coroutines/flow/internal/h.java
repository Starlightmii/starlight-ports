package kotlinx.coroutines.flow.internal;

import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Ra {
    public final CoroutineContext b;
    public final Object c;
    public final Function2 d;

    public h(Ra ra, CoroutineContext coroutineContext) {
        this.b = coroutineContext;
        this.c = kotlinx.coroutines.internal.b.b(coroutineContext);
        this.d = new UndispatchedContextCollector$emitRef$1(ra, null);
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        Object objM = AbstractC0423o8.M(this.b, obj, this.c, this.d, continuation);
        return objM == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM : Unit.a;
    }
}
