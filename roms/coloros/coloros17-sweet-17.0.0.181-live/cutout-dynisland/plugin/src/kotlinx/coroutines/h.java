package kotlinx.coroutines;

import com.oplus.systemui.plugins.r8.er;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {
    public static final /* synthetic */ int c = 0;

    static {
        new h();
    }

    @Override // kotlinx.coroutines.c
    public final void A(CoroutineContext coroutineContext, Runnable runnable) {
        er erVar = (er) coroutineContext.get(er.c);
        if (erVar == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        erVar.b = true;
    }

    @Override // kotlinx.coroutines.c
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
