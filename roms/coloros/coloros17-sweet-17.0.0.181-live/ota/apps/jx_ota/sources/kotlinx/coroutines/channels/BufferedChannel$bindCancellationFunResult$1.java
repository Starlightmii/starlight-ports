package kotlinx.coroutines.channels;

import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BufferedChannel$bindCancellationFunResult$1 extends FunctionReferenceImpl implements sf.d {
    public BufferedChannel$bindCancellationFunResult$1(Object obj) {
        super(3, obj, e.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    @Override // sf.d
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws IllegalAccessException, InvocationTargetException {
        m60invoke5_sEAP8((Throwable) obj, ((l) obj2).f11049a, (kotlin.coroutines.i) obj3);
        return kotlin.n.f10928a;
    }

    /* JADX INFO: renamed from: invoke-5_sEAP8, reason: not valid java name */
    public final void m60invoke5_sEAP8(Throwable th, Object obj, kotlin.coroutines.i iVar) throws IllegalAccessException, InvocationTargetException {
        sf.b bVar = ((e) this.receiver).f11026b;
        kotlin.jvm.internal.j.d(bVar);
        if (obj instanceof k) {
            obj = null;
        }
        kotlin.jvm.internal.j.d(obj);
        kotlinx.coroutines.internal.a.a(bVar, obj, iVar);
    }
}
